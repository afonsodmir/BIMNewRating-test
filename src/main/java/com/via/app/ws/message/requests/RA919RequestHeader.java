package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA919RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String IDPEDIDO_PAG = "";
        String DTINICIO = "";
        String DTFIM = "";
        String IDMAPA = "";
        String DESCMAPA = "";

    public String getIDPEDIDO_PAG() {
        return IDPEDIDO_PAG;
    }
    public void setIDPEDIDO_PAG(String IDPEDIDO_PAG) {
        this.IDPEDIDO_PAG = IDPEDIDO_PAG;
    }
    public String getDTINICIO() {
        return DTINICIO;
    }
    public void setDTINICIO(String DTINICIO) {
        this.DTINICIO = DTINICIO;
    }
    public String getDTFIM() {
        return DTFIM;
    }
    public void setDTFIM(String DTFIM) {
        this.DTFIM = DTFIM;
    }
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
	
	@Override
	public String toString() {
		return "{ \"idpedido_pag\": \"" + Format.formatString(IDPEDIDO_PAG) + "\", \"dtinicio\": \"" + Format.formatString(DTINICIO) + "\", \"dtfim\": \"" + Format.formatString(DTFIM) + "\", \"idmapa\": \"" + Format.formatString(IDMAPA) + "\", \"descmapa\": \"" + Format.formatString(DESCMAPA) + "\", "+ super.toString() + "}";
	}

}
