package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA819RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String VERSAO = "";
        String ATRIBUTOS = "";
        String DTULTALT = "";
        String NCAMPO_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getVERSAO() {
        return VERSAO;
    }
    public void setVERSAO(String VERSAO) {
        this.VERSAO = VERSAO;
    }
    public String getATRIBUTOS() {
        return ATRIBUTOS;
    }
    public void setATRIBUTOS(String ATRIBUTOS) {
        this.ATRIBUTOS = ATRIBUTOS;
    }
    public String getDTULTALT() {
        return DTULTALT;
    }
    public void setDTULTALT(String DTULTALT) {
        this.DTULTALT = DTULTALT;
    }
    public String getNCAMPO_PAG() {
        return NCAMPO_PAG;
    }
    public void setNCAMPO_PAG(String NCAMPO_PAG) {
        this.NCAMPO_PAG = NCAMPO_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"atributos\": \"" + Format.formatString(ATRIBUTOS) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\", "+ super.toString() + "}";
	}

}
