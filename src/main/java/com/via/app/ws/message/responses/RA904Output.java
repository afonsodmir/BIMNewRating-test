package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA904Output  {

    //Output fields or both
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
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"data\": \"" + Format.formatString(DATA) + "\"" + "}";
	}
}
