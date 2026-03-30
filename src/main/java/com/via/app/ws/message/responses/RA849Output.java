package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA849Output  {

    //Output fields or both
        String CIF = "";
        String EXERCICIO_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getEXERCICIO_PAG() {
        return EXERCICIO_PAG;
    }
    public void setEXERCICIO_PAG(String EXERCICIO_PAG) {
        this.EXERCICIO_PAG = EXERCICIO_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio_pag\": \"" + Format.formatString(EXERCICIO_PAG) + "\"" + "}";
	}
}
