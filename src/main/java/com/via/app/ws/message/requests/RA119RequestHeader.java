package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA119RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String IDGR = "";
        String IDALERTA_PAG = "";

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
    public String getIDALERTA_PAG() {
        return IDALERTA_PAG;
    }
    public void setIDALERTA_PAG(String IDALERTA_PAG) {
        this.IDALERTA_PAG = IDALERTA_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idalerta_pag\": \"" + Format.formatString(IDALERTA_PAG) + "\", "+ super.toString() + "}";
	}

}
