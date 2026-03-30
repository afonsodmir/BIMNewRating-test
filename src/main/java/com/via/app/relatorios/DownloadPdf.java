package com.via.app.relatorios;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.Response;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.xmlbeans.impl.xb.xsdschema.Public;

import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.TabSettings;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.via.app.arq.Sessao;
import com.via.app.ws.message.responses.RA179Occurs;
import com.via.app.ws.message.responses.RA179Output;
import com.via.app.ws.message.responses.RA179Response;

import via.webservice.params.LoadParameters;

/** @author Rui Lopes */

@Path("/")
@Consumes({ "application/json" })
@Produces({ "application/pdf" })
public class DownloadPdf {

	private String coreSys = "";
	private String paramsLocation = "";
	private String outputPath = "";


	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = DownloadPdf.class.getSimpleName();

	String cif;
	RA179Output output;
	List<RA179Occurs> allOccurs;
	
	@POST
	@Path("/downloadPdf")
	public Response execute(Map<?, ?> request, @Context HttpServletRequest servletRequest,
			@Context HttpServletResponse response) {

				var authBean = (Sessao) servletRequest.getSession().getAttribute("Login");
				String uuid = authBean.getUuid();
		

		logger.trace(uuid + " [" + CLASS_NAME + "] doPost start");

		String sReportType = request.get("reportType").toString();

		logger.trace(uuid + " [" + CLASS_NAME + "] string reportType: " + sReportType);

		ReportType reportType = ReportType.getReportTypeFromString(sReportType);
		logger.debug(uuid + " [" + CLASS_NAME + "] reportType enum: " + reportType);

		HttpSession session = servletRequest.getSession(false);
		cif = session.getAttribute("cli-cif").toString(); // adicionar novo
		logger.trace(uuid + " [" + CLASS_NAME + "] string reportType: " + sReportType);

		initVars(servletRequest);

		// Chama o central em ciclo para obter todas as ocorrencias
		RA179Response wsResponse = CallAs400.chamaCentral(request, authBean, servletRequest);

		if (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("fc")) {
			output = wsResponse.getRA179Output();
			allOccurs = wsResponse.getRA179ListOccurs();
		} else {
			logger.fatal(uuid + " [" + CLASS_NAME + "] Central returned error");
			return Response.status(400).build();
		}

		String filePath = "";

		try {
			filePath = generateFile(reportType, uuid);
		} catch (Exception e) {
			filePath = null;
			e.printStackTrace();
			logger.fatal(uuid + " [" + CLASS_NAME + "] Error generating file. " + e.getMessage(), e);
			return Response.status(400).build();
		}

		if (filePath != null && !filePath.isEmpty()) {

			try {
				downloadFile(response, filePath);
			} catch (Exception e) {
				e.printStackTrace();
				logger.fatal(uuid + " [" + CLASS_NAME + "] Error downloading file. " + e.getMessage(), e);
				return Response.status(400).build();
			}
		}

		logger.trace(uuid + " [" + CLASS_NAME + "] doPost end");

		return Response.status(200).entity(response).build();

	}

	private void initVars(HttpServletRequest request) {

		logger.trace("{} [{}]  initVars Start");

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{} [{}]  paramsLocation: " + paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug("{} [{}]  coreSys: " + coreSys);

		outputPath = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid)
				.get("PastaRelatorios");
		logger.debug("{} [{}]  outputPath: " + outputPath);

