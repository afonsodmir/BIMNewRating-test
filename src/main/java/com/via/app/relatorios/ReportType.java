package com.via.app.relatorios;

public enum ReportType {

	RESUMO("resumo"),
	INPUT_PE("inputPe"),
	INPUT_NIRF("inputNirf"),
	NORMALIZADO("normalizado"),
	INDRACIOS("indracios");
	
	private String sReportType = "";
	
	private ReportType(String reportType) {
		this.sReportType = reportType;
	}
	
	public static ReportType getReportTypeFromString(String reportType) {
		
		for(ReportType myReportType : ReportType.values()) {
			if(myReportType.toString().equals(reportType)) return myReportType;
		}
		
		return null;
	}

	public static String getReportTypeToCentral(ReportType reportType) {
		
		switch(reportType) {
			
			case INPUT_NIRF:
				return "1";
				
			case INPUT_PE:
				return "2";
				
			case RESUMO:
				return "3";
				
			case NORMALIZADO:
				return "4";
				
			case INDRACIOS:
				return "5";	
				
			default:
				return null;
		}
	}
	
	@Override
	public String toString() {
		return sReportType;
	}
}
