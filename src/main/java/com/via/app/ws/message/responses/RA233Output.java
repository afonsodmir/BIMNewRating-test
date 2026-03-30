package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA233Output  {

    //Output fields or both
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
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\"" + "}";
	}
}
