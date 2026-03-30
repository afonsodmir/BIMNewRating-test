package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA819Occurs  {

    //Occurs fields or both
        String NCAMPO = "";
        String ATRIBUTO = "";
        String VALORANT = "";
        String VALORACT = "";
        String INDALTMOD = "";
        String INDCALCGR = "";

    public String getNCAMPO() {
        return NCAMPO;
    }
    public void setNCAMPO(String NCAMPO) {
        this.NCAMPO = NCAMPO;
    }
    public String getATRIBUTO() {
        return ATRIBUTO;
    }
    public void setATRIBUTO(String ATRIBUTO) {
        this.ATRIBUTO = ATRIBUTO;
    }
    public String getVALORANT() {
        return VALORANT;
    }
    public void setVALORANT(String VALORANT) {
        this.VALORANT = VALORANT;
    }
    public String getVALORACT() {
        return VALORACT;
    }
    public void setVALORACT(String VALORACT) {
        this.VALORACT = VALORACT;
    }
    public String getINDALTMOD() {
        return INDALTMOD;
    }
    public void setINDALTMOD(String INDALTMOD) {
        this.INDALTMOD = INDALTMOD;
    }
    public String getINDCALCGR() {
        return INDCALCGR;
    }
    public void setINDCALCGR(String INDCALCGR) {
        this.INDCALCGR = INDCALCGR;
    }
	
	@Override
	public String toString() {
		return "{ \"ncampo\": \"" + Format.formatString(NCAMPO) + "\", \"atributo\": \"" + Format.formatString(ATRIBUTO) + "\", \"valorant\": \"" + Format.formatString(VALORANT) + "\", \"valoract\": \"" + Format.formatString(VALORACT) + "\", \"indaltmod\": \"" + Format.formatString(INDALTMOD) + "\", \"indcalcgr\": \"" + Format.formatString(INDCALCGR) + "\"" + "}";
	}

}
