package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA161Output  {

    //Output fields or both
        String CIF = "";
        String IDGR = "";
        String IDCOMENT = "";
        String COMENTARIO = "";
        String NOME = "";
        String NPRODIGITA = "";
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
    public String getCOMENTARIO() {
        return COMENTARIO;
    }
    public void setCOMENTARIO(String COMENTARIO) {
        this.COMENTARIO = COMENTARIO;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getNPRODIGITA() {
        return NPRODIGITA;
    }
    public void setNPRODIGITA(String NPRODIGITA) {
        this.NPRODIGITA = NPRODIGITA;
    }
    public String getNOMESERVIDOR() {
        return NOMESERVIDOR;
    }
    public void setNOMESERVIDOR(String NOMESERVIDOR) {
        this.NOMESERVIDOR = NOMESERVIDOR;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"comentario\": \"" + Format.formatString(COMENTARIO) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"nprodigita\": \"" + Format.formatString(NPRODIGITA) + "\", \"nomeservidor\": \"" + Format.formatString(NOMESERVIDOR) + "\"" + "}";
	}
}
