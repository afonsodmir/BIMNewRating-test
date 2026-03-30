package com.via.app.relatorios;

public class Constants {

	private Constants() { throw new IllegalStateException("Utility class!");}
	
	public static final String CIF = "360";
	public static final String WS_VERSION = "1";
	public static final String CORE_SYS = "AS400";
	public static final String APP_VERSION = "2.0";
	
	public static final String EXTENTION_PDF = ".pdf";
	public static final String EXTENTION_WORD = ".docx";
	public static final String EXTENTION_EXCEL = ".xlsx";
	
	public static final String FILES_DEST_FOLDER = "D:\\workspaces\\BimReports\\files";
	public static final String PARAMS_LOCATION = "D:\\workspaces\\BimReports";
	
	public static final String SERV_CODE_GENERATE_REPORT = "RM279";
	
	public static final float PDF_PAD_SPACE_BODY = 100f;
	public static final float PDF_PAD_SPACE_HEADERS = 200f;
}
