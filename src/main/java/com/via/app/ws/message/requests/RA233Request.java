package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA233Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String XNUC = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", "+ super.toString() + "}";
	}


}
