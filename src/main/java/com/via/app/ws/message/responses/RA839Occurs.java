package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA839Occurs  {

    //Occurs fields or both
        String EXERCICIO = "";
        String VERSAO = "";
        String MODELO = "";
        String IDGR = "";
        String GR = "";
        String GR_RD = "";
        String PD = "";
        String XNUCSIM = "";
        String DTSIMULACAO = "";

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
    public String getMODELO() {
        return MODELO;
    }
    public void setMODELO(String MODELO) {
        this.MODELO = MODELO;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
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
    public String getPD() {
        return PD;
    }
    public void setPD(String PD) {
        this.PD = PD;
    }
    public String getXNUCSIM() {
        return XNUCSIM;
    }
    public void setXNUCSIM(String XNUCSIM) {
        this.XNUCSIM = XNUCSIM;
    }
    public String getDTSIMULACAO() {
        return DTSIMULACAO;
    }
    public void setDTSIMULACAO(String DTSIMULACAO) {
        this.DTSIMULACAO = DTSIMULACAO;
    }
	
	@Override
	public String toString() {
		return "{ \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"modelo\": \"" + Format.formatString(MODELO) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"gr\": \"" + Format.formatString(GR) + "\", \"gr_rd\": \"" + Format.formatString(GR_RD) + "\", \"pd\": \"" + Format.formatString(PD) + "\", \"xnucsim\": \"" + Format.formatString(XNUCSIM) + "\", \"dtsimulacao\": \"" + Format.formatString(DTSIMULACAO) + "\"" + "}";
	}

}
