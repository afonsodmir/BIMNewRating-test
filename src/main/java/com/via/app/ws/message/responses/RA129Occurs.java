package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA129Occurs  {

    //Occurs fields or both
        String IDOPERACOES = "";
        String PRODUTO = "";
        String DESCPROD = "";
        String OPERACAO = "";
        String MOEDA = "";
        String VALORINICIAL = "";
        String DATAINICIO = "";
        String DATAFIM = "";
        String SALDO = "";
        String TAXA = "";

    public String getIDOPERACOES() {
        return IDOPERACOES;
    }
    public void setIDOPERACOES(String IDOPERACOES) {
        this.IDOPERACOES = IDOPERACOES;
    }
    public String getPRODUTO() {
        return PRODUTO;
    }
    public void setPRODUTO(String PRODUTO) {
        this.PRODUTO = PRODUTO;
    }
    public String getDESCPROD() {
        return DESCPROD;
    }
    public void setDESCPROD(String DESCPROD) {
        this.DESCPROD = DESCPROD;
    }
    public String getOPERACAO() {
        return OPERACAO;
    }
    public void setOPERACAO(String OPERACAO) {
        this.OPERACAO = OPERACAO;
    }
    public String getMOEDA() {
        return MOEDA;
    }
    public void setMOEDA(String MOEDA) {
        this.MOEDA = MOEDA;
    }
    public String getVALORINICIAL() {
        return VALORINICIAL;
    }
    public void setVALORINICIAL(String VALORINICIAL) {
        this.VALORINICIAL = VALORINICIAL;
    }
    public String getDATAINICIO() {
        return DATAINICIO;
    }
    public void setDATAINICIO(String DATAINICIO) {
        this.DATAINICIO = DATAINICIO;
    }
    public String getDATAFIM() {
        return DATAFIM;
    }
    public void setDATAFIM(String DATAFIM) {
        this.DATAFIM = DATAFIM;
    }
    public String getSALDO() {
        return SALDO;
    }
    public void setSALDO(String SALDO) {
        this.SALDO = SALDO;
    }
    public String getTAXA() {
        return TAXA;
    }
    public void setTAXA(String TAXA) {
        this.TAXA = TAXA;
    }
	
	@Override
	public String toString() {
		return "{ \"idoperacoes\": \"" + Format.formatString(IDOPERACOES) + "\", \"produto\": \"" + Format.formatString(PRODUTO) + "\", \"descprod\": \"" + Format.formatString(DESCPROD) + "\", \"operacao\": \"" + Format.formatString(OPERACAO) + "\", \"moeda\": \"" + Format.formatString(MOEDA) + "\", \"valorinicial\": \"" + Format.formatString(VALORINICIAL) + "\", \"datainicio\": \"" + Format.formatString(DATAINICIO) + "\", \"datafim\": \"" + Format.formatString(DATAFIM) + "\", \"saldo\": \"" + Format.formatString(SALDO) + "\", \"taxa\": \"" + Format.formatString(TAXA) + "\"" + "}";
	}

}
