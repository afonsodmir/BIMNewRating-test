package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA102RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String XNUC = "";
        String CAPLIC = "";
        String COPCAO = "";
        String CSUBOPCAO = "";

    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getCAPLIC() {
        return CAPLIC;
    }
    public void setCAPLIC(String CAPLIC) {
        this.CAPLIC = CAPLIC;
    }
    public String getCOPCAO() {
        return COPCAO;
    }
    public void setCOPCAO(String COPCAO) {
        this.COPCAO = COPCAO;
    }
    public String getCSUBOPCAO() {
        return CSUBOPCAO;
    }
    public void setCSUBOPCAO(String CSUBOPCAO) {
        this.CSUBOPCAO = CSUBOPCAO;
    }
	
	@Override
	public String toString() {
		return "{ \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"caplic\": \"" + Format.formatString(CAPLIC) + "\", \"copcao\": \"" + Format.formatString(COPCAO) + "\", \"csubopcao\": \"" + Format.formatString(CSUBOPCAO) + "\", "+ super.toString() + "}";
	}

}