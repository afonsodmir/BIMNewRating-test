package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA209RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String NOME = "";
        String NUIT = "";
        String ACTIVIDADES = "";
        String CIF_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getNUIT() {
        return NUIT;
    }
    public void setNUIT(String NUIT) {
        this.NUIT = NUIT;
    }
    public String getACTIVIDADES() {
        return ACTIVIDADES;
    }
    public void setACTIVIDADES(String ACTIVIDADES) {
        this.ACTIVIDADES = ACTIVIDADES;
    }
    public String getCIF_PAG() {
        return CIF_PAG;
    }
    public void setCIF_PAG(String CIF_PAG) {
        this.CIF_PAG = CIF_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"nuit\": \"" + Format.formatString(NUIT) + "\", \"actividades\": \"" + Format.formatString(ACTIVIDADES) + "\", \"cif_pag\": \"" + Format.formatString(CIF_PAG) + "\", "+ super.toString() + "}";
	}

}
