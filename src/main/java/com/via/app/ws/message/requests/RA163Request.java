package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA163Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String IDGR = "";
        String IDCOMENT = "";
        String XNUC = "";
        String ORIGCOMENT = "";
        String DATAHORA = "";
        String COMENTARIO = "";
        String NPRODIGITA = "";
        String NOMEDIGITA = "";
        String NOME = "";
        String INDANEXO = "";
        String NOMESERVIDOR = "";								 

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getIDGR() {
        return IDGR;
    }
    public void setIDGR(String IDGR) {
        this.IDGR = IDGR;
    }
    public String getIDCOMENT() {
        return IDCOMENT;
    }
    public void setIDCOMENT(String IDCOMENT) {
        this.IDCOMENT = IDCOMENT;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getORIGCOMENT() {
        return ORIGCOMENT;
    }
    public void setORIGCOMENT(String ORIGCOMENT) {
        this.ORIGCOMENT = ORIGCOMENT;
    }
    public String getDATAHORA() {
        return DATAHORA;
    }
    public void setDATAHORA(String DATAHORA) {
        this.DATAHORA = DATAHORA;
    }
    public String getCOMENTARIO() {
        return COMENTARIO;
    }
    public void setCOMENTARIO(String COMENTARIO) {
        this.COMENTARIO = COMENTARIO;
    }
    public String getNPRODIGITA() {
        return NPRODIGITA;
    }
    public void setNPRODIGITA(String NPRODIGITA) {
        this.NPRODIGITA = NPRODIGITA;
    }
    public String getNOMEDIGITA() {
        return NOMEDIGITA;
    }
    public void setNOMEDIGITA(String NOMEDIGITA) {
        this.NOMEDIGITA = NOMEDIGITA;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getINDANEXO() {
        return INDANEXO;
    }
    public void setINDANEXO(String INDANEXO) {
        this.INDANEXO = INDANEXO;
    }
    public String getNOMESERVIDOR() {
        return NOMESERVIDOR;
    }
    public void setNOMESERVIDOR(String NOMESERVIDOR) {
        this.NOMESERVIDOR = NOMESERVIDOR;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"origcoment\": \"" + Format.formatString(ORIGCOMENT) + "\", \"datahora\": \"" + Format.formatString(DATAHORA) + "\", \"comentario\": \"" + Format.formatString(COMENTARIO) + "\", \"nprodigita\": \"" + Format.formatString(NPRODIGITA) + "\", \"nomedigita\": \"" + Format.formatString(NOMEDIGITA) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"indanexo\": \"" + Format.formatString(INDANEXO) + "\", \"nomeservidor\": \"" + Format.formatString(NOMESERVIDOR) + "\", "+ super.toString() + "}";
	}


}
