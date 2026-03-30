package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA902Output  {

    //Output fields or both
        String CIF = "";
        String XNUC = "";
        String GRPACCOES = "";
        String DATA = "";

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
    public String getGRPACCOES() {
        return GRPACCOES;
    }
    public void setGRPACCOES(String GRPACCOES) {
        this.GRPACCOES = GRPACCOES;
    }
    public String getDATA() {
        return DATA;
    }
    public void setDATA(String DATA) {
        this.DATA = DATA;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"grpaccoes\": \"" + Format.formatString(GRPACCOES) + "\", \"data\": \"" + Format.formatString(DATA) + "\"" + "}";
	}
}
