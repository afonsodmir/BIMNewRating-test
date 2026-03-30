package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA903Output  {

    //Output fields or both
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
		
		return "{ \"idpedido\": \"" + Format.formatString(IDPEDIDO) + "\", \"cuserid\": \"" + Format.formatString(CUSERID) + "\"" + "}";
	}
}
