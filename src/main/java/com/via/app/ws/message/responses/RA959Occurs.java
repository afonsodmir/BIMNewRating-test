package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA959Occurs  {

    //Occurs fields or both
        String IDAUDIT = "";
        String CIF = "";
        String EXERCICIO = "";
        String VERSAORVA = "";
        String VERSAODF = "";
        String IDGR = "";
        String DTHORA = "";
        String DTHORA_RD = "";
        String XNUC = "";
        String ACCAO = "";
        String CHAVEELECT = "";							   

    public String getIDAUDIT() {
        return IDAUDIT;
    }
    public void setIDAUDIT(String IDAUDIT) {
        this.IDAUDIT = IDAUDIT;
    }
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
    public String getVERSAORVA() {
        return VERSAORVA;
    }
    public void setVERSAORVA(String VERSAORVA) {
        this.VERSAORVA = VERSAORVA;
    }
    public String getVERSAODF() {
        return VERSAODF;
    }
    public void setVERSAODF(String VERSAODF) {
        this.VERSAODF = VERSAODF;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getDTHORA() {
        return DTHORA;
    }
    public void setDTHORA(String DTHORA) {
        this.DTHORA = DTHORA;
    }
    public String getDTHORA_RD() {
        return DTHORA_RD;
    }
    public void setDTHORA_RD(String DTHORA_RD) {
        this.DTHORA_RD = DTHORA_RD;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getACCAO() {
        return ACCAO;
    }
    public void setACCAO(String ACCAO) {
        this.ACCAO = ACCAO;
    }
    public String getCHAVEELECT() {
        return CHAVEELECT;
    }
    public void setCHAVEELECT(String CHAVEELECT) {
        this.CHAVEELECT = CHAVEELECT;
    }
	
	@Override
	public String toString() {
		return "{ \"idaudit\": \"" + Format.formatString(IDAUDIT) + "\", \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versaorva\": \"" + Format.formatString(VERSAORVA) + "\", \"versaodf\": \"" + Format.formatString(VERSAODF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"dthora\": \"" + Format.formatString(DTHORA) + "\", \"dthora_rd\": \"" + Format.formatString(DTHORA_RD) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"accao\": \"" + Format.formatString(ACCAO) + "\", \"chaveelect\": \"" + Format.formatString(CHAVEELECT) + "\"" + "}";
	}

}
