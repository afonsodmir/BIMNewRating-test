package com.via.app.ws.message.requests;


import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA101Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String XNUC = "";
        String GPERFILAD1 = "";
        String GPERFILAD2 = "";
        String GPERFILAD3 = "";
        String GPERFILAD4 = "";
        String GPERFILAD5 = "";
        String GPERFILAD6 = "";
        String GPERFILAD7 = "";
        String GPERFILAD8 = "";
        String GPERFILAD9 = "";
        String GPERFILAD10 = "";
        String GPERFILAD11 = "";
        String GPERFILAD12 = "";
        String GPERFILAD13 = "";
        String GPERFILAD14 = "";
        String GPERFILAD15 = "";
        String GPERFILAD16 = "";
        String GPERFILAD17 = "";
        String GPERFILAD18 = "";
        String GPERFILAD19 = "";
        String GPERFILAD20 = "";

    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getGPERFILAD1() {
        return GPERFILAD1;
    }
    public void setGPERFILAD1(String GPERFILAD1) {
        this.GPERFILAD1 = GPERFILAD1;
    }
    public String getGPERFILAD2() {
        return GPERFILAD2;
    }
    public void setGPERFILAD2(String GPERFILAD2) {
        this.GPERFILAD2 = GPERFILAD2;
    }
    public String getGPERFILAD3() {
        return GPERFILAD3;
    }
    public void setGPERFILAD3(String GPERFILAD3) {
        this.GPERFILAD3 = GPERFILAD3;
    }
    public String getGPERFILAD4() {
        return GPERFILAD4;
    }
    public void setGPERFILAD4(String GPERFILAD4) {
        this.GPERFILAD4 = GPERFILAD4;
    }
    public String getGPERFILAD5() {
        return GPERFILAD5;
    }
    public void setGPERFILAD5(String GPERFILAD5) {
        this.GPERFILAD5 = GPERFILAD5;
    }
    public String getGPERFILAD6() {
        return GPERFILAD6;
    }
    public void setGPERFILAD6(String GPERFILAD6) {
        this.GPERFILAD6 = GPERFILAD6;
    }
    public String getGPERFILAD7() {
        return GPERFILAD7;
    }
    public void setGPERFILAD7(String GPERFILAD7) {
        this.GPERFILAD7 = GPERFILAD7;
    }
    public String getGPERFILAD8() {
        return GPERFILAD8;
    }
    public void setGPERFILAD8(String GPERFILAD8) {
        this.GPERFILAD8 = GPERFILAD8;
    }
    public String getGPERFILAD9() {
        return GPERFILAD9;
    }
    public void setGPERFILAD9(String GPERFILAD9) {
        this.GPERFILAD9 = GPERFILAD9;
    }
    public String getGPERFILAD10() {
        return GPERFILAD10;
    }
    public void setGPERFILAD10(String GPERFILAD10) {
        this.GPERFILAD10 = GPERFILAD10;
    }
    public String getGPERFILAD11() {
        return GPERFILAD11;
    }
    public void setGPERFILAD11(String GPERFILAD11) {
        this.GPERFILAD11 = GPERFILAD11;
    }
    public String getGPERFILAD12() {
        return GPERFILAD12;
    }
    public void setGPERFILAD12(String GPERFILAD12) {
        this.GPERFILAD12 = GPERFILAD12;
    }
    public String getGPERFILAD13() {
        return GPERFILAD13;
    }
    public void setGPERFILAD13(String GPERFILAD13) {
        this.GPERFILAD13 = GPERFILAD13;
    }
    public String getGPERFILAD14() {
        return GPERFILAD14;
    }
    public void setGPERFILAD14(String GPERFILAD14) {
        this.GPERFILAD14 = GPERFILAD14;
    }
    public String getGPERFILAD15() {
        return GPERFILAD15;
    }
    public void setGPERFILAD15(String GPERFILAD15) {
        this.GPERFILAD15 = GPERFILAD15;
    }
    public String getGPERFILAD16() {
        return GPERFILAD16;
    }
    public void setGPERFILAD16(String GPERFILAD16) {
        this.GPERFILAD16 = GPERFILAD16;
    }
    public String getGPERFILAD17() {
        return GPERFILAD17;
    }
    public void setGPERFILAD17(String GPERFILAD17) {
        this.GPERFILAD17 = GPERFILAD17;
    }
    public String getGPERFILAD18() {
        return GPERFILAD18;
    }
    public void setGPERFILAD18(String GPERFILAD18) {
        this.GPERFILAD18 = GPERFILAD18;
    }
    public String getGPERFILAD19() {
        return GPERFILAD19;
    }
    public void setGPERFILAD19(String GPERFILAD19) {
        this.GPERFILAD19 = GPERFILAD19;
    }
    public String getGPERFILAD20() {
        return GPERFILAD20;
    }
    public void setGPERFILAD20(String GPERFILAD20) {
        this.GPERFILAD20 = GPERFILAD20;
    }
	
	@Override
	public String toString() {
		return "{ \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"gperfilad1\": \"" + Format.formatString(GPERFILAD1) + "\", \"gperfilad2\": \"" + Format.formatString(GPERFILAD2) + "\", \"gperfilad3\": \"" + Format.formatString(GPERFILAD3) + "\", \"gperfilad4\": \"" + Format.formatString(GPERFILAD4) + "\", \"gperfilad5\": \"" + Format.formatString(GPERFILAD5) + "\", \"gperfilad6\": \"" + Format.formatString(GPERFILAD6) + "\", \"gperfilad7\": \"" + Format.formatString(GPERFILAD7) + "\", \"gperfilad8\": \"" + Format.formatString(GPERFILAD8) + "\", \"gperfilad9\": \"" + Format.formatString(GPERFILAD9) + "\", \"gperfilad10\": \"" + Format.formatString(GPERFILAD10) + "\", \"gperfilad11\": \"" + Format.formatString(GPERFILAD11) + "\", \"gperfilad12\": \"" + Format.formatString(GPERFILAD12) + "\", \"gperfilad13\": \"" + Format.formatString(GPERFILAD13) + "\", \"gperfilad14\": \"" + Format.formatString(GPERFILAD14) + "\", \"gperfilad15\": \"" + Format.formatString(GPERFILAD15) + "\", \"gperfilad16\": \"" + Format.formatString(GPERFILAD16) + "\", \"gperfilad17\": \"" + Format.formatString(GPERFILAD17) + "\", \"gperfilad18\": \"" + Format.formatString(GPERFILAD18) + "\", \"gperfilad19\": \"" + Format.formatString(GPERFILAD19) + "\", \"gperfilad20\": \"" + Format.formatString(GPERFILAD20) + "\", "+ super.toString() + "}";
	}


}
