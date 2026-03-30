package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA569Occurs  {

    //Occurs fields or both
        String IDCOMENT = "";
        String INDANEXO = "";
        String ORIGCOMENT = "";
        String COMENTARIO = "";
        String XNUC = "";
        String DATAHORA = "";
        String COMCOMP_RD = "";

    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getINDANEXO() {
        return INDANEXO;
    }
    public void setINDANEXO(String INDANEXO) {
        this.INDANEXO = INDANEXO;
    }
    public String getORIGCOMENT() {
        return ORIGCOMENT;
    }
    public void setORIGCOMENT(String ORIGCOMENT) {
        this.ORIGCOMENT = ORIGCOMENT;
    }
    public String getCOMENTARIO() {
        return COMENTARIO;
    }
    public void setCOMENTARIO(String COMENTARIO) {
        this.COMENTARIO = COMENTARIO;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getDATAHORA() {
        return DATAHORA;
    }
    public void setDATAHORA(String DATAHORA) {
        this.DATAHORA = DATAHORA;
    }
    public String getCOMCOMP_RD() {
        return COMCOMP_RD;
    }
    public void setCOMCOMP_RD(String COMCOMP_RD) {
        this.COMCOMP_RD = COMCOMP_RD;
    }
	
	@Override
	public String toString() {
		return "{ \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"indanexo\": \"" + Format.formatString(INDANEXO) + "\", \"origcoment\": \"" + Format.formatString(ORIGCOMENT) + "\", \"comentario\": \"" + Format.formatString(COMENTARIO) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"datahora\": \"" + Format.formatString(DATAHORA) + "\", \"comcomp_rd\": \"" + Format.formatString(COMCOMP_RD) + "\"" + "}";
	}

}
