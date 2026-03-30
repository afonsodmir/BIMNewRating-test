package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA909Output  {

    //Output fields or both
        String IDMAPA_PAG = "";

    public String getIDMAPA_PAG() {
        return IDMAPA_PAG;
    }
    public void setIDMAPA_PAG(String IDMAPA_PAG) {
        this.IDMAPA_PAG = IDMAPA_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"idmapa_pag\": \"" + Format.formatString(IDMAPA_PAG) + "\"" + "}";
	}
}
