package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA829Output  {

    //Output fields or both
        String CIF = "";
        String IDDEST = "";
        String ATRIBUTOS = "";
        String DTULTALT = "";
        String NCAMPO_PAG = "";
        String DTEXTANT = "";
        String DTEXTACT = "";
        String IREDIRECT = "";
        String CREDIRECT = "";
        String CHVREDIR01 = "";
        String CHVREDIR02 = "";
        String CHVREDIR03 = "";
        String CHVREDIR04 = "";
        String CHVREDIR05 = "";
        String CHVREDIR06 = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getIDDEST() {
        return IDDEST;
    }
    public void setIDDEST(String IDDEST) {
        this.IDDEST = IDDEST;
    }
    public String getATRIBUTOS() {
        return ATRIBUTOS;
    }
    public void setATRIBUTOS(String ATRIBUTOS) {
        this.ATRIBUTOS = ATRIBUTOS;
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
    public String getDTEXTANT() {
        return DTEXTANT;
    }
    public void setDTEXTANT(String DTEXTANT) {
        this.DTEXTANT = DTEXTANT;
    }
    public String getDTEXTACT() {
        return DTEXTACT;
    }
    public void setDTEXTACT(String DTEXTACT) {
        this.DTEXTACT = DTEXTACT;
    }
    public String getIREDIRECT() {
        return IREDIRECT;
    }
    public void setIREDIRECT(String IREDIRECT) {
        this.IREDIRECT = IREDIRECT;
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
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"iddest\": \"" + Format.formatString(IDDEST) + "\", \"atributos\": \"" + Format.formatString(ATRIBUTOS) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\", \"dtextant\": \"" + Format.formatString(DTEXTANT) + "\", \"dtextact\": \"" + Format.formatString(DTEXTACT) + "\", \"iredirect\": \"" + Format.formatString(IREDIRECT) + "\", \"credirect\": \"" + Format.formatString(CREDIRECT) + "\", \"chvredir01\": \"" + Format.formatString(CHVREDIR01) + "\", \"chvredir02\": \"" + Format.formatString(CHVREDIR02) + "\", \"chvredir03\": \"" + Format.formatString(CHVREDIR03) + "\", \"chvredir04\": \"" + Format.formatString(CHVREDIR04) + "\", \"chvredir05\": \"" + Format.formatString(CHVREDIR05) + "\", \"chvredir06\": \"" + Format.formatString(CHVREDIR06) + "\"" + "}";
	}
}
