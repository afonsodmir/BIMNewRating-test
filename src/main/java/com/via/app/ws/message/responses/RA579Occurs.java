package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA579Occurs  {

    //Occurs fields or both
        String EXERCICIO = "";
        String VERSAO = "";
        String VERSAO_RD = "";
        String DTCRIACAO = "";
        String DTULTALT = "";
        String DESCESTADO = "";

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
    public String getVERSAO_RD() {
        return VERSAO_RD;
    }
    public void setVERSAO_RD(String VERSAO_RD) {
        this.VERSAO_RD = VERSAO_RD;
    }
    public String getDTCRIACAO() {
        return DTCRIACAO;
    }
    public void setDTCRIACAO(String DTCRIACAO) {
        this.DTCRIACAO = DTCRIACAO;
    }
    public String getDTULTALT() {
        return DTULTALT;
    }
    public void setDTULTALT(String DTULTALT) {
        this.DTULTALT = DTULTALT;
    }
    public String getDESCESTADO() {
        return DESCESTADO;
    }
    public void setDESCESTADO(String DESCESTADO) {
        this.DESCESTADO = DESCESTADO;
    }
	
	@Override
	public String toString() {
		return "{ \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"versao_rd\": \"" + Format.formatString(VERSAO_RD) + "\", \"dtcriacao\": \"" + Format.formatString(DTCRIACAO) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"descestado\": \"" + Format.formatString(DESCESTADO) + "\"" + "}";
	}

}
