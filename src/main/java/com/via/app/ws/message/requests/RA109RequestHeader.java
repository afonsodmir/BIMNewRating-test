package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA109RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CAPLIC = "";
        String COPCAO = "";
        String XNUC = "";
        String CHAVE1 = "";
        String CHAVE2 = "";
        String CHAVE3 = "";
        String CHAVE4 = "";
        String CHAVE5 = "";

    public String getCAPLIC() {
        return CAPLIC;
    }
    public void setCAPLIC(String CAPLIC) {
        this.CAPLIC = CAPLIC;
    }
    public String getCOPCAO() {
        return COPCAO;
    }
    public void setCOPCAO(String COPCAO) {
        this.COPCAO = COPCAO;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getCHAVE1() {
        return CHAVE1;
    }
    public void setCHAVE1(String CHAVE1) {
        this.CHAVE1 = CHAVE1;
    }
    public String getCHAVE2() {
        return CHAVE2;
    }
    public void setCHAVE2(String CHAVE2) {
        this.CHAVE2 = CHAVE2;
    }
    public String getCHAVE3() {
        return CHAVE3;
    }
    public void setCHAVE3(String CHAVE3) {
        this.CHAVE3 = CHAVE3;
    }
    public String getCHAVE4() {
        return CHAVE4;
    }
    public void setCHAVE4(String CHAVE4) {
        this.CHAVE4 = CHAVE4;
    }
    public String getCHAVE5() {
        return CHAVE5;
    }
    public void setCHAVE5(String CHAVE5) {
        this.CHAVE5 = CHAVE5;
    }
	
	@Override
	public String toString() {
		return "{ \"caplic\": \"" + Format.formatString(CAPLIC) + "\", \"copcao\": \"" + Format.formatString(COPCAO) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"chave1\": \"" + Format.formatString(CHAVE1) + "\", \"chave2\": \"" + Format.formatString(CHAVE2) + "\", \"chave3\": \"" + Format.formatString(CHAVE3) + "\", \"chave4\": \"" + Format.formatString(CHAVE4) + "\", \"chave5\": \"" + Format.formatString(CHAVE5) + "\", "+ super.toString() + "}";
	}


}
