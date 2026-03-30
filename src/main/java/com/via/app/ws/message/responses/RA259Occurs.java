package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA259Occurs  {

    //Occurs fields or both
        String IDGR = "";
        String DTULTCALCULO = "";
        String MODELO = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String PD = "";
        String GR = "";
        String GR_RD = "";
        String INDAPL = "";
        String INDAPL_RD = "";
        String INDREJ = "";
        String INDREJ_RD = "";
        String GRREVISTO = "";
        String GRFINAL = "";
        String RP = "";					   
        String DESTADO = "";
        String NIVELSERV = "";
        String DTLIMITE = "";
        String VALIDADE = "";
        String INDCALCDF = "";
        String INDCALCDEST = "";
        String INDCALCDCLI = "";
        String INDCALCSIMUL = "";
        String INDCALCOB = ""; 

    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getDTULTCALCULO() {
        return DTULTCALCULO;
    }
    public void setDTULTCALCULO(String DTULTCALCULO) {
        this.DTULTCALCULO = DTULTCALCULO;
    }
    public String getMODELO() {
        return MODELO;
    }
    public void setMODELO(String MODELO) {
        this.MODELO = MODELO;
    }
    public String getEXERCICIO() {
        return EXERCICIO;
    }
    public void setEXERCICIO(String EXERCICIO) {
        this.EXERCICIO = EXERCICIO;
    }
    public String getVERSAO() {
        return VERSAO;
    }
    public void setVERSAO(String VERSAO) {
        this.VERSAO = VERSAO;
    }
    public String getPD() {
        return PD;
    }
    public void setPD(String PD) {
        this.PD = PD;
    }
    public String getGR() {
        return GR;
    }
    public void setGR(String GR) {
        this.GR = GR;
    }
    public String getGR_RD() {
        return GR_RD;
    }
    public void setGR_RD(String GR_RD) {
        this.GR_RD = GR_RD;
    }
    public String getINDAPL() {
        return INDAPL;
    }
    public void setINDAPL(String INDAPL) {
        this.INDAPL = INDAPL;
    }
    public String getINDAPL_RD() {
        return INDAPL_RD;
    }
    public void setINDAPL_RD(String INDAPL_RD) {
        this.INDAPL_RD = INDAPL_RD;
    }
    public String getINDREJ() {
        return INDREJ;
    }
    public void setINDREJ(String INDREJ) {
        this.INDREJ = INDREJ;
    }
    public String getINDREJ_RD() {
        return INDREJ_RD;
    }
    public void setINDREJ_RD(String INDREJ_RD) {
        this.INDREJ_RD = INDREJ_RD;
    }
    public String getGRREVISTO() {
        return GRREVISTO;
    }
    public void setGRREVISTO(String GRREVISTO) {
        this.GRREVISTO = GRREVISTO;
    }
    public String getGRFINAL() {
        return GRFINAL;
    }
    public void setGRFINAL(String GRFINAL) {
        this.GRFINAL = GRFINAL;
    }
    public String getRP() {
        return RP;
    }
    public void setRP(String RP) {
        this.RP = RP;
    }
    public String getDESTADO() {
        return DESTADO;
    }
    public void setDESTADO(String DESTADO) {
        this.DESTADO = DESTADO;
    }
    public String getNIVELSERV() {
        return NIVELSERV;
    }
    public void setNIVELSERV(String NIVELSERV) {
        this.NIVELSERV = NIVELSERV;
    }
    public String getDTLIMITE() {
        return DTLIMITE;
    }
    public void setDTLIMITE(String DTLIMITE) {
        this.DTLIMITE = DTLIMITE;
    }
    public String getVALIDADE() {
        return VALIDADE;
    }
    public void setVALIDADE(String VALIDADE) {
        this.VALIDADE = VALIDADE;
    }
    public String getINDCALCDF() {
        return INDCALCDF;
    }
    public void setINDCALCDF(String INDCALCDF) {
        this.INDCALCDF = INDCALCDF;
    }
    public String getINDCALCDEST() {
        return INDCALCDEST;
    }
    public void setINDCALCDEST(String INDCALCDEST) {
        this.INDCALCDEST = INDCALCDEST;
    }
    public String getINDCALCDCLI() {
        return INDCALCDCLI;
    }
    public void setINDCALCDCLI(String INDCALCDCLI) {
        this.INDCALCDCLI = INDCALCDCLI;
    }
    public String getINDCALCSIMUL() {
        return INDCALCSIMUL;
    }
    public void setINDCALCSIMUL(String INDCALCSIMUL) {
        this.INDCALCSIMUL = INDCALCSIMUL;
    }
    public String getINDCALCOB() {
        return INDCALCOB;
    }
    public void setINDCALCOB(String INDCALCOB) {
        this.INDCALCOB = INDCALCOB;
    }
	
	@Override
	public String toString() {
		return "{ \"idgr\": \"" + Format.formatString(IDGR) + "\", \"dtultcalculo\": \"" + Format.formatString(DTULTCALCULO) + "\", \"modelo\": \"" + Format.formatString(MODELO) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"pd\": \"" + Format.formatString(PD) + "\", \"gr\": \"" + Format.formatString(GR) + "\", \"gr_rd\": \"" + Format.formatString(GR_RD) + "\", \"indapl\": \"" + Format.formatString(INDAPL) + "\", \"indapl_rd\": \"" + Format.formatString(INDAPL_RD) + "\", \"indrej\": \"" + Format.formatString(INDREJ) + "\", \"indrej_rd\": \"" + Format.formatString(INDREJ_RD) + "\", \"grrevisto\": \"" + Format.formatString(GRREVISTO) + "\", \"grfinal\": \"" + Format.formatString(GRFINAL) + "\", \"rp\": \"" + Format.formatString(RP) + "\", \"destado\": \"" + Format.formatString(DESTADO) + "\", \"nivelserv\": \"" + Format.formatString(NIVELSERV) + "\", \"dtlimite\": \"" + Format.formatString(DTLIMITE) + "\", \"validade\": \"" + Format.formatString(VALIDADE) + "\", \"indcalcdf\": \"" + Format.formatString(INDCALCDF) + "\", \"indcalcdest\": \"" + Format.formatString(INDCALCDEST) + "\", \"indcalcdcli\": \"" + Format.formatString(INDCALCDCLI) + "\", \"indcalcsimul\": \"" + Format.formatString(INDCALCSIMUL) + "\", \"indcalcob\": \"" + Format.formatString(INDCALCOB) + "\"" + "}";
	}

}
