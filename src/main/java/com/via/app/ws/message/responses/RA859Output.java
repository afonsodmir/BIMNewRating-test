package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA859Output  {

    //Output fields or both
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO_PAG = "";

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
    public String getVERSAO_PAG() {
        return VERSAO_PAG;
    }
    public void setVERSAO_PAG(String VERSAO_PAG) {
        this.VERSAO_PAG = VERSAO_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao_pag\": \"" + Format.formatString(VERSAO_PAG) + "\"" + "}";
	}
}
