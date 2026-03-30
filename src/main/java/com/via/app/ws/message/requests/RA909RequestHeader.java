package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA909RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String IDMAPA_PAG = "";

    public String getIDMAPA_PAG() {
        return IDMAPA_PAG;
    }
    public void setIDMAPA_PAG(String IDMAPA_PAG) {
        this.IDMAPA_PAG = IDMAPA_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"idmapa_pag\": \"" + Format.formatString(IDMAPA_PAG) + "\", "+ super.toString() + "}";
	}

}
