package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA104RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CAPLIC = "";
        String COPCAO = "";
        String ITIPOBOTAO = "";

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
    public String getITIPOBOTAO() {
        return ITIPOBOTAO;
    }
    public void setITIPOBOTAO(String ITIPOBOTAO) {
        this.ITIPOBOTAO = ITIPOBOTAO;
    }
	
	@Override
	public String toString() {
		return "{ \"caplic\": \"" + Format.formatString(CAPLIC) + "\", \"copcao\": \"" + Format.formatString(COPCAO) + "\", \"itipobotao\": \"" + Format.formatString(ITIPOBOTAO) + "\", "+ super.toString() + "}";
	}

}
