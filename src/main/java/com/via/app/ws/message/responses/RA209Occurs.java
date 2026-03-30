package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA209Occurs  {

    //Occurs fields or both
        String CIF = "";
        String CIF_RD = "";
        String NOME = "";
        String CLASSIFIC = "";
        String NUIT = "";
        String GRUPOECON = "";
        String SECTOR = "";
        String SEGMICBS = "";
        String SEGMRAT = "";
        String DOCSPV = "";
        String DOCSPV_RD = "";
        String DFPA = "";
        String DFPA_RD = "";
        String GRPA = "";
        String GRPA_RD = "";
        String EXERCFISCAL = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getCIF_RD() {
        return CIF_RD;
    }
    public void setCIF_RD(String CIF_RD) {
        this.CIF_RD = CIF_RD;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getCLASSIFIC() {
        return CLASSIFIC;
    }
    public void setCLASSIFIC(String CLASSIFIC) {
        this.CLASSIFIC = CLASSIFIC;
    }
    public String getNUIT() {
        return NUIT;
    }
    public void setNUIT(String NUIT) {
        this.NUIT = NUIT;
    }
    public String getGRUPOECON() {
        return GRUPOECON;
    }
    public void setGRUPOECON(String GRUPOECON) {
        this.GRUPOECON = GRUPOECON;
    }
    public String getSECTOR() {
        return SECTOR;
    }
    public void setSECTOR(String SECTOR) {
        this.SECTOR = SECTOR;
    }
    public String getSEGMICBS() {
        return SEGMICBS;
    }
    public void setSEGMICBS(String SEGMICBS) {
        this.SEGMICBS = SEGMICBS;
    }
    public String getSEGMRAT() {
        return SEGMRAT;
    }
    public void setSEGMRAT(String SEGMRAT) {
        this.SEGMRAT = SEGMRAT;
    }
    public String getDOCSPV() {
        return DOCSPV;
    }
    public void setDOCSPV(String DOCSPV) {
        this.DOCSPV = DOCSPV;
    }
    public String getDOCSPV_RD() {
        return DOCSPV_RD;
    }
    public void setDOCSPV_RD(String DOCSPV_RD) {
        this.DOCSPV_RD = DOCSPV_RD;
    }
    public String getDFPA() {
        return DFPA;
    }
    public void setDFPA(String DFPA) {
        this.DFPA = DFPA;
    }
    public String getDFPA_RD() {
        return DFPA_RD;
    }
    public void setDFPA_RD(String DFPA_RD) {
        this.DFPA_RD = DFPA_RD;
    }
    public String getGRPA() {
        return GRPA;
    }
    public void setGRPA(String GRPA) {
        this.GRPA = GRPA;
    }
    public String getGRPA_RD() {
        return GRPA_RD;
    }
    public void setGRPA_RD(String GRPA_RD) {
        this.GRPA_RD = GRPA_RD;
    }
    public String getEXERCFISCAL() {
        return EXERCFISCAL;
    }
    public void setEXERCFISCAL(String EXERCFISCAL) {
        this.EXERCFISCAL = EXERCFISCAL;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"cif_rd\": \"" + Format.formatString(CIF_RD) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"classific\": \"" + Format.formatString(CLASSIFIC) + "\", \"nuit\": \"" + Format.formatString(NUIT) + "\", \"grupoecon\": \"" + Format.formatString(GRUPOECON) + "\", \"sector\": \"" + Format.formatString(SECTOR) + "\", \"segmicbs\": \"" + Format.formatString(SEGMICBS) + "\", \"segmrat\": \"" + Format.formatString(SEGMRAT) + "\", \"docspv\": \"" + Format.formatString(DOCSPV) + "\", \"docspv_rd\": \"" + Format.formatString(DOCSPV_RD) + "\", \"dfpa\": \"" + Format.formatString(DFPA) + "\", \"dfpa_rd\": \"" + Format.formatString(DFPA_RD) + "\", \"grpa\": \"" + Format.formatString(GRPA) + "\", \"grpa_rd\": \"" + Format.formatString(GRPA_RD) + "\", \"exercfiscal\": \"" + Format.formatString(EXERCFISCAL) + "\"" + "}";
	}

}
