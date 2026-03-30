package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA412Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String IDGR = "";
        String IDCOMENT = "";
        String COMENTARIO = "";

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
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"comentario\": \"" + Format.formatString(COMENTARIO) + "\", "+ super.toString() + "}";
	}


}
