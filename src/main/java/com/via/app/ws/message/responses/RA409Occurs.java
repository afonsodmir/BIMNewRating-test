package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA409Occurs  {

    //Occurs fields or both
        String IDGR = "";
        String SEQ = "";
        String CIF = "";
        String NOME = "";
        String ACTIVIDADE = "";
        String DTINICIO = "";
        String DTFIM = "";
        String XNUCASSIG = "";
        String ESTADO = "";
        String IDCOMENT = "";
        String SEGMENTO = "";
        String CAE = "";
        String SECTOR = "";
        String GRREVISTO = "";
        String DESCPOPUP = "";
        String DESCBOTAO1 = "";
        String BOTAO1_RD = "";
        String DESCBOTAO2 = "";
        String BOTAO2_RD = "";
        String DESCBOTAO3 = "";
        String BOTAO3_RD = "";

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
    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getACTIVIDADE() {
        return ACTIVIDADE;
    }
    public void setACTIVIDADE(String ACTIVIDADE) {
        this.ACTIVIDADE = ACTIVIDADE;
    }
    public String getDTINICIO() {
        return DTINICIO;
    }
    public void setDTINICIO(String DTINICIO) {
        this.DTINICIO = DTINICIO;
    }
    public String getDTFIM() {
        return DTFIM;
    }
    public void setDTFIM(String DTFIM) {
        this.DTFIM = DTFIM;
    }
    public String getXNUCASSIG() {
        return XNUCASSIG;
    }
    public void setXNUCASSIG(String XNUCASSIG) {
        this.XNUCASSIG = XNUCASSIG;
    }
    public String getESTADO() {
        return ESTADO;
    }
    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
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
    public String getDESCPOPUP() {
        return DESCPOPUP;
    }
    public void setDESCPOPUP(String DESCPOPUP) {
        this.DESCPOPUP = DESCPOPUP;
    }
    public String getDESCBOTAO1() {
        return DESCBOTAO1;
    }
    public void setDESCBOTAO1(String DESCBOTAO1) {
        this.DESCBOTAO1 = DESCBOTAO1;
    }
    public String getBOTAO1_RD() {
        return BOTAO1_RD;
    }
    public void setBOTAO1_RD(String BOTAO1_RD) {
        this.BOTAO1_RD = BOTAO1_RD;
    }
    public String getDESCBOTAO2() {
        return DESCBOTAO2;
    }
    public void setDESCBOTAO2(String DESCBOTAO2) {
        this.DESCBOTAO2 = DESCBOTAO2;
    }
    public String getBOTAO2_RD() {
        return BOTAO2_RD;
    }
    public void setBOTAO2_RD(String BOTAO2_RD) {
        this.BOTAO2_RD = BOTAO2_RD;
    }
    public String getDESCBOTAO3() {
        return DESCBOTAO3;
    }
    public void setDESCBOTAO3(String DESCBOTAO3) {
        this.DESCBOTAO3 = DESCBOTAO3;
    }
    public String getBOTAO3_RD() {
        return BOTAO3_RD;
    }
    public void setBOTAO3_RD(String BOTAO3_RD) {
        this.BOTAO3_RD = BOTAO3_RD;
    }
	
	@Override
	public String toString() {
		return "{ \"idgr\": \"" + Format.formatString(IDGR) + "\", \"seq\": \"" + Format.formatString(SEQ) + "\", \"cif\": \"" + Format.formatString(CIF) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"actividade\": \"" + Format.formatString(ACTIVIDADE) + "\", \"dtinicio\": \"" + Format.formatString(DTINICIO) + "\", \"dtfim\": \"" + Format.formatString(DTFIM) + "\", \"xnucassig\": \"" + Format.formatString(XNUCASSIG) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"segmento\": \"" + Format.formatString(SEGMENTO) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"sector\": \"" + Format.formatString(SECTOR) + "\", \"grrevisto\": \"" + Format.formatString(GRREVISTO) + "\", \"descpopup\": \"" + Format.formatString(DESCPOPUP) + "\", \"descbotao1\": \"" + Format.formatString(DESCBOTAO1) + "\", \"botao1_rd\": \"" + Format.formatString(BOTAO1_RD) + "\", \"descbotao2\": \"" + Format.formatString(DESCBOTAO2) + "\", \"botao2_rd\": \"" + Format.formatString(BOTAO2_RD) + "\", \"descbotao3\": \"" + Format.formatString(DESCBOTAO3) + "\", \"botao3_rd\": \"" + Format.formatString(BOTAO3_RD) + "\"" + "}";
	}

}
