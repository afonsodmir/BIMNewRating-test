package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA901RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String MODELO = "";
        String DATA = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getMODELO() {
        return MODELO;
    }
    public void setMODELO(String MODELO) {
        this.MODELO = MODELO;
    }
    public String getDATA() {
        return DATA;
    }
    public void setDATA(String DATA) {
        this.DATA = DATA;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"modelo\": \"" + Format.formatString(MODELO) + "\", \"data\": \"" + Format.formatString(DATA) + "\", "+ super.toString() + "}";
	}

}
