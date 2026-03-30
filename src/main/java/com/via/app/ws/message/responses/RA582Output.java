package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA582Output  {

    //Output fields or both
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDCOMENT = "";
        String IDANEXO = "";
        String NOME_SERVIDOR = "";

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
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getIDANEXO() {
        return IDANEXO;
    }
    public void setIDANEXO(String IDANEXO) {
        this.IDANEXO = IDANEXO;
    }
    public String getNOME_SERVIDOR() {
        return NOME_SERVIDOR;
    }
    public void setNOME_SERVIDOR(String NOME_SERVIDOR) {
        this.NOME_SERVIDOR = NOME_SERVIDOR;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"idanexo\": \"" + Format.formatString(IDANEXO) + "\", \"nome_servidor\": \"" + Format.formatString(NOME_SERVIDOR) + "\"" + "}";
	}
}
