package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA189RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CODTABLE = "";
        String CAMPOF = "";
        String CAMPO_PAG = "";

    public String getCODTABLE() {
        return CODTABLE;
    }
    public void setCODTABLE(String CODTABLE) {
        this.CODTABLE = CODTABLE;
    }
    public String getCAMPOF() {
        return CAMPOF;
    }
    public void setCAMPOF(String CAMPOF) {
        this.CAMPOF = CAMPOF;
    }
    public String getCAMPO_PAG() {
        return CAMPO_PAG;
    }
    public void setCAMPO_PAG(String CAMPO_PAG) {
        this.CAMPO_PAG = CAMPO_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"codtable\": \"" + Format.formatString(CODTABLE) + "\", \"campof\": \"" + Format.formatString(CAMPOF) + "\", \"campo_pag\": \"" + Format.formatString(CAMPO_PAG) + "\", "+ super.toString() + "}";
	}

}
