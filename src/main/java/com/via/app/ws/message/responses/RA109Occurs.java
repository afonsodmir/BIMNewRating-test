package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA109Occurs  {

    //Occurs fields or both
        String CBOTAO = "";
        String ESTADO = "";
        String CREDIRECT = "";

    public String getCBOTAO() {
        return CBOTAO;
    }
    public void setCBOTAO(String CBOTAO) {
        this.CBOTAO = CBOTAO;
    }
    public String getESTADO() {
        return ESTADO;
    }
    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }
    public String getCREDIRECT() {
        return CREDIRECT;
    }
    public void setCREDIRECT(String CREDIRECT) {
        this.CREDIRECT = CREDIRECT;
    }
	
	@Override
	public String toString() {
		return "{ \"cbotao\": \"" + Format.formatString(CBOTAO) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"credirect\": \"" + Format.formatString(CREDIRECT) + "\"" + "}";
	}

}
