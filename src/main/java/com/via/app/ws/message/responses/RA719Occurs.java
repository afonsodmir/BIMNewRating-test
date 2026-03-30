package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA719Occurs  {

    //Occurs fields or both
        String VERSAO = "";
        String VERSAO_RD = "";
        String CAE = "";
        String TEMPLATE = "";
        String ESTADO = "";
        String XNUCCRI = "";
        String DTULTALT = "";
        String XNUCFECHO = "";

    public String getVERSAO() {
        return VERSAO;
    }
    public void setVERSAO(String VERSAO) {
        this.VERSAO = VERSAO;
    }
    public String getVERSAO_RD() {
        return VERSAO_RD;
    }
    public void setVERSAO_RD(String VERSAO_RD) {
        this.VERSAO_RD = VERSAO_RD;
    }
    public String getCAE() {
        return CAE;
    }
    public void setCAE(String CAE) {
        this.CAE = CAE;
    }
    public String getTEMPLATE() {
        return TEMPLATE;
    }
    public void setTEMPLATE(String TEMPLATE) {
        this.TEMPLATE = TEMPLATE;
    }
    public String getESTADO() {
        return ESTADO;
    }
    public void setESTADO(String ESTADO) {
        this.ESTADO = ESTADO;
    }
    public String getXNUCCRI() {
        return XNUCCRI;
    }
    public void setXNUCCRI(String XNUCCRI) {
        this.XNUCCRI = XNUCCRI;
    }
    public String getDTULTALT() {
        return DTULTALT;
    }
    public void setDTULTALT(String DTULTALT) {
        this.DTULTALT = DTULTALT;
    }
    public String getXNUCFECHO() {
        return XNUCFECHO;
    }
    public void setXNUCFECHO(String XNUCFECHO) {
        this.XNUCFECHO = XNUCFECHO;
    }
	
	@Override
	public String toString() {
		return "{ \"versao\": \"" + Format.formatString(VERSAO) + "\", \"versao_rd\": \"" + Format.formatString(VERSAO_RD) + "\", \"cae\": \"" + Format.formatString(CAE) + "\", \"template\": \"" + Format.formatString(TEMPLATE) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"xnuccri\": \"" + Format.formatString(XNUCCRI) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"xnucfecho\": \"" + Format.formatString(XNUCFECHO) + "\"" + "}";
	}

}
