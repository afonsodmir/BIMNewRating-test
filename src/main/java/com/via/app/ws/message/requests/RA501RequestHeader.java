package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA501RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String ANO = "";
        String MES = "";
        String TIPOEMPRESA = "";
        String PRIORIDADE = "";
        String INDPOPUP = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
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
    public String getINDPOPUP() {
        return INDPOPUP;
    }
    public void setINDPOPUP(String INDPOPUP) {
        this.INDPOPUP = INDPOPUP;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"ano\": \"" + Format.formatString(ANO) + "\", \"mes\": \"" + Format.formatString(MES) + "\", \"tipoempresa\": \"" + Format.formatString(TIPOEMPRESA) + "\", \"prioridade\": \"" + Format.formatString(PRIORIDADE) + "\", \"indpopup\": \"" + Format.formatString(INDPOPUP) + "\", "+ super.toString() + "}";
	}

}
