package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA899Output  {

    //Output fields or both
        String CIF = "";
        String IDGR = "";
        String DTALTER = "";
        String NCAMPO_PAG = "";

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
    public String getDTALTER() {
        return DTALTER;
    }
    public void setDTALTER(String DTALTER) {
        this.DTALTER = DTALTER;
    }
    public String getNCAMPO_PAG() {
        return NCAMPO_PAG;
    }
    public void setNCAMPO_PAG(String NCAMPO_PAG) {
        this.NCAMPO_PAG = NCAMPO_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"dtalter\": \"" + Format.formatString(DTALTER) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\"" + "}";
	}
}
