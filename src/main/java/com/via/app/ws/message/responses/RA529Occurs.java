package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA529Occurs  {

    //Occurs fields or both
        String IDCOMENT = "";
        String NOME_ORIGINAL = "";
        String NOME_SERVIDOR = "";
        String NOME_DIGITA = "";
        String USER_BALCAO = "";
        String CPROCESSO = "";
        String HTIMEST = "";
        String IDTIPODOC = "";
        String GTIPODOC = "";
        String INDOBRIG = "";
        String IBOTUPLOAD = "";
        String IBOTUPLOAD_RD = "";
        String IBOTADICIONAR = "";
        String IBOTADICIONAR_RD = "";
        String IBOTELIMINAR = "";
        String IBOTELIMINAR_RD = "";
        String DESCESTADO = "";

    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getNOME_ORIGINAL() {
        return NOME_ORIGINAL;
    }
    public void setNOME_ORIGINAL(String NOME_ORIGINAL) {
        this.NOME_ORIGINAL = NOME_ORIGINAL;
    }
    public String getNOME_SERVIDOR() {
        return NOME_SERVIDOR;
    }
    public void setNOME_SERVIDOR(String NOME_SERVIDOR) {
        this.NOME_SERVIDOR = NOME_SERVIDOR;
    }
    public String getNOME_DIGITA() {
        return NOME_DIGITA;
    }
    public void setNOME_DIGITA(String NOME_DIGITA) {
        this.NOME_DIGITA = NOME_DIGITA;
    }
    public String getUSER_BALCAO() {
        return USER_BALCAO;
    }
    public void setUSER_BALCAO(String USER_BALCAO) {
        this.USER_BALCAO = USER_BALCAO;
    }
    public String getCPROCESSO() {
        return CPROCESSO;
    }
    public void setCPROCESSO(String CPROCESSO) {
        this.CPROCESSO = CPROCESSO;
    }
    public String getHTIMEST() {
        return HTIMEST;
    }
    public void setHTIMEST(String HTIMEST) {
        this.HTIMEST = HTIMEST;
    }
    public String getIDTIPODOC() {
        return IDTIPODOC;
    }
    public void setIDTIPODOC(String IDTIPODOC) {
        this.IDTIPODOC = IDTIPODOC;
    }
    public String getGTIPODOC() {
        return GTIPODOC;
    }
    public void setGTIPODOC(String GTIPODOC) {
        this.GTIPODOC = GTIPODOC;
    }
    public String getINDOBRIG() {
        return INDOBRIG;
    }
    public void setINDOBRIG(String INDOBRIG) {
        this.INDOBRIG = INDOBRIG;
    }
    public String getIBOTUPLOAD() {
        return IBOTUPLOAD;
    }
    public void setIBOTUPLOAD(String IBOTUPLOAD) {
        this.IBOTUPLOAD = IBOTUPLOAD;
    }
    public String getIBOTUPLOAD_RD() {
        return IBOTUPLOAD_RD;
    }
    public void setIBOTUPLOAD_RD(String IBOTUPLOAD_RD) {
        this.IBOTUPLOAD_RD = IBOTUPLOAD_RD;
    }
    public String getIBOTADICIONAR() {
        return IBOTADICIONAR;
    }
    public void setIBOTADICIONAR(String IBOTADICIONAR) {
        this.IBOTADICIONAR = IBOTADICIONAR;
    }
    public String getIBOTADICIONAR_RD() {
        return IBOTADICIONAR_RD;
    }
    public void setIBOTADICIONAR_RD(String IBOTADICIONAR_RD) {
        this.IBOTADICIONAR_RD = IBOTADICIONAR_RD;
    }
    public String getIBOTELIMINAR() {
        return IBOTELIMINAR;
    }
    public void setIBOTELIMINAR(String IBOTELIMINAR) {
        this.IBOTELIMINAR = IBOTELIMINAR;
    }
    public String getIBOTELIMINAR_RD() {
        return IBOTELIMINAR_RD;
    }
    public void setIBOTELIMINAR_RD(String IBOTELIMINAR_RD) {
        this.IBOTELIMINAR_RD = IBOTELIMINAR_RD;
    }
    public String getDESCESTADO() {
        return DESCESTADO;
    }
    public void setDESCESTADO(String DESCESTADO) {
        this.DESCESTADO = DESCESTADO;
    }
	
	@Override
	public String toString() {
		return "{ \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"nome_original\": \"" + Format.formatString(NOME_ORIGINAL) + "\", \"nome_servidor\": \"" + Format.formatString(NOME_SERVIDOR) + "\", \"nome_digita\": \"" + Format.formatString(NOME_DIGITA) + "\", \"user_balcao\": \"" + Format.formatString(USER_BALCAO) + "\", \"cprocesso\": \"" + Format.formatString(CPROCESSO) + "\", \"htimest\": \"" + Format.formatString(HTIMEST) + "\", \"idtipodoc\": \"" + Format.formatString(IDTIPODOC) + "\", \"gtipodoc\": \"" + Format.formatString(GTIPODOC) + "\", \"indobrig\": \"" + Format.formatString(INDOBRIG) + "\", \"ibotupload\": \"" + Format.formatString(IBOTUPLOAD) + "\", \"ibotupload_rd\": \"" + Format.formatString(IBOTUPLOAD_RD) + "\", \"ibotadicionar\": \"" + Format.formatString(IBOTADICIONAR) + "\", \"ibotadicionar_rd\": \"" + Format.formatString(IBOTADICIONAR_RD) + "\", \"iboteliminar\": \"" + Format.formatString(IBOTELIMINAR) + "\", \"iboteliminar_rd\": \"" + Format.formatString(IBOTELIMINAR_RD) + "\", \"descestado\": \"" + Format.formatString(DESCESTADO) + "\"" + "}";
	}

}
