package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA509Occurs  {

    //Occurs fields or both
        String EXERCICIO = "";
        String EXERCICIO_RD = "";
        String VERSAOVIG = "";
        String VERSAOVIG_RD = "";
        String VERSAOCUR = "";
        String VERSAOCUR_RD = "";
        String DTCRIACAO = "";
        String DTULTALT = "";
        String DESCESTADO = "";

    public String getEXERCICIO() {
        return EXERCICIO;
    }
    public void setEXERCICIO(String EXERCICIO) {
        this.EXERCICIO = EXERCICIO;
    }
    public String getEXERCICIO_RD() {
        return EXERCICIO_RD;
    }
    public void setEXERCICIO_RD(String EXERCICIO_RD) {
        this.EXERCICIO_RD = EXERCICIO_RD;
    }
    public String getVERSAOVIG() {
        return VERSAOVIG;
    }
    public void setVERSAOVIG(String VERSAOVIG) {
        this.VERSAOVIG = VERSAOVIG;
    }
    public String getVERSAOVIG_RD() {
        return VERSAOVIG_RD;
    }
    public void setVERSAOVIG_RD(String VERSAOVIG_RD) {
        this.VERSAOVIG_RD = VERSAOVIG_RD;
    }
    public String getVERSAOCUR() {
        return VERSAOCUR;
    }
    public void setVERSAOCUR(String VERSAOCUR) {
        this.VERSAOCUR = VERSAOCUR;
    }
    public String getVERSAOCUR_RD() {
        return VERSAOCUR_RD;
    }
    public void setVERSAOCUR_RD(String VERSAOCUR_RD) {
        this.VERSAOCUR_RD = VERSAOCUR_RD;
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
		return "{ \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"exercicio_rd\": \"" + Format.formatString(EXERCICIO_RD) + "\", \"versaovig\": \"" + Format.formatString(VERSAOVIG) + "\", \"versaovig_rd\": \"" + Format.formatString(VERSAOVIG_RD) + "\", \"versaocur\": \"" + Format.formatString(VERSAOCUR) + "\", \"versaocur_rd\": \"" + Format.formatString(VERSAOCUR_RD) + "\", \"dtcriacao\": \"" + Format.formatString(DTCRIACAO) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"descestado\": \"" + Format.formatString(DESCESTADO) + "\"" + "}";
	}

}
