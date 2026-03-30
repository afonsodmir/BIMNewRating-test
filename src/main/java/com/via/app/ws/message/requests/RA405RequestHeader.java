package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA405RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String IDGR = "";
        String SEQ = "";
        String SEGMENTO = "";
        String CAE = "";
        String SECTOR = "";
        String GRREVISTO = "";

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
    public String getSEQ() {
        return SEQ;
    }
    public void setSEQ(String SEQ) {
        this.SEQ = SEQ;
    }
    public String getSEGMENTO() {
        return SEGMENTO;
    }
    public void setSEGMENTO(String SEGMENTO) {
        this.SEGMENTO = SEGMENTO;
    }
    public String getCAE() {
        return CAE;
    }
    public void setCAE(String CAE) {
        this.CAE = CAE;
    }
    public String getSECTOR() {
        return SECTOR;
    }
    public void setSECTOR(String SECTOR) {
        this.SECTOR = SECTOR;
    }
    public String getGRREVISTO() {
        return GRREVISTO;
    }
    public void setGRREVISTO(String GRREVISTO) {
        this.GRREVISTO = GRREVISTO;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"seq\": \"" + Format.formatString(SEQ) + "\", \"segmento\": \"" + Format.formatString(SEGMENTO) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"sector\": \"" + Format.formatString(SECTOR) + "\", \"grrevisto\": \"" + Format.formatString(GRREVISTO) + "\", "+ super.toString() + "}";
	}

}
