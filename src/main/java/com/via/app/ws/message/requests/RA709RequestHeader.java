package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA709RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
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
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio_pag\": \"" + Format.formatString(EXERCICIO_PAG) + "\", "+ super.toString() + "}";
	}

}
