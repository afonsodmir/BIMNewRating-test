package com.via.app.arq;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.impl.FtrDocumentImpl;

import stringutils.StringUtils;
import convert.Convert;

public class CreateExcel {

	private static final String REGEX = "^[+-]?\\d+(\\.\\d+)?$";

	private String fMilhares = ",";
	private String fDecimais = ".";
	static final Logger logger = LogManager.getLogger("AgentApp");

	/**
	 * Construtor default que utiliza os separador decimal "." e de milhares ","
	 * 
	 * @author JR
	 * @version 1.1 - 26/11/2015
	 */
	public CreateExcel() {
	}

	/**
	 * Construtor que recebe os separadores decimais e de milhares definidos por
	 * parametros no site
	 * 
	 * @param sMilhares
	 *            separador de milhares
	 * @param sDecimais
	 *            separador decimal
	 * @author JR
	 * @version 1.1 - 26/11/2015
	 */
	public CreateExcel(String sMilhares, String sDecimais) {
		this.fMilhares = sMilhares;
		this.fDecimais = sDecimais;
	}
	
	public void createExcel(String sFilename, String description,
			ArrayList<ArrayList<String>> gv_list,
			ArrayList<Boolean> bNumericEdit) throws Exception {
		createExcel(sFilename, description, gv_list, bNumericEdit, null, "", 0, 3, 0, 2);
	}

	public void createExcel(String sFilename, String description,
			ArrayList<ArrayList<String>> gv_list,
			ArrayList<Boolean> bNumericEdit, ArrayList<ViaCell> cells, String template, int tableColuna, int tableLinha, int descriptionColuna , int  descriptionLinha) throws Exception {

		File file;
		String value;

		
		file = new File(sFilename);

		if (!file.exists()) {
			file.createNewFile();
		} else {
			file.delete();
			file.createNewFile();
		}

		XSSFWorkbook myWorkBook =null;
		//Template
		
		File fTemp = new File(template);

		if (!fTemp.exists()) {
			if (template.trim()!="")
			{
				logger.error("Template not exist, check AS400 parameters");
				logger.error("Template: " + template);
			}
			myWorkBook = new XSSFWorkbook();
		}
		else
		{
			myWorkBook = new XSSFWorkbook(new FileInputStream(fTemp));
		}
			
		
		// Read and create the Excel file
		 
		

		CellStyle style = myWorkBook.createCellStyle();

		//style.setAlignment(HorizontalAlignment.RIGHT);
		
		//style.setAlignment(CellStyle.);

		XSSFSheet mySheet = null;
		if (fTemp.exists())
		{
			mySheet = myWorkBook.getSheetAt(0);
		}
		else
		{
			mySheet = myWorkBook.createSheet(description);
		}
		 

		XSSFRow myRow = null;
		XSSFCell myCell = null;

		// Descricao da Transacao

		myRow = mySheet.getRow( descriptionLinha);
		if (myRow == null) {
			myRow = mySheet.createRow( descriptionLinha);
		}

		myCell = myRow.getCell(descriptionColuna);
		if (myCell == null)
			myCell = myRow.createCell(descriptionColuna);
		myCell.setCellValue(description);
		myWorkBook.setSheetName(myWorkBook.getSheetIndex(mySheet), description);
		
		if (cells != null)
		{
			for (ViaCell cell : cells) {
			
				myRow = mySheet.getRow(cell.getLinha());
				
				if (myRow == null) {
					myRow = mySheet.createRow(cell.getLinha());
				}
				myCell = myRow.getCell(cell.getColuna());
				if (myCell == null)
					myCell = myRow.createCell(cell.getColuna());
				myCell.setCellValue(cell.getValue());
				myWorkBook.setSheetName(myWorkBook.getSheetIndex(mySheet), description);
				
			}
		}

		ArrayList<String> listRow;
		int iline = tableLinha;
		int iColum = tableColuna;
		CellStyle styleNumber;
		String sdecimais;
		int decimais;
		String sformat;
		DataFormat format = myWorkBook.createDataFormat();

		for (int i = 0; i < gv_list.size(); i++) {

			// Nomes das Colunas Excel e valores dos campos

			myRow = mySheet.getRow(iline);
			if (myRow == null) {
				myRow = mySheet.createRow(iline);
			}

			listRow = gv_list.get(i);

			for (int j = iColum; j < listRow.size() + iColum; j++) {

				// Campos
				myCell = myRow.getCell(j);

				if (myCell == null)
					myCell = myRow.createCell(j);

				value = listRow.get(j-iColum).trim();
				myCell.setCellValue(listRow.get(j-iColum).trim());
//				if (bNumericEdit.get(j-iColum)) {
//					// retira separador de milhares
//					value = value.replace(fMilhares, "");
//
//					// separador de decimais necessita de ser "."
//					value = value.replace(fDecimais, ".");
//					Pattern pattern = Pattern.compile(REGEX);
//					Matcher matcher = pattern.matcher(value);
//					if (matcher.matches()) {
//
//						if (value.contains(".")) {
//							styleNumber = myWorkBook.createCellStyle();
//							sdecimais = value.substring(value.indexOf(".") + 1);
//							decimais = sdecimais.length();
//							sformat = StringUtils.StrDup(decimais, "0");
//							sformat = "0.".concat(sformat);
//
//							styleNumber
//									.setDataFormat(format.getFormat(sformat));
//							myCell.setCellStyle(styleNumber);
//						}
//						myCell.setCellType(Cell.CELL_TYPE_NUMERIC);
//						myCell.setCellValue(Double
//								.parseDouble(changeNumeric(value)));
//
//					} else {
//						myCell.setCellValue(listRow.get(j-iColum).trim());
//					}
//				}
//
//				else {
//					myCell.setCellValue(listRow.get(j-iColum).trim());
//				}

			}

			iline++;
		}

		System.out.println("getLastCellNum() -> " + myRow.getLastCellNum());
		for (int i = 0; i < myRow.getLastCellNum(); i++) {
			mySheet.autoSizeColumn(i);

		}

		// CONSTRUIR O EXCEL

		FileOutputStream out = new FileOutputStream(sFilename);
		myWorkBook.write(out);
		System.out.println("Writing on XLSX file Finished...");
		myWorkBook.close();
		myWorkBook = null;
		out.close();
		out = null;

	}

