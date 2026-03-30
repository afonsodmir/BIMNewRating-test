package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA551Output  {

    //Output fields or both
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDTIPODOC = "";
        String NOME = "";
        String IDCOMENT = "";
        String NOMESERVIDOR = "";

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
    public String getIDTIPODOC() {
        return IDTIPODOC;
    }
    public void setIDTIPODOC(String IDTIPODOC) {
        this.IDTIPODOC = IDTIPODOC;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getNOMESERVIDOR() {
        return NOMESERVIDOR;
    }
    public void setNOMESERVIDOR(String NOMESERVIDOR) {
        this.NOMESERVIDOR = NOMESERVIDOR;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idtipodoc\": \"" + Format.formatString(IDTIPODOC) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"nomeservidor\": \"" + Format.formatString(NOMESERVIDOR) + "\"" + "}";
	}
}
