package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA901Output  {

    //Output fields or both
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
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"modelo\": \"" + Format.formatString(MODELO) + "\", \"data\": \"" + Format.formatString(DATA) + "\"" + "}";
	}
}
