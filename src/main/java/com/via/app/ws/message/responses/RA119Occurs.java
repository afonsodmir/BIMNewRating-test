package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA119Occurs  {

    //Occurs fields or both
        String IDALERTA = "";
        String DATAOCORRENCIA = "";
        String CODIGO = "";
        String DESCRICAO = "";

    public String getIDALERTA() {
        return IDALERTA;
    }
    public void setIDALERTA(String IDALERTA) {
        this.IDALERTA = IDALERTA;
    }
    public String getDATAOCORRENCIA() {
        return DATAOCORRENCIA;
    }
    public void setDATAOCORRENCIA(String DATAOCORRENCIA) {
        this.DATAOCORRENCIA = DATAOCORRENCIA;
    }
    public String getCODIGO() {
        return CODIGO;
    }
    public void setCODIGO(String CODIGO) {
        this.CODIGO = CODIGO;
    }
    public String getDESCRICAO() {
        return DESCRICAO;
    }
    public void setDESCRICAO(String DESCRICAO) {
        this.DESCRICAO = DESCRICAO;
    }
	
	@Override
	public String toString() {
		return "{ \"idalerta\": \"" + Format.formatString(IDALERTA) + "\", \"dataocorrencia\": \"" + Format.formatString(DATAOCORRENCIA) + "\", \"codigo\": \"" + Format.formatString(CODIGO) + "\", \"descricao\": \"" + Format.formatString(DESCRICAO) + "\"" + "}";
	}

}
