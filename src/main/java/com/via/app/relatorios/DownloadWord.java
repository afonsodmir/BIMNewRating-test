package com.via.app.relatorios;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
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
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTBody;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTDocument1;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageSz;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblWidth;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcBorders;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STBorder;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STPageOrientation;

import com.via.app.arq.Sessao;
import com.via.app.ws.message.responses.RA179Occurs;
import com.via.app.ws.message.responses.RA179Output;
import com.via.app.ws.message.responses.RA179Response;

import via.webservice.params.LoadParameters;

/**@author Rui Lopes*/

@Path("/")
@Consumes({ "application/json" })
@Produces({ "application/vnd.openxmlformats-officedocument.wordprocessingml.document" })
public class DownloadWord extends HttpServlet {
	
	private String coreSys = "";
	private String paramsLocation = "";
	private String outputPath = "";

		
									 

	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = DownloadWord.class.getSimpleName();

	String cif;
	RA179Output output;
	List<RA179Occurs> allOccurs;
	
    @POST
    @Path("/downloadWord")
	
    public Response execute(Map<?, ?> request, @Context HttpServletRequest servletRequest,
			@Context HttpServletResponse response)  {
    	
		var authBean = (Sessao) servletRequest.getSession().getAttribute("Login");
		String uuid = authBean.getUuid();

		logger.trace(uuid + " [" + CLASS_NAME + "] doPost start");
    	
    	String sReportType = request.get("reportType").toString();
    	logger.trace(uuid + " [" + CLASS_NAME + "] string reportType: " + sReportType);
    	
    	ReportType reportType = ReportType.getReportTypeFromString(sReportType);
    	logger.debug(uuid + " [" + CLASS_NAME + "] reportType enum: " + reportType);
    	
    	HttpSession session = servletRequest.getSession(false); 
    	cif =  session.getAttribute("cli-cif").toString();
    	logger.trace(uuid + " [" + CLASS_NAME + "] string reportType: " + sReportType);

		initVars(servletRequest);
		
		
		// Chama o central em ciclo para obter todas as ocorrencias
    	RA179Response wsResponse = CallAs400.chamaCentral( request, authBean, servletRequest); //inicio chamada central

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
    	}catch(Exception e) {
    		
    		filePath = null;
    		e.printStackTrace();
    		logger.fatal(uuid + " [" + CLASS_NAME + "] Error generating file. " + e.getMessage(), e);
    		return Response.status(400).build();
    	}
    	
    	if(filePath != null && !filePath.isEmpty()) {
    		
        	try {
        		downloadFile(response, filePath);
        	}catch(Exception e) {
        		
        		e.printStackTrace();
        		logger.fatal(uuid + " [" + CLASS_NAME + "] Error downloading file. " + e.getMessage(), e);
        		return Response.status(400).build();
        	}
    	}
		
    	logger.trace(uuid + " [" + CLASS_NAME + "] doPost end");