	public String changeNumeric(String str) {

		boolean bNeg = false;
		for (int i = 0; i <= str.length() - 1; i++) {
			if (str.charAt(i) == '-') {
				str = str.replace('-', ' ');
				bNeg = true;
			}

			if (Convert.str2int(String.valueOf(str.charAt(i))) > 0) {
				break;
			}

			if (Convert.str2int(String.valueOf(str.charAt(i))) == 0) {
				if (i == str.length() - 4) {
					if (!String.valueOf(str.charAt(i + 1)).equals(".")) {
						str = StringUtils.replaceCharAt(str, i, ' ');
					} else {
						break;
					}
				} else {
					str = StringUtils.replaceCharAt(str, i, ' ');
				}

			}

		}
		if (str.trim().equals("")) {
			str = StringUtils.StrDup(str.length() - 1, " ") + "0";
		}
		return bNeg ? "-" + str.trim() : str.trim();
	}

	public static String fileName(String transaction)
			throws NoSuchAlgorithmException {

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		String date = sdf.format(new Date());
		String str = transaction + date;
		str = str.replace(" ", "");
		str = str.replace("-", "");
		str = str.replace(":", "");
		str = str.replace(".", "");

		MessageDigest md = MessageDigest.getInstance("MD5");
		byte[] digest = md.digest(str.getBytes());
		StringBuilder sb = new StringBuilder();
		for (byte b : digest) {
			StringBuilder sbTemp = new StringBuilder();
			sbTemp.append(Integer.toHexString((int) (b & 0xff)));

			if (sbTemp.length() < 2) {
				sbTemp.insert(0, '0');
			}
			sb.append(sbTemp);
		}

		return sb.toString();
	}
	
	public class ViaCell {

		
		public ViaCell(){}
		String value;
		int coluna;
		int linha;
		public String getValue() {
			return value;
		}
		public void setValue(String value) {
			this.value = value;
		}
		public int getColuna() {
			return coluna;
		}
		public void setColuna(int coluna) {
			this.coluna = coluna;
		}
		public int getLinha() {
			return linha;
		}
		public void setLinha(int linha) {
			this.linha = linha;
		}
		
	}
}
