package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA829Occurs  {

    //Occurs fields or both
        String NCAMPO = "";
        String ATRIBUTO = "";
        String VALORANT = "";
        String VALORACT = "";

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
	
	@Override
	public String toString() {
		return "{ \"ncampo\": \"" + Format.formatString(NCAMPO) + "\", \"atributo\": \"" + Format.formatString(ATRIBUTO) + "\", \"valorant\": \"" + Format.formatString(VALORANT) + "\", \"valoract\": \"" + Format.formatString(VALORACT) + "\"" + "}";
	}

}
