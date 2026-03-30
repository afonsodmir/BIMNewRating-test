package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA104Output  {

    //Output fields or both
        String CAPLIC = "";
        String COPCAO = "";
        String ITIPOBOTAO = "";
        String CREDIRECT = "";
        String CHVREDIR01 = "";
        String CHVREDIR02 = "";
        String CHVREDIR03 = "";
        String CHVREDIR04 = "";
        String CHVREDIR05 = "";
        String CHVREDIR06 = "";
        String CHVREDIR07 = "";
        String CHVREDIR08 = "";
        String CHVREDIR09 = "";
        String CHVREDIR10 = "";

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
    public String getCHVREDIR07() {
        return CHVREDIR07;
    }
    public void setCHVREDIR07(String CHVREDIR07) {
        this.CHVREDIR07 = CHVREDIR07;
    }
    public String getCHVREDIR08() {
        return CHVREDIR08;
    }
    public void setCHVREDIR08(String CHVREDIR08) {
        this.CHVREDIR08 = CHVREDIR08;
    }
    public String getCHVREDIR09() {
        return CHVREDIR09;
    }
    public void setCHVREDIR09(String CHVREDIR09) {
        this.CHVREDIR09 = CHVREDIR09;
    }
    public String getCHVREDIR10() {
        return CHVREDIR10;
    }
    public void setCHVREDIR10(String CHVREDIR10) {
        this.CHVREDIR10 = CHVREDIR10;
    }

	@Override
	public String toString() {
		
		return "{ \"caplic\": \"" + Format.formatString(CAPLIC) + "\", \"copcao\": \"" + Format.formatString(COPCAO) + "\", \"itipobotao\": \"" + Format.formatString(ITIPOBOTAO) + "\", \"credirect\": \"" + Format.formatString(CREDIRECT) + "\", \"chvredir01\": \"" + Format.formatString(CHVREDIR01) + "\", \"chvredir02\": \"" + Format.formatString(CHVREDIR02) + "\", \"chvredir03\": \"" + Format.formatString(CHVREDIR03) + "\", \"chvredir04\": \"" + Format.formatString(CHVREDIR04) + "\", \"chvredir05\": \"" + Format.formatString(CHVREDIR05) + "\", \"chvredir06\": \"" + Format.formatString(CHVREDIR06) + "\", \"chvredir07\": \"" + Format.formatString(CHVREDIR07) + "\", \"chvredir08\": \"" + Format.formatString(CHVREDIR08) + "\", \"chvredir09\": \"" + Format.formatString(CHVREDIR09) + "\", \"chvredir10\": \"" + Format.formatString(CHVREDIR10) + "\"" + "}";
	}
}
