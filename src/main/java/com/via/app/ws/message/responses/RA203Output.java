package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA203Output  {

    //Output fields or both
        String CIF = "";
        String IDGR = "";
        String VOLUMEDEP = "";
        String VALORTOTDP = "";
        String SALDOMEDM = "";
        String SALDOMEDT = "";
        String SALDOMEDS = "";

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
    public String getVOLUMEDEP() {
        return VOLUMEDEP;
    }
    public void setVOLUMEDEP(String VOLUMEDEP) {
        this.VOLUMEDEP = VOLUMEDEP;
    }
    public String getVALORTOTDP() {
        return VALORTOTDP;
    }
    public void setVALORTOTDP(String VALORTOTDP) {
        this.VALORTOTDP = VALORTOTDP;
    }
    public String getSALDOMEDM() {
        return SALDOMEDM;
    }
    public void setSALDOMEDM(String SALDOMEDM) {
        this.SALDOMEDM = SALDOMEDM;
    }
    public String getSALDOMEDT() {
        return SALDOMEDT;
    }
    public void setSALDOMEDT(String SALDOMEDT) {
        this.SALDOMEDT = SALDOMEDT;
    }
    public String getSALDOMEDS() {
        return SALDOMEDS;
    }
    public void setSALDOMEDS(String SALDOMEDS) {
        this.SALDOMEDS = SALDOMEDS;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"volumedep\": \"" + Format.formatString(VOLUMEDEP) + "\", \"valortotdp\": \"" + Format.formatString(VALORTOTDP) + "\", \"saldomedm\": \"" + Format.formatString(SALDOMEDM) + "\", \"saldomedt\": \"" + Format.formatString(SALDOMEDT) + "\", \"saldomeds\": \"" + Format.formatString(SALDOMEDS) + "\"" + "}";
	}
}
