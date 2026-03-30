package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA831Occurs  {

    //Occurs fields or both
        String NCAMPO = "";
        String ATRIBUTO = "";
        String VALOR = "";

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
    public String getVALOR() {
        return VALOR;
    }
    public void setVALOR(String VALOR) {
        this.VALOR = VALOR;
    }
	
	@Override
	public String toString() {
		return "{ \"ncampo\": \"" + Format.formatString(NCAMPO) + "\", \"atributo\": \"" + Format.formatString(ATRIBUTO) + "\", \"valor\": \"" + Format.formatString(VALOR) + "\"" + "}";
	}

}
