package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA309Occurs  {

    //Occurs fields or both
        String INDICE = "";
        String NOME = "";
        String CAPSOCIAL = "";
        String CLIENTEBIM = "";
        String DATA = "";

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
    public String getCAPSOCIAL() {
        return CAPSOCIAL;
    }
    public void setCAPSOCIAL(String CAPSOCIAL) {
        this.CAPSOCIAL = CAPSOCIAL;
    }
    public String getCLIENTEBIM() {
        return CLIENTEBIM;
    }
    public void setCLIENTEBIM(String CLIENTEBIM) {
        this.CLIENTEBIM = CLIENTEBIM;
    }
    public String getDATA() {
        return DATA;
    }
    public void setDATA(String DATA) {
        this.DATA = DATA;
    }
	
	@Override
	public String toString() {
		return "{ \"indice\": \"" + Format.formatString(INDICE) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"capsocial\": \"" + Format.formatString(CAPSOCIAL) + "\", \"clientebim\": \"" + Format.formatString(CLIENTEBIM) + "\", \"data\": \"" + Format.formatString(DATA) + "\"" + "}";
	}

}
