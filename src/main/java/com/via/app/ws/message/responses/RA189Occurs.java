package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA189Occurs  {

    //Occurs fields or both
        String CAMPO = "";
        String DESCRITIVO = "";

    public String getCAMPO() {
        return CAMPO;
    }
    public void setCAMPO(String CAMPO) {
        this.CAMPO = CAMPO;
    }
    public String getDESCRITIVO() {
        return DESCRITIVO;
    }
    public void setDESCRITIVO(String DESCRITIVO) {
        this.DESCRITIVO = DESCRITIVO;
    }
	
	@Override
	public String toString() {
		return "{ \"campo\": \"" + Format.formatString(CAMPO) + "\", \"descritivo\": \"" + Format.formatString(DESCRITIVO) + "\"" + "}";
	}

}
