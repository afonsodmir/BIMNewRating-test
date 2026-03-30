package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA161Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String IDGR = "";
        String IDCOMENT = "";
        String COMENTARIO = "";
        String NOME = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getCOMENTARIO() {
        return COMENTARIO;
    }
    public void setCOMENTARIO(String COMENTARIO) {
        this.COMENTARIO = COMENTARIO;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"comentario\": \"" + Format.formatString(COMENTARIO) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", "+ super.toString() + "}";
	}


}
