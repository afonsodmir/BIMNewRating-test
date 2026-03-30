package com.via.app.ws.message.responses;

import via.rest.arq.Format;
public class RA649Occurs  {

    //Occurs fields or both
        String ORDEM = "";
        String IDCAMPO = "";
        String ALINEA = "";
        String DESCRICAO = "";
        String TIPO = "";
        String LABELCOL1 = "";
        String COL1VISIVEL = "";
        String VALCOL1 = "";
        String LABELCOL2 = "";
        String COL2VISIVEL = "";
        String VALCOL2 = "";
        String LABELCOL3 = "";
        String COL3VISIVEL = "";
        String VALCOL3 = "";

    public String getORDEM() {
        return ORDEM;
    }
    public void setORDEM(String ORDEM) {
        this.ORDEM = ORDEM;
    }
    public String getIDCAMPO() {
        return IDCAMPO;
    }
    public void setIDCAMPO(String IDCAMPO) {
        this.IDCAMPO = IDCAMPO;
    }
    public String getALINEA() {
        return ALINEA;
    }
    public void setALINEA(String ALINEA) {
        this.ALINEA = ALINEA;
    }
    public String getDESCRICAO() {
        return DESCRICAO;
    }
    public void setDESCRICAO(String DESCRICAO) {
        this.DESCRICAO = DESCRICAO;
    }
    public String getTIPO() {
        return TIPO;
    }
    public void setTIPO(String TIPO) {
        this.TIPO = TIPO;
    }
    public String getLABELCOL1() {
        return LABELCOL1;
    }
    public void setLABELCOL1(String LABELCOL1) {
        this.LABELCOL1 = LABELCOL1;
    }
    public String getCOL1VISIVEL() {
        return COL1VISIVEL;
    }
    public void setCOL1VISIVEL(String COL1VISIVEL) {
        this.COL1VISIVEL = COL1VISIVEL;
    }
    public String getVALCOL1() {
        return VALCOL1;
    }
    public void setVALCOL1(String VALCOL1) {
        this.VALCOL1 = VALCOL1;
    }
    public String getLABELCOL2() {
        return LABELCOL2;
    }
    public void setLABELCOL2(String LABELCOL2) {
        this.LABELCOL2 = LABELCOL2;
    }
    public String getCOL2VISIVEL() {
        return COL2VISIVEL;
    }
    public void setCOL2VISIVEL(String COL2VISIVEL) {
        this.COL2VISIVEL = COL2VISIVEL;
    }
    public String getVALCOL2() {
        return VALCOL2;
    }
    public void setVALCOL2(String VALCOL2) {
        this.VALCOL2 = VALCOL2;
    }
    public String getLABELCOL3() {
        return LABELCOL3;
    }
    public void setLABELCOL3(String LABELCOL3) {
        this.LABELCOL3 = LABELCOL3;
    }
    public String getCOL3VISIVEL() {
        return COL3VISIVEL;
    }
    public void setCOL3VISIVEL(String COL3VISIVEL) {
        this.COL3VISIVEL = COL3VISIVEL;
    }
    public String getVALCOL3() {
        return VALCOL3;
    }
    public void setVALCOL3(String VALCOL3) {
        this.VALCOL3 = VALCOL3;
    }
	
	@Override
	public String toString() {
		return "{ \"ordem\": \"" + Format.formatString(ORDEM) + "\", \"idcampo\": \"" + Format.formatString(IDCAMPO) + "\", \"alinea\": \"" + Format.formatString(ALINEA) + "\", \"descricao\": \"" + Format.formatString(DESCRICAO) + "\", \"tipo\": \"" + Format.formatString(TIPO) + "\", \"labelcol1\": \"" + Format.formatString(LABELCOL1) + "\", \"col1visivel\": \"" + Format.formatString(COL1VISIVEL) + "\", \"valcol1\": \"" + Format.formatString(VALCOL1) + "\", \"labelcol2\": \"" + Format.formatString(LABELCOL2) + "\", \"col2visivel\": \"" + Format.formatString(COL2VISIVEL) + "\", \"valcol2\": \"" + Format.formatString(VALCOL2) + "\", \"labelcol3\": \"" + Format.formatString(LABELCOL3) + "\", \"col3visivel\": \"" + Format.formatString(COL3VISIVEL) + "\", \"valcol3\": \"" + Format.formatString(VALCOL3) + "\"" + "}";
	}

}
