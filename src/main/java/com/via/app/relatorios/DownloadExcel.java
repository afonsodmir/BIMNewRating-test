package com.via.app.relatorios;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;


import jakarta.servlet.ServletOutputStream;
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
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.via.app.arq.Sessao;
import com.via.app.ws.message.responses.RA179Occurs;
import com.via.app.ws.message.responses.RA179Output;
import com.via.app.ws.message.responses.RA179Response;

import via.webservice.params.LoadParameters;

/** @author Rui Lopes */

@Path("/")
@Consumes({ "application/json" })
@Produces({ "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet" })
public class DownloadExcel extends HttpServlet {

	private String coreSys = "";
	private String paramsLocation = "";
	private String outputPath = "";

		
									 

	
	int rowCount = 4;
	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = DownloadExcel.class.getSimpleName();

	String cif;
	RA179Output output;
	List<RA179Occurs> allOccurs;

	@POST
	@Path("/downloadExcel")

	public Response execute(Map<?, ?> request, @Context HttpServletRequest servletRequest,
			@Context HttpServletResponse response) {

								   

				var authBean = (Sessao) servletRequest.getSession().getAttribute("Login");
				String uuid = authBean.getUuid();

		logger.trace("{}  [{}]  doPost start", uuid, CLASS_NAME);

		String sReportType = request.get("reportType").toString();
		logger.trace("{}  [{}]  string reportType: {} " , uuid, CLASS_NAME, sReportType);

		ReportType reportType = ReportType.getReportTypeFromString(sReportType);
		logger.debug("{}  [{}]  reportType enum: {} " , uuid, CLASS_NAME,reportType);

		HttpSession session = servletRequest.getSession(false);
		cif = session.getAttribute("cli-cif").toString(); // adicionar novo
		logger.trace("{}  [{}]  string reportType: {}" , uuid, CLASS_NAME, sReportType);

		initVars(servletRequest);

		// Chama o central em ciclo para obter todas as ocorrencias
		RA179Response wsResponse = CallAs400.chamaCentral(request, authBean, servletRequest); // inicio chamada central

		if (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("fc")) {
			output = wsResponse.getRA179Output();
			allOccurs = wsResponse.getRA179ListOccurs();
		} else {
			logger.fatal("{}  [{}]  Central returned error", uuid, CLASS_NAME );
			return Response.status(400).build();
		}

		String filePath = "";

		try {
			filePath = generateFile(reportType, uuid);
		} catch (Exception e) {
			filePath = null;
			e.printStackTrace();
			logger.fatal("{}  [{}]  Error generating file. {} " , uuid, CLASS_NAME, e.getMessage(), e);
			return Response.status(400).build();
		}

		if (filePath != null && !filePath.isEmpty()) {

			try {
				downloadFile(response, filePath);
			} catch (Exception e) {
				e.printStackTrace();
				logger.fatal("{}  [{}]  Error downloading file.  {}", uuid, CLASS_NAME, e.getMessage(), e);
				return Response.status(400).build();
			}
		}

		logger.trace("{}  [{}]  doPost end", uuid, CLASS_NAME);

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

		logger.trace("{}  [{}]  downloadFile start", uuid, CLASS_NAME);

		File myfile = new File(filePath);
		logger.debug("{}  [{}]  File path: {} " , uuid, CLASS_NAME,filePath);

		response.setContentLength((int) myfile.length());
		response.setHeader("Content-Disposition", "attachment;filename=".concat(myfile.getName()));
		response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");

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

		logger.trace("{}  [{}]  downloadFile end", uuid, CLASS_NAME);
	}

	private void createExcelHeader(XSSFSheet sheet, RA179Output output, XSSFWorkbook workbook) {

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(getCellFontStype("header", workbook.createFont()));

		Row row = sheet.createRow(0);
		Cell cell = row.createCell(0);
		cell.setCellStyle(style);
		cell.setCellValue(output.getNOME().trim());

		cell = row.createCell(1);
		cell.setCellValue("");

		row = sheet.createRow(2);

		cell = row.createCell(0);
		cell.setCellStyle(style);
		cell.setCellValue("CIF: " + output.getCIF().trim());

		cell = row.createCell(1);
		cell.setCellStyle(style);
		cell.setCellValue("CAE: " + output.getCAE().trim());

		cell = row.createCell(2);
		cell.setCellStyle(style);
		cell.setCellValue("NUIT: " + output.getNUIT().trim());

		sheet.createRow(3);
	}

