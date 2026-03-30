package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA841RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDTEMPLATE = "";
        String INDPOPUP = "";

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
    public String getIDTEMPLATE() {
        return IDTEMPLATE;
    }
    public void setIDTEMPLATE(String IDTEMPLATE) {
        this.IDTEMPLATE = IDTEMPLATE;
    }
    public String getINDPOPUP() {
        return INDPOPUP;
    }
    public void setINDPOPUP(String INDPOPUP) {
        this.INDPOPUP = INDPOPUP;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idtemplate\": \"" + Format.formatString(IDTEMPLATE) + "\", \"indpopup\": \"" + Format.formatString(INDPOPUP) + "\", "+ super.toString() + "}";
	}

}
