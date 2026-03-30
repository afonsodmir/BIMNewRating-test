package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA139Output  {

    //Output fields or both
        String CIF = "";
        String IDGR = "";
        String IDOPERACOES_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getIDOPERACOES_PAG() {
        return IDOPERACOES_PAG;
    }
    public void setIDOPERACOES_PAG(String IDOPERACOES_PAG) {
        this.IDOPERACOES_PAG = IDOPERACOES_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idoperacoes_pag\": \"" + Format.formatString(IDOPERACOES_PAG) + "\"" + "}";
	}
}
