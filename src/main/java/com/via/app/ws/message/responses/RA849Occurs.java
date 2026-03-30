package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA849Occurs  {

    //Occurs fields or both
        String EXERCICIO = "";
        String EXERCICIO_RD = "";
        String DOCUMEXERC = "";
        String DOCUMVERSAO = "";
        String DOCUM_RD = "";
        String VERSAOVIG = "";
        String VERSAOVIG_RD = "";
        String VERSAOCUR = "";
        String VERSAOCUR_RD = "";
        String TEMPLATE = "";
        String ESTADO = "";
        String XNUC = "";
        String DTULTALT = "";
        String DTAPROV = "";
        String DTVALID = "";
        String XNUCAPROV = "";
        String CRIACAODF = "";
        String CRIACAODF_RD = "";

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
    public String getDOCUMEXERC() {
        return DOCUMEXERC;
    }
    public void setDOCUMEXERC(String DOCUMEXERC) {
        this.DOCUMEXERC = DOCUMEXERC;
    }
    public String getDOCUMVERSAO() {
        return DOCUMVERSAO;
    }
    public void setDOCUMVERSAO(String DOCUMVERSAO) {
        this.DOCUMVERSAO = DOCUMVERSAO;
    }
    public String getDOCUM_RD() {
        return DOCUM_RD;
    }
    public void setDOCUM_RD(String DOCUM_RD) {
        this.DOCUM_RD = DOCUM_RD;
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
    public String getDTAPROV() {
        return DTAPROV;
    }
    public void setDTAPROV(String DTAPROV) {
        this.DTAPROV = DTAPROV;
    }
    public String getDTVALID() {
        return DTVALID;
    }
    public void setDTVALID(String DTVALID) {
        this.DTVALID = DTVALID;
    }
    public String getXNUCAPROV() {
        return XNUCAPROV;
    }
    public void setXNUCAPROV(String XNUCAPROV) {
        this.XNUCAPROV = XNUCAPROV;
    }
    public String getCRIACAODF() {
        return CRIACAODF;
    }
    public void setCRIACAODF(String CRIACAODF) {
        this.CRIACAODF = CRIACAODF;
    }
    public String getCRIACAODF_RD() {
        return CRIACAODF_RD;
    }
    public void setCRIACAODF_RD(String CRIACAODF_RD) {
        this.CRIACAODF_RD = CRIACAODF_RD;
    }
	
	@Override
	public String toString() {
		return "{ \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"exercicio_rd\": \"" + Format.formatString(EXERCICIO_RD) + "\", \"documexerc\": \"" + Format.formatString(DOCUMEXERC) + "\", \"documversao\": \"" + Format.formatString(DOCUMVERSAO) + "\", \"docum_rd\": \"" + Format.formatString(DOCUM_RD) + "\", \"versaovig\": \"" + Format.formatString(VERSAOVIG) + "\", \"versaovig_rd\": \"" + Format.formatString(VERSAOVIG_RD) + "\", \"versaocur\": \"" + Format.formatString(VERSAOCUR) + "\", \"versaocur_rd\": \"" + Format.formatString(VERSAOCUR_RD) + "\", \"template\": \"" + Format.formatString(TEMPLATE) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"dtaprov\": \"" + Format.formatString(DTAPROV) + "\", \"dtvalid\": \"" + Format.formatString(DTVALID) + "\", \"xnucaprov\": \"" + Format.formatString(XNUCAPROV) + "\", \"criacaodf\": \"" + Format.formatString(CRIACAODF) + "\", \"criacaodf_rd\": \"" + Format.formatString(CRIACAODF_RD) + "\"" + "}";
	}

}
