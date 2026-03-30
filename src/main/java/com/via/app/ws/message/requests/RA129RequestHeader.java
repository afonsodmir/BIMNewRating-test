package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA129RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String IDGR = "";
        String IDOPERACOES_PAG = "";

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
    public String getIDOPERACOES_PAG() {
        return IDOPERACOES_PAG;
    }
    public void setIDOPERACOES_PAG(String IDOPERACOES_PAG) {
        this.IDOPERACOES_PAG = IDOPERACOES_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idoperacoes_pag\": \"" + Format.formatString(IDOPERACOES_PAG) + "\", "+ super.toString() + "}";
	}

}
