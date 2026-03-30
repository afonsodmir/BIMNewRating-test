package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA659RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String ORDEM_PAG = "";
        String TEMPLATE = "";
        String ESTADO = "";
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";

    public String getORDEM_PAG() {
        return ORDEM_PAG;
    }
    public void setORDEM_PAG(String ORDEM_PAG) {
        this.ORDEM_PAG = ORDEM_PAG;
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
	
	@Override
	public String toString() {
		return "{ \"ordem_pag\": \"" + Format.formatString(ORDEM_PAG) + "\", \"template\": \"" + Format.formatString(TEMPLATE) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", "+ super.toString() + "}";
	}

}
