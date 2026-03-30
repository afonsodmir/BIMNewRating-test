package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA679RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String DTFECHO = "";
        String DTAPROV = "";
        String NCAMPO_PAG = "";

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
    public String getDTFECHO() {
        return DTFECHO;
    }
    public void setDTFECHO(String DTFECHO) {
        this.DTFECHO = DTFECHO;
    }
    public String getDTAPROV() {
        return DTAPROV;
    }
    public void setDTAPROV(String DTAPROV) {
        this.DTAPROV = DTAPROV;
    }
    public String getNCAMPO_PAG() {
        return NCAMPO_PAG;
    }
    public void setNCAMPO_PAG(String NCAMPO_PAG) {
        this.NCAMPO_PAG = NCAMPO_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"dtfecho\": \"" + Format.formatString(DTFECHO) + "\", \"dtaprov\": \"" + Format.formatString(DTAPROV) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\", "+ super.toString() + "}";
	}

}
