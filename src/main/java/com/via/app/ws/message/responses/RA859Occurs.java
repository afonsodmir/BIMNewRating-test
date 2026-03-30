package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA859Occurs  {

    //Occurs fields or both
        String VERSAO = "";
        String VERSAO_RD = "";
        String TEMPLATE = "";
        String ESTADO = "";
        String XNUCCRI = "";
        String DTULTALT = "";
        String DTAPROV = "";
        String XNUCAPROV = "";
        String DTVALID = "";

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
    public String getDTAPROV() {
        return DTAPROV;
    }
    public void setDTAPROV(String DTAPROV) {
        this.DTAPROV = DTAPROV;
    }
    public String getXNUCAPROV() {
        return XNUCAPROV;
    }
    public void setXNUCAPROV(String XNUCAPROV) {
        this.XNUCAPROV = XNUCAPROV;
    }
    public String getDTVALID() {
        return DTVALID;
    }
    public void setDTVALID(String DTVALID) {
        this.DTVALID = DTVALID;
    }
	
	@Override
	public String toString() {
		return "{ \"versao\": \"" + Format.formatString(VERSAO) + "\", \"versao_rd\": \"" + Format.formatString(VERSAO_RD) + "\", \"template\": \"" + Format.formatString(TEMPLATE) + "\", \"estado\": \"" + Format.formatString(ESTADO) + "\", \"xnuccri\": \"" + Format.formatString(XNUCCRI) + "\", \"dtultalt\": \"" + Format.formatString(DTULTALT) + "\", \"dtaprov\": \"" + Format.formatString(DTAPROV) + "\", \"xnucaprov\": \"" + Format.formatString(XNUCAPROV) + "\", \"dtvalid\": \"" + Format.formatString(DTVALID) + "\"" + "}";
	}

}
