package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA409RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String CIF_PAG = "";
        String IDGR_PAG = "";
        String SEQ_PAG = "";
        String TIPOACTIVID = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getCIF_PAG() {
        return CIF_PAG;
    }
    public void setCIF_PAG(String CIF_PAG) {
        this.CIF_PAG = CIF_PAG;
    }
    public String getIDGR_PAG() {
        return IDGR_PAG;
    }
    public void setIDGR_PAG(String IDGR_PAG) {
        this.IDGR_PAG = IDGR_PAG;
    }
    public String getSEQ_PAG() {
        return SEQ_PAG;
    }
    public void setSEQ_PAG(String SEQ_PAG) {
        this.SEQ_PAG = SEQ_PAG;
    }
    public String getTIPOACTIVID() {
        return TIPOACTIVID;
    }
    public void setTIPOACTIVID(String TIPOACTIVID) {
        this.TIPOACTIVID = TIPOACTIVID;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"cif_pag\": \"" + Format.formatString(CIF_PAG) + "\", \"idgr_pag\": \"" + Format.formatString(IDGR_PAG) + "\", \"seq_pag\": \"" + Format.formatString(SEQ_PAG) + "\", \"tipoactivid\": \"" + Format.formatString(TIPOACTIVID) + "\", "+ super.toString() + "}";
	}

}
