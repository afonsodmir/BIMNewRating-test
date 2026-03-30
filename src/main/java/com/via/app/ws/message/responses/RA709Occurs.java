package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA709Occurs  {

    //Occurs fields or both
        String EXERCICIO = "";
        String EXERCICIO_RD = "";
        String VERSAOVIG = "";
        String VERSAOVIG_RD = "";
        String VERSAOCUR = "";
        String VERSAOCUR_RD = "";
        String CAE = "";
        String TEMPLATE = "";
        String ESTADO = "";
        String XNUC = "";
        String DTULTALT = "";
        String CRIACAORVA = "";
        String CRIACAORVA_RD = "";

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
    public String getCAE() {
        return CAE;
    }
    public void setCAE(String CAE) {
        this.CAE = CAE;
    }
    public String getTEMPLATE() {
        return TEMPLATE;
    }
    public void setTEMPLATE(String TEMPLATE) {
        this.TEMPLATE = TEMPLATE;
    }
    public String getESTADO() {
        return ESTADO;
    }
    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getDTULTALT() {
        return DTULTALT;
    }
    public void setDTULTALT(String DTULTALT) {
        this.DTULTALT = DTULTALT;
    }
    public String getCRIACAORVA() {
        return CRIACAORVA;
    }
    public void setCRIACAORVA(String CRIACAORVA) {
        this.CRIACAORVA = CRIACAORVA;
    }
    public String getCRIACAORVA_RD() {
        return CRIACAORVA_RD;
    }
    public void setCRIACAORVA_RD(String CRIACAORVA_RD) {
        this.CRIACAORVA_RD = CRIACAORVA_RD;
    }
	
	@Override
	public String toString() {
		return "{ \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"exercicio_rd\": \"" + Format.formatString(EXERCICIO_RD) + "\", \"versaovig\": \"" + Format.formatString(VERSAOVIG) + "\", \"versaovig_rd\": \"" + Format.formatString(VERSAOVIG_RD) + "\", \"versaocur\": \"" + Format.formatString(VERSAOCUR) + "\", \"versaocur_rd\": \"" + Format.formatString(VERSAOCUR_RD) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"template\": \"" + Format.formatString(TEMPLATE) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"criacaorva\": \"" + Format.formatString(CRIACAORVA) + "\", \"criacaorva_rd\": \"" + Format.formatString(CRIACAORVA_RD) + "\"" + "}";
	}

}
