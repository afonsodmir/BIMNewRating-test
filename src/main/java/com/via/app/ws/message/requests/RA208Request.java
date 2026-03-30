package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA208Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String TIPOEMPRESA = "";
        String PRIORIDADE = "";
        String EXERCICIO = "";							  

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getTIPOEMPRESA() {
        return TIPOEMPRESA;
    }
    public void setTIPOEMPRESA(String TIPOEMPRESA) {
        this.TIPOEMPRESA = TIPOEMPRESA;
    }
    public String getPRIORIDADE() {
        return PRIORIDADE;
    }
    public void setPRIORIDADE(String PRIORIDADE) {
        this.PRIORIDADE = PRIORIDADE;
    }
    public String getEXERCICIO() {
        return EXERCICIO;
    }
    public void setEXERCICIO(String EXERCICIO) {
        this.EXERCICIO = EXERCICIO;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"tipoempresa\": \"" + Format.formatString(TIPOEMPRESA) + "\", \"prioridade\": \"" + Format.formatString(PRIORIDADE) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", "+ super.toString() + "}";
	}


}
