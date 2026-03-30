package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA102Output  {

    //Output fields or both
        String XNUC = "";
        String CAPLIC = "";
        String COPCAO = "";
        String CSUBOPCAO = "";
        String IACESSO = "";
        String CREDIRECT = "";
        String CHVREDIR01 = "";
        String CHVREDIR02 = "";
        String CHVREDIR03 = "";
        String CHVREDIR04 = "";
        String CHVREDIR05 = "";
        String CHVREDIR06 = "";

    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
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
    public String getCSUBOPCAO() {
        return CSUBOPCAO;
    }
    public void setCSUBOPCAO(String CSUBOPCAO) {
        this.CSUBOPCAO = CSUBOPCAO;
    }
    public String getIACESSO() {
        return IACESSO;
    }
    public void setIACESSO(String IACESSO) {
        this.IACESSO = IACESSO;
    }
    public String getCREDIRECT() {
        return CREDIRECT;
    }
    public void setCREDIRECT(String CREDIRECT) {
        this.CREDIRECT = CREDIRECT;
    }
    public String getCHVREDIR01() {
        return CHVREDIR01;
    }
    public void setCHVREDIR01(String CHVREDIR01) {
        this.CHVREDIR01 = CHVREDIR01;
    }
    public String getCHVREDIR02() {
        return CHVREDIR02;
    }
    public void setCHVREDIR02(String CHVREDIR02) {
        this.CHVREDIR02 = CHVREDIR02;
    }
    public String getCHVREDIR03() {
        return CHVREDIR03;
    }
    public void setCHVREDIR03(String CHVREDIR03) {
        this.CHVREDIR03 = CHVREDIR03;
    }
    public String getCHVREDIR04() {
        return CHVREDIR04;
    }
    public void setCHVREDIR04(String CHVREDIR04) {
        this.CHVREDIR04 = CHVREDIR04;
    }
    public String getCHVREDIR05() {
        return CHVREDIR05;
    }
    public void setCHVREDIR05(String CHVREDIR05) {
        this.CHVREDIR05 = CHVREDIR05;
    }
    public String getCHVREDIR06() {
        return CHVREDIR06;
    }
    public void setCHVREDIR06(String CHVREDIR06) {
        this.CHVREDIR06 = CHVREDIR06;
    }

	@Override
	public String toString() {
		
		return "{ \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"caplic\": \"" + Format.formatString(CAPLIC) + "\", \"copcao\": \"" + Format.formatString(COPCAO) + "\", \"csubopcao\": \"" + Format.formatString(CSUBOPCAO) + "\", \"iacesso\": \"" + Format.formatString(IACESSO) + "\", \"credirect\": \"" + Format.formatString(CREDIRECT) + "\", \"chvredir01\": \"" + Format.formatString(CHVREDIR01) + "\", \"chvredir02\": \"" + Format.formatString(CHVREDIR02) + "\", \"chvredir03\": \"" + Format.formatString(CHVREDIR03) + "\", \"chvredir04\": \"" + Format.formatString(CHVREDIR04) + "\", \"chvredir05\": \"" + Format.formatString(CHVREDIR05) + "\", \"chvredir06\": \"" + Format.formatString(CHVREDIR06) + "\"" + "}";
	}
}