		logger.trace("{} [{}]  initVars End");
	}

	private void downloadFile(HttpServletResponse response, String filePath) throws IOException {

		logger.trace(uuid + " [" + CLASS_NAME + "] downloadFile start");

		File myfile = new File(filePath);
		logger.debug(uuid + " [" + CLASS_NAME + "] File path: " + filePath);

		response.setContentType("application/pdf");
		response.setContentLength((int) myfile.length());
		response.setHeader("Content-Disposition", "attachment;filename=".concat(myfile.getName()));

		try (FileInputStream input = new FileInputStream(myfile);
				ServletOutputStream myOut = response.getOutputStream();
				ByteArrayOutputStream baos = new ByteArrayOutputStream()) {

			int readBytes;
			int length = 0;
			byte[] buffer = new byte[4096];

			while ((readBytes = input.read(buffer, 0, buffer.length)) > 0) {
				baos.write(buffer, 0, readBytes);
				length += readBytes;
			}

			baos.flush();
			myOut.write(baos.toByteArray(), 0, length);
			myOut.flush();
		}

		logger.trace(uuid + " [" + CLASS_NAME + "] downloadFile end");
	}

	private void createWordHeader(Document document, RA179Output output) throws DocumentException {

		document.addTitle(output.getNOME().trim());

		Font font = new Font();
		font.setSize(18f);
		font.setStyle(Font.BOLD);

		Paragraph paragraph = new Paragraph();
		paragraph.setFont(font);
		paragraph.add(output.getNOME().trim());

		document.add(paragraph);
		document.add(new Paragraph(" "));

		List<String> headers = new ArrayList<>();
		headers.add("CIF: " + output.getCIF().trim());
		headers.add("CAE: " + output.getCAE().trim());
		headers.add("NUIT: " + output.getNUIT().trim());

		font = new Font();
		font.setSize(16f);
		font.setStyle(Font.BOLD);

		paragraph = new Paragraph();
		paragraph.setFont(font);
		paragraph.setTabSettings(new TabSettings(Constants.PDF_PAD_SPACE_HEADERS));

		for (String header : headers) {
			paragraph.add(header);
			paragraph.add(Chunk.TABBING);
		}

		document.add(paragraph);
		document.add(new Paragraph(" "));
	}

	private void validateCellValue(PdfPTable table, String label, String value, boolean isVisible, Font font) {

		PdfPCell cell = null;

		if (isVisible) {

			if (!label.trim().isEmpty()) {

				cell = new PdfPCell(new Phrase(label.trim(), font));
				cell.setBorder(Rectangle.NO_BORDER);
				table.addCell(cell);

			} else {
				cell = new PdfPCell(new Phrase(value.trim(), font));
				cell.setBorder(Rectangle.NO_BORDER);
				table.addCell(cell);
			}

		} else {
			cell = new PdfPCell(new Phrase(""));
			cell.setBorder(Rectangle.NO_BORDER);
			table.addCell(cell);
		}
	}

	private Font getCellFont(String cellType) {

		Font font = new Font();

		switch (cellType) {

		case "1":
			font.setSize(14f);
			font.setStyle(Font.BOLD);
			break;

		case "2":
			font.setSize(13f);
			font.setStyle(Font.BOLD);
			break;

		case "3":
			font.setSize(12f);
			font.setStyle(Font.BOLD);
			break;

		case "4":
		case "6":
			font.setSize(11f);
			font.setStyle(Font.BOLD);
			break;

		case "5":
			font.setSize(9f);
			break;

		default:
			logger.fatal(uuid + " [" + CLASS_NAME + "] Invalid Font type!");
		}

		return font;
	}

	private String generateFile(ReportType reportType, String uuid) throws IOException, DocumentException {

		logger.trace(uuid + " [" + CLASS_NAME + "] generateFile start");

		String filePath = null;

		String numberOccurs = String.valueOf(allOccurs.size());
		logger.debug(uuid + " [" + CLASS_NAME + "] central returned " + numberOccurs + " occurs");

		filePath = getFilePath(reportType);

		Document document = new Document(PageSize.A4.rotate());

		try (FileOutputStream fos = new FileOutputStream(filePath)) {

			PdfWriter.getInstance(document, fos);
			document.open();

			PdfPTable table = new PdfPTable(5);
			table.setTotalWidth(700);
			table.setLockedWidth(true);
			table.setWidths(new int[] { 50, 125, 50, 50, 50 });

			createWordHeader(document, output);

			for (RA179Occurs occur : allOccurs) {

				PdfPCell cell = null;
				Font font = getCellFont(occur.getTIPO().trim());

				cell = new PdfPCell(new Phrase(occur.getALINEA().trim(), font));
				cell.setBorder(Rectangle.NO_BORDER);
				table.addCell(cell);

				cell = new PdfPCell(new Phrase(occur.getDESCRICAO().trim(), getCellFont(occur.getTIPO().trim())));
				cell.setBorder(Rectangle.NO_BORDER);
				table.addCell(cell);

				validateCellValue(table, occur.getLABELCOL1().trim(), occur.getVALCOL1().trim(),
						occur.getCOL1VISIVEL().equalsIgnoreCase("S"), font);
				validateCellValue(table, occur.getLABELCOL2().trim(), occur.getVALCOL2().trim(),
						occur.getCOL2VISIVEL().equalsIgnoreCase("S"), font);
				validateCellValue(table, occur.getLABELCOL3().trim(), occur.getVALCOL3().trim(),
						occur.getCOL3VISIVEL().equalsIgnoreCase("S"), font);
			}

			document.add(table);
			document.close();
		}

		logger.trace(uuid + " [" + CLASS_NAME + "] generateFile end");

		return filePath;
	}

	private String getFilePath(ReportType reportType) {
		String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
		return outputPath + File.separator + reportType + "_" + ts + Constants.EXTENTION_PDF;
	}

}
