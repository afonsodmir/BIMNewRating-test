package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA111Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String IDGR = "";
        String ANO = "";
        String MES = "";
        String VERSAO = "";
        String IDCOMENT = "";
        String CPROCESSO = "";
        String GFICHEIRO = "";
        String TIPOCOMENT = "";							   

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getANO() {
        return ANO;
    }
    public void setANO(String ANO) {
        this.ANO = ANO;
    }
    public String getMES() {
        return MES;
    }
    public void setMES(String MES) {
        this.MES = MES;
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
    public String getCPROCESSO() {
        return CPROCESSO;
    }
    public void setCPROCESSO(String CPROCESSO) {
        this.CPROCESSO = CPROCESSO;
    }
    public String getGFICHEIRO() {
        return GFICHEIRO;
    }
    public void setGFICHEIRO(String GFICHEIRO) {
        this.GFICHEIRO = GFICHEIRO;
    }
    public String getTIPOCOMENT() {
        return TIPOCOMENT;
    }
    public void setTIPOCOMENT(String TIPOCOMENT) {
        this.TIPOCOMENT = TIPOCOMENT;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"ano\": \"" + Format.formatString(ANO) + "\", \"mes\": \"" + Format.formatString(MES) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"cprocesso\": \"" + Format.formatString(CPROCESSO) + "\", \"gficheiro\": \"" + Format.formatString(GFICHEIRO) + "\", \"tipocoment\": \"" + Format.formatString(TIPOCOMENT) + "\", "+ super.toString() + "}";
	}


}
