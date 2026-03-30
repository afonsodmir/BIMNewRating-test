package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA904RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String DATA = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getDATA() {
        return DATA;
    }
    public void setDATA(String DATA) {
        this.DATA = DATA;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"data\": \"" + Format.formatString(DATA) + "\", "+ super.toString() + "}";
	}

}
