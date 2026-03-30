package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA809Output  {

    //Output fields or both
        String CIF = "";
        String DTALTMIN = "";
        String DTALTMAX = "";
        String VERSAO_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getDTALTMIN() {
        return DTALTMIN;
    }
    public void setDTALTMIN(String DTALTMIN) {
        this.DTALTMIN = DTALTMIN;
    }
    public String getDTALTMAX() {
        return DTALTMAX;
    }
    public void setDTALTMAX(String DTALTMAX) {
        this.DTALTMAX = DTALTMAX;
    }
    public String getVERSAO_PAG() {
        return VERSAO_PAG;
    }
    public void setVERSAO_PAG(String VERSAO_PAG) {
        this.VERSAO_PAG = VERSAO_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"dtaltmin\": \"" + Format.formatString(DTALTMIN) + "\", \"dtaltmax\": \"" + Format.formatString(DTALTMAX) + "\", \"versao_pag\": \"" + Format.formatString(VERSAO_PAG) + "\"" + "}";
	}
}
