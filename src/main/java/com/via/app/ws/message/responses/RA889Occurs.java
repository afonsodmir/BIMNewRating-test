package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA889Occurs  {

    //Occurs fields or both
        String IDCHECKPOINT = "";
        String CHECKPOINT = "";
        String VALIDADO = "";

    public String getIDCHECKPOINT() {
        return IDCHECKPOINT;
    }
    public void setIDCHECKPOINT(String IDCHECKPOINT) {
        this.IDCHECKPOINT = IDCHECKPOINT;
    }
    public String getCHECKPOINT() {
        return CHECKPOINT;
    }
    public void setCHECKPOINT(String CHECKPOINT) {
        this.CHECKPOINT = CHECKPOINT;
    }
    public String getVALIDADO() {
        return VALIDADO;
    }
    public void setVALIDADO(String VALIDADO) {
        this.VALIDADO = VALIDADO;
    }
	
	@Override
	public String toString() {
		return "{ \"idcheckpoint\": \"" + Format.formatString(IDCHECKPOINT) + "\", \"checkpoint\": \"" + Format.formatString(CHECKPOINT) + "\", \"validado\": \"" + Format.formatString(VALIDADO) + "\"" + "}";
	}

}
