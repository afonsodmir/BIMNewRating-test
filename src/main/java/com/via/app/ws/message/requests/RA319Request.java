package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA319Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String INDICE = "";
        String NOME = "";
        String CAPSOCIAL = "";
        String CLIENTEBIM = "";
        String DATA = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getEXERCICIO() {
        return EXERCICIO;
    }
    public void setEXERCICIO(String EXERCICIO) {
        this.EXERCICIO = EXERCICIO;
    }
    public String getVERSAO() {
        return VERSAO;
    }
    public void setVERSAO(String VERSAO) {
        this.VERSAO = VERSAO;
    }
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
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"indice\": \"" + Format.formatString(INDICE) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"capsocial\": \"" + Format.formatString(CAPSOCIAL) + "\", \"clientebim\": \"" + Format.formatString(CLIENTEBIM) + "\", \"data\": \"" + Format.formatString(DATA) + "\", "+ super.toString() + "}";
	}


}
