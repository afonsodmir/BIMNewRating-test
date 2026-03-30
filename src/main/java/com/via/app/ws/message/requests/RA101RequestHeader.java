package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA101RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String XNUC = "";

    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
	
	@Override
	public String toString() {
		return "{ \"xnuc\": \"" + Format.formatString(XNUC) + "\", "+ super.toString() + "}";
	}

}