    	return Response.status(200).entity(response).build();
    }
    
	private void initVars(HttpServletRequest request) {

		logger.trace(uuid + "{}  [{}]initVars Start");

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug(uuid + "{}  [{}]paramsLocation: " + paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug(uuid + "{}  [{}]coreSys: " + coreSys);

		outputPath = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("PastaRelatorios");
		logger.debug(uuid + "{}  [{}]outputPath: " + outputPath);

		logger.trace(uuid + "{}  [{}]initVars End");
	}

    private void downloadFile(HttpServletResponse response, String filePath) throws IOException {
    	
    	logger.trace(uuid + " [" + CLASS_NAME + "] downloadFile start");
    	
    	File myfile = new File(filePath);
    	logger.debug(uuid + " [" + CLASS_NAME + "] File path: " + filePath);
    	
    	response.setContentLength((int) myfile.length());
		response.setHeader("Content-Disposition", "attachment;filename=".concat(myfile.getName()));
		response.setContentType("application/vnd.openxmlformats-officedocument.wordprocessingml.document");
		
		try(FileInputStream input = new FileInputStream(myfile);
			ServletOutputStream myOut = response.getOutputStream();
			ByteArrayOutputStream baos = new ByteArrayOutputStream()){
			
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
        
    private void createWordHeader(RA179Output output, XWPFDocument document){
    	
        int fontSize = 15;
        XWPFParagraph p = document.createParagraph();
		XWPFRun r = p.createRun();
		r.setBold(true);
		r.setFontSize(fontSize);
		r.setText(output.getNOME().trim());
		
		document.createParagraph().createRun().setText("");
		
		p = document.createParagraph();
		r = p.createRun();
		r.setBold(true);
		r.setFontSize(fontSize);
		r.setText("CIF: " + output.getCIF().trim());
		r.addTab();
		r.addTab();
		r.setText("CAE: " + output.getCAE().trim());
		r.addTab();
		r.addTab();
		r.addTab();
		r.setText("NUIT: " + output.getNUIT().trim());
    }
    
    private void removeCellBorders(XWPFTableCell cell) {
    	
        CTTc ctTc = cell.getCTTc();
		CTTcPr tcPr = ctTc.addNewTcPr();
		
		CTTblWidth w = tcPr.addNewTcW();
		w.setW(BigInteger.valueOf(10000));
		
		CTTcBorders border = tcPr.addNewTcBorders();
		border.addNewBottom().setVal(STBorder.NIL);
		border.addNewRight().setVal(STBorder.NIL);		
		border.addNewLeft().setVal(STBorder.NIL);
		border.addNewTop().setVal(STBorder.NIL);
    }
    
    private void createCell(RA179Occurs occur, XWPFTable table) {
     		if(occur.getTIPO().equalsIgnoreCase("0") && !occur.getCOL1VISIVEL().equalsIgnoreCase("S") && !occur.getCOL2VISIVEL().equalsIgnoreCase("S") && !occur.getCOL3VISIVEL().equalsIgnoreCase("S"))
			{
					
			}
			else{	

				XWPFTableRow row = table.createRow();
				XWPFParagraph p = row.getCell(0).getParagraphs().get(0);
				
				int fontSize = getCellFont(occur.getTIPO().trim());
				boolean isCellTextBold = isCellTextBold(occur.getTIPO().trim());
				
				XWPFRun r = p.createRun();
				r.setBold(isCellTextBold);
				r.setFontSize(fontSize);
				r.setText(occur.getALINEA().trim());
				
				p = row.createCell().getParagraphs().get(0);
				r = p.createRun();
				r.setBold(isCellTextBold);
				r.setFontSize(fontSize);
				r.setText(occur.getDESCRICAO().trim());
				
				validateCellValue(row, occur.getLABELCOL1().trim(), occur.getVALCOL1().trim(), occur.getCOL1VISIVEL().equalsIgnoreCase("S"), isCellTextBold, fontSize);
				validateCellValue(row, occur.getLABELCOL2().trim(), occur.getVALCOL2().trim(), occur.getCOL2VISIVEL().equalsIgnoreCase("S"), isCellTextBold, fontSize);
				validateCellValue(row, occur.getLABELCOL3().trim(), occur.getVALCOL3().trim(), occur.getCOL3VISIVEL().equalsIgnoreCase("S"), isCellTextBold, fontSize);
				}
	}
    
    private void validateCellValue(XWPFTableRow row, String label, String value, boolean isVisible, boolean isBold, int fontSize) {
    
		if(isVisible) {
			
			XWPFTableCell cell = row.createCell();
			
			XWPFParagraph p = cell.getParagraphs().get(0);
	        
			XWPFRun r = p.createRun();
			
			if(!label.trim().isEmpty()) {
				
				r.setBold(isBold);
				r.setFontSize(fontSize);
				r.setText(label.trim());
				
			}else {
				r.setBold(isBold);
				r.setFontSize(fontSize);
				r.setText("   " + value.trim());
			}
		}
    }
    
    private Integer getCellFont(String cellType) {
    	    	
    	switch(cellType) {
    		 
	    	case "1":
	    		return 20;
	    		
	    	case "2":
	    		return 18;
	    		
	    	case "3":
	    		return 16;
	    		
	    	case "4":
	    	case "6":
	    		return 14;
	    		
	    	case "5":
	    		return 12;
    		
    		default:
    			logger.fatal(uuid + " [" + CLASS_NAME + "] Invalid Font type!");
    			return 10;
    	}
    }
    
    private Boolean isCellTextBold(String cellType) {
    	
    	switch(cellType) {
    		 
	    	case "1":
	    		return true;
	    		
	    	case "2":
	    		return true;
	    		
	    	case "3":
	    		return true;
	    		
	    	case "4":
	    	case "6":
	    		return true;
	    		
	    	case "5":
	    		return false;
    		
    		default:
    			logger.fatal(uuid + " [" + CLASS_NAME + "] Invalid Font type!");
    	}
    	
    	return false;
    }
        
    private void setLandscape(XWPFDocument document) {
    	
        CTDocument1 document1 = document.getDocument();
        
        CTBody body = document1.getBody();
        if (!body.isSetSectPr()) body.addNewSectPr();

        CTSectPr section = body.getSectPr();
      if(!section.isSetPgSz())section.addNewPgSz();

     CTPageSz pageSize = section.getPgSz();
      pageSize.setOrient(STPageOrientation.LANDSCAPE);
     pageSize.setW(BigInteger.valueOf(15840));
        pageSize.setH(BigInteger.valueOf(12240));
    }
    
    private String generateFile(ReportType reportType, String uuid) throws IOException {
    	
    	logger.trace(uuid + " [" + CLASS_NAME + "] generateFile start");
    	    	
    	String filePath = null;
        	
        	String numberOccurs = String.valueOf(allOccurs.size());
        	logger.debug(uuid + " [" + CLASS_NAME + "] central returned " + numberOccurs + " occurs");
        	
        	filePath = getFilePath(reportType);
    		
            XWPFDocument document = new XWPFDocument();
            setLandscape(document);
            
            try(FileOutputStream out = new FileOutputStream(filePath)){
            	
                createWordHeader(output, document);
                
                XWPFTable table = document.createTable();
                
                allOccurs.forEach(occur -> createCell(occur, table));
                table.getRows().forEach(row -> row.getTableCells().forEach(this::removeCellBorders));
                
                document.write(out);
            
        
            }

        
        logger.trace(uuid + " [" + CLASS_NAME + "] generateFile end");
        
    	return filePath;
    }
    
    private String getFilePath(ReportType reportType) {
    	String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS"));
    	return outputPath + File.separator + reportType + "_" + ts + Constants.EXTENTION_WORD;
    }
}
