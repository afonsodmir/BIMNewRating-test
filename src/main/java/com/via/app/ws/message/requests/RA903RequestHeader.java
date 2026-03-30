package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA903RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String IDPEDIDO = "";
        String CUSERID = "";

    public String getIDPEDIDO() {
        return IDPEDIDO;
    }
    public void setIDPEDIDO(String IDPEDIDO) {
        this.IDPEDIDO = IDPEDIDO;
    }
    public String getCUSERID() {
        return CUSERID;
    }
    public void setCUSERID(String CUSERID) {
        this.CUSERID = CUSERID;
    }
	
	@Override
	public String toString() {
		return "{ \"idpedido\": \"" + Format.formatString(IDPEDIDO) + "\", \"cuserid\": \"" + Format.formatString(CUSERID) + "\", "+ super.toString() + "}";
	}

}
