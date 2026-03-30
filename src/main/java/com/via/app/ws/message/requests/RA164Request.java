package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA164Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDGR = "";
        String IDCOMENT = "";
        String TIPOCOMENT = "";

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
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getTIPOCOMENT() {
        return TIPOCOMENT;
    }
    public void setTIPOCOMENT(String TIPOCOMENT) {
        this.TIPOCOMENT = TIPOCOMENT;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"tipocoment\": \"" + Format.formatString(TIPOCOMENT) + "\", "+ super.toString() + "}";
	}



}
