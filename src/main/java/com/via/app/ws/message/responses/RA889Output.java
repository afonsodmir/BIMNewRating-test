package com.via.app.ws.message.responses;

import via.rest.arq.Format;

public class RA889Output  {

    //Output fields or both
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDCHECKPOINT_PAG = "";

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
    public String getIDCHECKPOINT_PAG() {
        return IDCHECKPOINT_PAG;
    }
    public void setIDCHECKPOINT_PAG(String IDCHECKPOINT_PAG) {
        this.IDCHECKPOINT_PAG = IDCHECKPOINT_PAG;
    }

	@Override
	public String toString() {
		
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idcheckpoint_pag\": \"" + Format.formatString(IDCHECKPOINT_PAG) + "\"" + "}";
	}
}
