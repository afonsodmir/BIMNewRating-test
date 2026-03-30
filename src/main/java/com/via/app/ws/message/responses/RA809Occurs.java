package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA809Occurs  {

    //Occurs fields or both
        String VERSAO = "";
        String GRUPOECON = "";
        String NUIT = "";
        String CAE = "";
        String SECTOR = "";
        String SEGMICBS = "";
        String SEGMRAT = "";
        String BALCAO = "";
        String DTULTALT = "";
        String DTULTALT_RD = "";
        String INDAMBALT = "";
        String INDALTDEST = "";
        String INDALTDEST_RD = "";
        String INDALTMOD = "";
        String INDCALCGR = "";
        String MODANT = "";
        String MODACT = "";
        String IDGR = "";
        String IDGR_RD = "";
        String IDDEST = "";						   

    public String getVERSAO() {
        return VERSAO;
    }
    public void setVERSAO(String VERSAO) {
        this.VERSAO = VERSAO;
    }
    public String getGRUPOECON() {
        return GRUPOECON;
    }
    public void setGRUPOECON(String GRUPOECON) {
        this.GRUPOECON = GRUPOECON;
    }
    public String getNUIT() {
        return NUIT;
    }
    public void setNUIT(String NUIT) {
        this.NUIT = NUIT;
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
    public String getSEGMICBS() {
        return SEGMICBS;
    }
    public void setSEGMICBS(String SEGMICBS) {
        this.SEGMICBS = SEGMICBS;
    }
    public String getSEGMRAT() {
        return SEGMRAT;
    }
    public void setSEGMRAT(String SEGMRAT) {
        this.SEGMRAT = SEGMRAT;
    }
    public String getBALCAO() {
        return BALCAO;
    }
    public void setBALCAO(String BALCAO) {
        this.BALCAO = BALCAO;
    }
    public String getDTULTALT() {
        return DTULTALT;
    }
    public void setDTULTALT(String DTULTALT) {
        this.DTULTALT = DTULTALT;
    }
    public String getDTULTALT_RD() {
        return DTULTALT_RD;
    }
    public void setDTULTALT_RD(String DTULTALT_RD) {
        this.DTULTALT_RD = DTULTALT_RD;
    }
    public String getINDAMBALT() {
        return INDAMBALT;
    }
    public void setINDAMBALT(String INDAMBALT) {
        this.INDAMBALT = INDAMBALT;
    }
    public String getINDALTDEST() {
        return INDALTDEST;
    }
    public void setINDALTDEST(String INDALTDEST) {
        this.INDALTDEST = INDALTDEST;
    }
    public String getINDALTDEST_RD() {
        return INDALTDEST_RD;
    }
    public void setINDALTDEST_RD(String INDALTDEST_RD) {
        this.INDALTDEST_RD = INDALTDEST_RD;
    }
    public String getINDALTMOD() {
        return INDALTMOD;
    }
    public void setINDALTMOD(String INDALTMOD) {
        this.INDALTMOD = INDALTMOD;
    }
    public String getINDCALCGR() {
        return INDCALCGR;
    }
    public void setINDCALCGR(String INDCALCGR) {
        this.INDCALCGR = INDCALCGR;
    }
    public String getMODANT() {
        return MODANT;
    }
    public void setMODANT(String MODANT) {
        this.MODANT = MODANT;
    }
    public String getMODACT() {
        return MODACT;
    }
    public void setMODACT(String MODACT) {
        this.MODACT = MODACT;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getIDGR_RD() {
        return IDGR_RD;
    }
    public void setIDGR_RD(String IDGR_RD) {
        this.IDGR_RD = IDGR_RD;
    }
    public String getIDDEST() {
        return IDDEST;
    }
    public void setIDDEST(String IDDEST) {
        this.IDDEST = IDDEST;
    }
	
	@Override
	public String toString() {
		return "{ \"versao\": \"" + Format.formatString(VERSAO) + "\", \"grupoecon\": \"" + Format.formatString(GRUPOECON) + "\", \"nuit\": \"" + Format.formatString(NUIT) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"sector\": \"" + Format.formatString(SECTOR) + "\", \"segmicbs\": \"" + Format.formatString(SEGMICBS) + "\", \"segmrat\": \"" + Format.formatString(SEGMRAT) + "\", \"balcao\": \"" + Format.formatString(BALCAO) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"dtultalt_rd\": \"" + Format.formatString(DTULTALT_RD) + "\", \"indambalt\": \"" + Format.formatString(INDAMBALT) + "\", \"indaltdest\": \"" + Format.formatString(INDALTDEST) + "\", \"indaltdest_rd\": \"" + Format.formatString(INDALTDEST_RD) + "\", \"indaltmod\": \"" + Format.formatString(INDALTMOD) + "\", \"indcalcgr\": \"" + Format.formatString(INDCALCGR) + "\", \"modant\": \"" + Format.formatString(MODANT) + "\", \"modact\": \"" + Format.formatString(MODACT) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idgr_rd\": \"" + Format.formatString(IDGR_RD) + "\", \"iddest\": \"" + Format.formatString(IDDEST) + "\"" + "}";
	}

}
