package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA179RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String IDTIPOIND_PAG = "";
        String ORDEM_PAG = "";
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String CTIPO = "";
        String NOME = "";
        String CAE = "";
        String NUIT = "";
        String CURSOR = "";

    public String getIDTIPOIND_PAG() {
        return IDTIPOIND_PAG;
    }
    public void setIDTIPOIND_PAG(String IDTIPOIND_PAG) {
        this.IDTIPOIND_PAG = IDTIPOIND_PAG;
    }
    public String getORDEM_PAG() {
        return ORDEM_PAG;
    }
    public void setORDEM_PAG(String ORDEM_PAG) {
        this.ORDEM_PAG = ORDEM_PAG;
    }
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
    public String getCTIPO() {
        return CTIPO;
    }
    public void setCTIPO(String CTIPO) {
        this.CTIPO = CTIPO;
    }
    public String getNOME() {
        return NOME;
    }
    public void setNOME(String NOME) {
        this.NOME = NOME;
    }
    public String getCAE() {
        return CAE;
    }
    public void setCAE(String CAE) {
        this.CAE = CAE;
    }
    public String getNUIT() {
        return NUIT;
    }
    public void setNUIT(String NUIT) {
        this.NUIT = NUIT;
    }
    public String getCURSOR() {
        return CURSOR;
    }
    public void setCURSOR(String CURSOR) {
        this.CURSOR = CURSOR;
    }
	
	@Override
	public String toString() {
		return "{ \"idtipoind_pag\": \"" + Format.formatString(IDTIPOIND_PAG) + "\", \"ordem_pag\": \"" + Format.formatString(ORDEM_PAG) + "\", \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"ctipo\": \"" + Format.formatString(CTIPO) + "\", \"nome\": \"" + Format.formatString(NOME) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"nuit\": \"" + Format.formatString(NUIT) + "\", \"cursor\": \"" + Format.formatString(CURSOR) + "\", "+ super.toString() + "}";
	}

}
