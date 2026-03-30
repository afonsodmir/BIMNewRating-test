package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA419Output  {

    //Output fields or both
        String CIF = "";
        String IDGR = "";
        String DTULTALT = "";
        String NCAMPO_PAG = "";
        String APROVTAC = "";
        String XNUCAPROV = "";
        String DTAPROV   = "";
        String NDIASAPROV = "";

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
    public String getAPROVTAC() {
        return APROVTAC;
    }
    public void setAPROVTAC(String APROVTAC) {
        this.APROVTAC = APROVTAC;
    }
    public String getXNUCAPROV() {
        return XNUCAPROV;
    }
    public void setXNUCAPROV(String XNUCAPROV) {
        this.XNUCAPROV = XNUCAPROV;
    }
    public String getDTAPROV  () {
        return DTAPROV  ;
    }
    public void setDTAPROV  (String DTAPROV  ) {
        this.DTAPROV   = DTAPROV  ;
    }
    public String getNDIASAPROV() {
        return NDIASAPROV;
    }
    public void setNDIASAPROV(String NDIASAPROV) {
        this.NDIASAPROV = NDIASAPROV;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\", \"aprovtac\": \"" + Format.formatString(APROVTAC) + "\", \"xnucaprov\": \"" + Format.formatString(XNUCAPROV) + "\", \"dtaprov  \": \"" + Format.formatString(DTAPROV  ) + "\", \"ndiasaprov\": \"" + Format.formatString(NDIASAPROV) + "\"" + "}";
	}
}
