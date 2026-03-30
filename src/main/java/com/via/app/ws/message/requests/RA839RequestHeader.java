package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA839RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String DTALTMIN = "";
        String DTALTMAX = "";
        String IDGR_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getDTALTMIN() {
        return DTALTMIN;
    }
    public void setDTALTMIN(String DTALTMIN) {
        this.DTALTMIN = DTALTMIN;
    }
    public String getDTALTMAX() {
        return DTALTMAX;
    }
    public void setDTALTMAX(String DTALTMAX) {
        this.DTALTMAX = DTALTMAX;
    }
    public String getIDGR_PAG() {
        return IDGR_PAG;
    }
    public void setIDGR_PAG(String IDGR_PAG) {
        this.IDGR_PAG = IDGR_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"dtaltmin\": \"" + Format.formatString(DTALTMIN) + "\", \"dtaltmax\": \"" + Format.formatString(DTALTMAX) + "\", \"idgr_pag\": \"" + Format.formatString(IDGR_PAG) + "\", "+ super.toString() + "}";
	}

}