	private void validateCellValue(Cell cell, String label, String value, boolean isVisible, XSSFCellStyle style) {

		if (isVisible) {

			if (!label.trim().isEmpty()) {
				cell.setCellStyle(style);
				cell.setCellValue(label.trim());

			} else {
				style.setAlignment(HorizontalAlignment.RIGHT);
				cell.setCellStyle(style);
				cell.setCellValue(value.trim());
			}
		}
	}

	private XSSFFont getCellFontStype(String cellType, XSSFFont font) {

		switch (cellType) {

		case "header":
			font.setFontHeightInPoints((short) 20);
			font.setBold(true);
			break;

		case "1":
			font.setFontHeightInPoints((short) 15);
			font.setBold(true);
			break;

		case "2":
			font.setFontHeightInPoints((short) 14);
			font.setBold(true);
			break;

		case "3":
			font.setFontHeightInPoints((short) 13);
			font.setBold(true);
			break;

		case "4":
		case "6":
			font.setFontHeightInPoints((short) 12);
			font.setBold(true);
			break;

		case "5":
			font.setFontHeightInPoints((short) 11);
			break;

		default:
			logger.fatal("{}  [{}]  Invalid cell type!", uuid, CLASS_NAME);
		}

		return font;
	}

	private void createCell(RA179Occurs occur, XSSFSheet sheet, int rowCount, XSSFWorkbook workbook) {

		XSSFCellStyle style = workbook.createCellStyle();
		style.setFont(getCellFontStype(occur.getTIPO().trim(), workbook.createFont()));

		Cell cell = null;
		Integer cellCount = 0;
		Row row = sheet.createRow(rowCount);

		cell = row.createCell(cellCount++);
		cell.setCellStyle(style);
		cell.setCellValue(occur.getALINEA().trim());

		cell = row.createCell(cellCount++);
		cell.setCellStyle(style);
		cell.setCellValue(occur.getDESCRICAO().trim());

		style = workbook.createCellStyle();
		style.setFont(getCellFontStype(occur.getTIPO().trim(), workbook.createFont()));

		validateCellValue(row.createCell(cellCount++), occur.getLABELCOL1().trim(), occur.getVALCOL1().trim(),
				occur.getCOL1VISIVEL().equalsIgnoreCase("S"), style);
		validateCellValue(row.createCell(cellCount++), occur.getLABELCOL2().trim(), occur.getVALCOL2().trim(),
				occur.getCOL2VISIVEL().equalsIgnoreCase("S"), style);
		validateCellValue(row.createCell(cellCount++), occur.getLABELCOL3().trim(), occur.getVALCOL3().trim(),
				occur.getCOL3VISIVEL().equalsIgnoreCase("S"), style);
	}

	private String generateFile(ReportType reportType, String uuid) throws IOException {

		logger.trace("{}  [{}]  generateFile start", uuid, CLASS_NAME);

		String filePath = null;

		String numberOccurs = String.valueOf(allOccurs.size());
		logger.debug("{}  [{}]  central returned {}  occurs", uuid, CLASS_NAME,numberOccurs);

		filePath = getFilePath(reportType);

		try (XSSFWorkbook workbook = new XSSFWorkbook()) {

			XSSFSheet sheet = workbook.createSheet(reportType.name());
			sheet.addMergedRegion(new CellRangeAddress(0, 0, 0, 4));

			createExcelHeader(sheet, output, workbook);

			rowCount = 4;
			for (RA179Occurs occur : allOccurs) {
				createCell(occur, sheet, rowCount, workbook);
				if(occur.getTIPO().equalsIgnoreCase("0") && !occur.getCOL1VISIVEL().equalsIgnoreCase("S") && !occur.getCOL2VISIVEL().equalsIgnoreCase("S") && !occur.getCOL3VISIVEL().equalsIgnoreCase("S"))
				{
					
				}
				else{	
					rowCount++;
				}
			}

			try (FileOutputStream outputStream = new FileOutputStream(filePath)) {
				workbook.write(outputStream);
			}
		}

		logger.trace("{}  [{}]  generateFile end");

		return filePath;
	}

	private String getFilePath(ReportType reportType) {
		String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
		return outputPath + File.separator + reportType + "_" + ts + Constants.EXTENTION_EXCEL;
	}
	
}
