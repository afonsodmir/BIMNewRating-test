package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA160Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDGR = "";
        String IDCOMENT = "";
        String COMENTARIO = "";
        String TIPOCOMENT = "";
        String NOMEUSER = "";
        String CUSERID = "";
        String NOME = "";
        String NOMESERVIDOR = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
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
    public String getTIPOCOMENT() {
        return TIPOCOMENT;
    }
    public void setTIPOCOMENT(String TIPOCOMENT) {
        this.TIPOCOMENT = TIPOCOMENT;
    }
    public String getNOMEUSER() {
        return NOMEUSER;
    }
    public void setNOMEUSER(String NOMEUSER) {
        this.NOMEUSER = NOMEUSER;
    }
    public String getCUSERID() {
        return CUSERID;
    }
    public void setCUSERID(String CUSERID) {
        this.CUSERID = CUSERID;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getNOMESERVIDOR() {
        return NOMESERVIDOR;
    }
    public void setNOMESERVIDOR(String NOMESERVIDOR) {
        this.NOMESERVIDOR = NOMESERVIDOR;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"idcoment\": \"" + Format.formatString(IDCOMENT) + "\", \"comentario\": \"" + Format.formatString(COMENTARIO) + "\", \"tipocoment\": \"" + Format.formatString(TIPOCOMENT) + "\", \"nomeuser\": \"" + Format.formatString(NOMEUSER) + "\", \"cuserid\": \"" + Format.formatString(CUSERID) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"nomeservidor\": \"" + Format.formatString(NOMESERVIDOR) + "\", "+ super.toString() + "}";
	}


}
