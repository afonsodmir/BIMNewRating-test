package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA959RequestHeader extends Request {

	private static final long serialVersionUID = 1L; 
	
        String CIF = "";
        String XNUC = "";
        String GrupoAccoes = "";
        String TipoAccoes = "";
        String DTACCAOMIN = "";
        String DTACCAOMAX = "";
        String IDAUDIT_PAG = "";

    public String getCIF() {
        return CIF;
    }
    public void setCIF(String CIF) {
        this.CIF = CIF;
    }
    public String getXNUC() {
        return XNUC;
    }
    public void setXNUC(String XNUC) {
        this.XNUC = XNUC;
    }
    public String getGrupoAccoes() {
        return GrupoAccoes;
    }
    public void setGrupoAccoes(String GrupoAccoes) {
        this.GrupoAccoes = GrupoAccoes;
    }
    public String getTipoAccoes() {
        return TipoAccoes;
    }
    public void setTipoAccoes(String TipoAccoes) {
        this.TipoAccoes = TipoAccoes;
    }
    public String getDTACCAOMIN() {
        return DTACCAOMIN;
    }
    public void setDTACCAOMIN(String DTACCAOMIN) {
        this.DTACCAOMIN = DTACCAOMIN;
    }
    public String getDTACCAOMAX() {
        return DTACCAOMAX;
    }
    public void setDTACCAOMAX(String DTACCAOMAX) {
        this.DTACCAOMAX = DTACCAOMAX;
    }
    public String getIDAUDIT_PAG() {
        return IDAUDIT_PAG;
    }
    public void setIDAUDIT_PAG(String IDAUDIT_PAG) {
        this.IDAUDIT_PAG = IDAUDIT_PAG;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"xnuc\": \"" + Format.formatString(XNUC) + "\", \"grupoaccoes\": \"" + Format.formatString(GrupoAccoes) + "\", \"tipoaccoes\": \"" + Format.formatString(TipoAccoes) + "\", \"dtaccaomin\": \"" + Format.formatString(DTACCAOMIN) + "\", \"dtaccaomax\": \"" + Format.formatString(DTACCAOMAX) + "\", \"idaudit_pag\": \"" + Format.formatString(IDAUDIT_PAG) + "\", "+ super.toString() + "}";
	}

}
