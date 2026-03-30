package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA189Output  {

    //Output fields or both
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
		
		return "{ \"codtable\": \"" + Format.formatString(CODTABLE) + "\", \"campof\": \"" + Format.formatString(CAMPOF) + "\", \"campo_pag\": \"" + Format.formatString(CAMPO_PAG) + "\"" + "}";
	}
}
