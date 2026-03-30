package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA701RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAORVA = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getEXERCICIO() {
        return EXERCICIO;
    }
    public void setEXERCICIO(String EXERCICIO) {
        this.EXERCICIO = EXERCICIO;
    }
    public String getVERSAORVA() {
        return VERSAORVA;
    }
    public void setVERSAORVA(String VERSAORVA) {
        this.VERSAORVA = VERSAORVA;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", "+ super.toString() + "}";
	}

}
