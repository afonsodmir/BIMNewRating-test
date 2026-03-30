package com.via.app.ws.message.requests;

import via.rest.arq.Format;
import via.rest.arq.Request;

public class RA621Request extends Request {
	
	private static final long serialVersionUID = 1L;
	
        String CIF = "";
        String EXERCICIO = "";
        String VERSAO = "";
        String IDCAMPO = "";
        String BALCOL1 = "";
        String BALCOL2 = "";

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
    public String getIDCAMPO() {
        return IDCAMPO;
    }
    public void setIDCAMPO(String IDCAMPO) {
        this.IDCAMPO = IDCAMPO;
    }
    public String getBALCOL1() {
        return BALCOL1;
    }
    public void setBALCOL1(String BALCOL1) {
        this.BALCOL1 = BALCOL1;
    }
    public String getBALCOL2() {
        return BALCOL2;
    }
    public void setBALCOL2(String BALCOL2) {
        this.BALCOL2 = BALCOL2;
    }
	
	@Override
	public String toString() {
		return "{ \"cif\": \"" + Format.formatString(CIF) + "\", \"exercicio\": \"" + Format.formatString(EXERCICIO) + "\", \"versao\": \"" + Format.formatString(VERSAO) + "\", \"idcampo\": \"" + Format.formatString(IDCAMPO) + "\", \"balcol1\": \"" + Format.formatString(BALCOL1) + "\", \"balcol2\": \"" + Format.formatString(BALCOL2) + "\", "+ super.toString() + "}";
	}


}
