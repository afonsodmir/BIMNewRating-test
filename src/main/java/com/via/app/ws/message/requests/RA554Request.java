package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA554Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDTIPODOC = "";
        String IDCOMENT = "";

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
    public String getIDTIPODOC() {
        return IDTIPODOC;
    }
    public void setIDTIPODOC(String IDTIPODOC) {
        this.IDTIPODOC = IDTIPODOC;
    }
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idtipodoc\": \"" + Format.formatString(IDTIPODOC) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", "+ super.toString() + "}";
	}


}
