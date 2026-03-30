package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA349Occurs  {

    //Occurs fields or both
        String INDICE = "";
        String NOME = "";
        String PESO = "";

    public String getINDICE() {
        return INDICE;
    }
    public void setINDICE(String INDICE) {
        this.INDICE = INDICE;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getPESO() {
        return PESO;
    }
    public void setPESO(String PESO) {
        this.PESO = PESO;
    }
	
	@Override
	public String toString() {
		return "{ \"indice\": \"" + Format.formatString(INDICE) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"peso\": \"" + Format.formatString(PESO) + "\"" + "}";
	}

}
