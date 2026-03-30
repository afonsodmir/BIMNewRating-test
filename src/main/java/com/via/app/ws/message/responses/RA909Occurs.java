package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA909Occurs  {

    //Occurs fields or both
        String IDMAPA = "";
        String DESCMAPA = "";
        String SOLICITMAPA_RD = "";
        String RESULTMAPA_RD = "";

    public String getIDMAPA() {
        return IDMAPA;
    }
    public void setIDMAPA(String IDMAPA) {
        this.IDMAPA = IDMAPA;
    }
    public String getDESCMAPA() {
        return DESCMAPA;
    }
    public void setDESCMAPA(String DESCMAPA) {
        this.DESCMAPA = DESCMAPA;
    }
    public String getSOLICITMAPA_RD() {
        return SOLICITMAPA_RD;
    }
    public void setSOLICITMAPA_RD(String SOLICITMAPA_RD) {
        this.SOLICITMAPA_RD = SOLICITMAPA_RD;
    }
    public String getRESULTMAPA_RD() {
        return RESULTMAPA_RD;
    }
    public void setRESULTMAPA_RD(String RESULTMAPA_RD) {
        this.RESULTMAPA_RD = RESULTMAPA_RD;
    }
	
	@Override
	public String toString() {
		return "{ \"idmapa\": \"" + Format.formatString(IDMAPA) + "\", \"descmapa\": \"" + Format.formatString(DESCMAPA) + "\", \"solicitmapa_rd\": \"" + Format.formatString(SOLICITMAPA_RD) + "\", \"resultmapa_rd\": \"" + Format.formatString(RESULTMAPA_RD) + "\"" + "}";
	}

}
