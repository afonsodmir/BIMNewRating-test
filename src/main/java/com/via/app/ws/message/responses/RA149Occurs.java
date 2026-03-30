package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA149Occurs  {

    //Occurs fields or both
        String TIPO = "";
        String TIPODESC = "";
        String VALOROIC = "";
        String VALORBIM = "";
        String NCENTRISCO = "";
        String QUOTA = "";

    public String getTIPO() {
        return TIPO;
    }
    public void setTIPO(String TIPO) {
        this.TIPO = TIPO;
    }
    public String getTIPODESC() {
        return TIPODESC;
    }
    public void setTIPODESC(String TIPODESC) {
        this.TIPODESC = TIPODESC;
    }
    public String getVALOROIC() {
        return VALOROIC;
    }
    public void setVALOROIC(String VALOROIC) {
        this.VALOROIC = VALOROIC;
    }
    public String getVALORBIM() {
        return VALORBIM;
    }
    public void setVALORBIM(String VALORBIM) {
        this.VALORBIM = VALORBIM;
    }
    public String getNCENTRISCO() {
        return NCENTRISCO;
    }
    public void setNCENTRISCO(String NCENTRISCO) {
        this.NCENTRISCO = NCENTRISCO;
    }
    public String getQUOTA() {
        return QUOTA;
    }
    public void setQUOTA(String QUOTA) {
        this.QUOTA = QUOTA;
    }
	
	@Override
	public String toString() {
		return "{ \"tipo\": \"" + Format.formatString(TIPO) + "\", \"tipodesc\": \"" + Format.formatString(TIPODESC) + "\", \"valoroic\": \"" + Format.formatString(VALOROIC) + "\", \"valorbim\": \"" + Format.formatString(VALORBIM) + "\", \"ncentrisco\": \"" + Format.formatString(NCENTRISCO) + "\", \"quota\": \"" + Format.formatString(QUOTA) + "\"" + "}";
	}

}
