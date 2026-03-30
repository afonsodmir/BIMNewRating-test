package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA259Output  {

    //Output fields or both
        String CIF = "";
        String CPESQUISA = "";
        String IDGR_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getCPESQUISA() {
        return CPESQUISA;
    }
    public void setCPESQUISA(String CPESQUISA) {
        this.CPESQUISA = CPESQUISA;
    }
    public String getIDGR_PAG() {
        return IDGR_PAG;
    }
    public void setIDGR_PAG(String IDGR_PAG) {
        this.IDGR_PAG = IDGR_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"cpesquisa\": \"" + Format.formatString(CPESQUISA) + "\", \"idgr_pag\": \"" + Format.formatString(IDGR_PAG) + "\"" + "}";
	}
}
