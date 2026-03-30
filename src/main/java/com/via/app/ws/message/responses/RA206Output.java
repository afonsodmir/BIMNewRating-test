package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA206Output  {

    //Output fields or both
        String CIF = "";
        String IDGR = "";
        String DTVALIDADE = "";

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
    public String getDTVALIDADE() {
        return DTVALIDADE;
    }
    public void setDTVALIDADE(String DTVALIDADE) {
        this.DTVALIDADE = DTVALIDADE;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"dtvalidade\": \"" + Format.formatString(DTVALIDADE) + "\"" + "}";
	}
}
