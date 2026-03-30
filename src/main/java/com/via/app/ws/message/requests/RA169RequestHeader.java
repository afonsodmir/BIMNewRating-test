package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA169RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String IDGR = "";
        String IDCOMENT_PAG = "";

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
    public String getIDCOMENT_PAG() {
        return IDCOMENT_PAG;
    }
    public void setIDCOMENT_PAG(String IDCOMENT_PAG) {
        this.IDCOMENT_PAG = IDCOMENT_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment_pag\": \"" + Format.formatString(IDCOMENT_PAG) + "\", "+ super.toString() + "}";
	}

}
