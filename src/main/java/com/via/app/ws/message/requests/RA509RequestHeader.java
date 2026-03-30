package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA509RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String NOME = "";
        String EXERCICIO_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getEXERCICIO_PAG() {
        return EXERCICIO_PAG;
    }
    public void setEXERCICIO_PAG(String EXERCICIO_PAG) {
        this.EXERCICIO_PAG = EXERCICIO_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"exercicio_pag\": \"" + Format.formatString(EXERCICIO_PAG) + "\", "+ super.toString() + "}";
	}

}
