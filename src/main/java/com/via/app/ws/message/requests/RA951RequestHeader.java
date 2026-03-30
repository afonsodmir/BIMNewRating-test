package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA951RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String IDAUDIT = "";
        String IDGR = "";
        String EXERCICIO = "";
        String VERSAORVA = "";
        String VERSAODF = "";
        String XNUC = "";
        String CHAVEELECT = "";
        String NCAMPO_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getIDAUDIT() {
        return IDAUDIT;
    }
    public void setIDAUDIT(String IDAUDIT) {
        this.IDAUDIT = IDAUDIT;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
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
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getCHAVEELECT() {
        return CHAVEELECT;
    }
    public void setCHAVEELECT(String CHAVEELECT) {
        this.CHAVEELECT = CHAVEELECT;
    }
    public String getNCAMPO_PAG() {
        return NCAMPO_PAG;
    }
    public void setNCAMPO_PAG(String NCAMPO_PAG) {
        this.NCAMPO_PAG = NCAMPO_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idaudit\": \"" + Format.formatString(IDAUDIT) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versaorva\": \"" + Format.formatString(VERSAORVA) + "\", \"versaodf\": \"" + Format.formatString(VERSAODF) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"chaveelect\": \"" + Format.formatString(CHAVEELECT) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\", "+ super.toString() + "}";
	}

}
