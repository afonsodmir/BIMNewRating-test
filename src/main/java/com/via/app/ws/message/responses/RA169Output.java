package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA169Output  {

    //Output fields or both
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
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment_pag\": \"" + Format.formatString(IDCOMENT_PAG) + "\"" + "}";
	}
}
