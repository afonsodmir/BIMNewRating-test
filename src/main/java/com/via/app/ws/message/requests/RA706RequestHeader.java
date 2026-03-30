package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA706RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String CAE = "";
        String TEMPLATE = "";
        String ESTADO = "";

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
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"template\": \"" + Format.formatString(TEMPLATE) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", "+ super.toString() + "}";
	}

}
