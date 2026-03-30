package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA831RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDGR = "";
        String NCAMPO_PAG = "";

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
    public String getNCAMPO_PAG() {
        return NCAMPO_PAG;
    }
    public void setNCAMPO_PAG(String NCAMPO_PAG) {
        this.NCAMPO_PAG = NCAMPO_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idgr\": \"" + Format.formatString(IDGR) + "\", \"ncampo_pag\": \"" + Format.formatString(NCAMPO_PAG) + "\", "+ super.toString() + "}";
	}

}
