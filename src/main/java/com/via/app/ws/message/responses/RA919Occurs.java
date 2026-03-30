package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA919Occurs  {

    //Occurs fields or both
        String IDPEDIDO = "";
        String CUSERID = "";
        String DPEDIDO = "";
        String ESTADO = "";
        String DFICHEIRO = "";
        String NFICHEIRO = "";
        String GLINK = "";
        String CIFNOME = "";
        String MODELO = "";
        String DTINIPESQ = "";
        String XNUC = "";
        String GRPACCOES = "";

    public String getIDPEDIDO() {
        return IDPEDIDO;
    }
    public void setIDPEDIDO(String IDPEDIDO) {
        this.IDPEDIDO = IDPEDIDO;
    }
    public String getCUSERID() {
        return CUSERID;
    }
    public void setCUSERID(String CUSERID) {
        this.CUSERID = CUSERID;
    }
    public String getDPEDIDO() {
        return DPEDIDO;
    }
    public void setDPEDIDO(String DPEDIDO) {
        this.DPEDIDO = DPEDIDO;
    }
    public String getESTADO() {
        return ESTADO;
    }
    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }
    public String getDFICHEIRO() {
        return DFICHEIRO;
    }
    public void setDFICHEIRO(String DFICHEIRO) {
        this.DFICHEIRO = DFICHEIRO;
    }
    public String getNFICHEIRO() {
        return NFICHEIRO;
    }
    public void setNFICHEIRO(String NFICHEIRO) {
        this.NFICHEIRO = NFICHEIRO;
    }
    public String getGLINK() {
        return GLINK;
    }
    public void setGLINK(String GLINK) {
        this.GLINK = GLINK;
    }
    public String getCIFNOME() {
        return CIFNOME;
    }
    public void setCIFNOME(String CIFNOME) {
        this.CIFNOME = CIFNOME;
    }
    public String getMODELO() {
        return MODELO;
    }
    public void setMODELO(String MODELO) {
        this.MODELO = MODELO;
    }
    public String getDTINIPESQ() {
        return DTINIPESQ;
    }
    public void setDTINIPESQ(String DTINIPESQ) {
        this.DTINIPESQ = DTINIPESQ;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getGRPACCOES() {
        return GRPACCOES;
    }
    public void setGRPACCOES(String GRPACCOES) {
        this.GRPACCOES = GRPACCOES;
    }
	
	@Override
	public String toString() {
		return "{ \"idpedido\": \"" + Format.formatString(IDPEDIDO) + "\", \"cuserid\": \"" + Format.formatString(CUSERID) + "\", \"dpedido\": \"" + Format.formatString(DPEDIDO) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"dficheiro\": \"" + Format.formatString(DFICHEIRO) + "\", \"nficheiro\": \"" + Format.formatString(NFICHEIRO) + "\", \"glink\": \"" + Format.formatString(GLINK) + "\", \"cifnome\": \"" + Format.formatString(CIFNOME) + "\", \"modelo\": \"" + Format.formatString(MODELO) + "\", \"dtinipesq\": \"" + Format.formatString(DTINIPESQ) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"grpaccoes\": \"" + Format.formatString(GRPACCOES) + "\"" + "}";
	}

}
