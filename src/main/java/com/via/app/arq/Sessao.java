package com.via.app.arq;

import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.listners.StartupListner;

import via.rest.arq.viaHeader;

public class Sessao implements Serializable {

	private static final long serialVersionUID = 1L;
	
	private String iDisponivel = "";
	private String uuid = "";
	private String userId = "";
	private viaHeader viaHeader;
	private String msgErro = "";
	private boolean isAuthenticated = false;
	private String erroCode = "";
	private String cobolStatus ="";
	
	
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = Sessao.class.getSimpleName();
	
	public static String decode(String value) {
    	try {
			if(value.contains("%26"))
			return URLDecoder.decode(value, StandardCharsets.UTF_8.toString());
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			return value;
	}

	public static String encodeValue(String value) {
    try {
		return URLEncoder.encode(value, StandardCharsets.UTF_8.toString());
	} catch (UnsupportedEncodingException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
				return value;
}


	public Sessao(){
		fillHeader();
		logger.trace("AuthenticationBean (session bean) created: " + this);
	}
	
	private void fillHeader(){
		viaHeader = new viaHeader();
		viaHeader.setNrCliente("");
		viaHeader.setLogin("");
		viaHeader.setOrigem("RA");
		viaHeader.setCodServico("");
		viaHeader.setSessao("0");
		viaHeader.setCodigoPais("PT-PT");
		viaHeader.setCanal("APP");
		viaHeader.setData("");
		viaHeader.setHora("");
		viaHeader.setNomeCliente("");
		viaHeader.setTipoAplicacao("AG");
		viaHeader.setIndicativo("");
		viaHeader.setToken("0");
		viaHeader.setDevices("Web");
		viaHeader.setForceUpdate("");
		viaHeader.setAppVersion(StartupListner.APP_VERSION);
	}
	public String getiDisponivel() {
		return iDisponivel;
	}
	public void setiDisponivel(String iDisponivel) {
		this.iDisponivel = iDisponivel;
	}
	public String getMsgErro() {
		return msgErro;
	}
	public void setMsgErro(String msgErro) {
		this.msgErro = msgErro;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public boolean isAuthenticated(){
		return isAuthenticated;
	}
	public void setAuthenticated(boolean isAuthenticated) {
		this.isAuthenticated = isAuthenticated;
	}
	public String getUuid() {
		return uuid;
	}
	public void setUuid(String uuid) {
		this.uuid = uuid;
		logger.trace("{}  [{}]Generated uuid: " + uuid);
	}
	public viaHeader getViaHeader() {
		return viaHeader;
	}
	public void setViaHeader(viaHeader viaHeader) {
		this.viaHeader = viaHeader;
	}
	


	
	public String getErroCode() {
		return erroCode;
	}

	public void setErroCode(String erroCode) {
		this.erroCode = erroCode;
	}

	public void clearError() {
		this.msgErro = "";
	}
	
	
	public String getCobolStatus() {
		return cobolStatus;
	}

	public void setCobolStatus(String cobolStatus) {
		this.cobolStatus = cobolStatus;
	}

	@Override
	public String toString(){
		return new StringBuilder("uuid: " + uuid)
				  .append(" isAuthenticated : " + isAuthenticated)
				  .append(" viaHeader: " + viaHeader)
				  .toString();
	}


	
}
