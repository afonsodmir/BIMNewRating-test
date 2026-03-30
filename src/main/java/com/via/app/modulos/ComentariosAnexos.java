package com.via.app.modulos;


import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.util.LinkedHashMap;
import java.util.UUID;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import via.rest.arq.viaHeader;
import via.webservice.params.LoadParameters;

import org.apache.commons.fileupload2.core.FileItem;
import org.apache.commons.fileupload2.core.FileUploadException;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.arq.WsFTP;
import com.via.app.ws.RAWebServices_111;
import com.via.app.ws.RAWebServices_112;
import com.via.app.ws.RAWebServices_114;
import com.via.app.ws.RAWebServices_160;
import com.via.app.ws.RAWebServices_161;
import com.via.app.ws.RAWebServices_162;
import com.via.app.ws.RAWebServices_164;
import com.via.app.ws.message.requests.RA111Request;
import com.via.app.ws.message.requests.RA112Request;
import com.via.app.ws.message.requests.RA114Request;
import com.via.app.ws.message.requests.RA160Request;
import com.via.app.ws.message.requests.RA161Request;
import com.via.app.ws.message.requests.RA162Request;
import com.via.app.ws.message.requests.RA164Request;
import com.via.app.ws.message.responses.RA111Response;
import com.via.app.ws.message.responses.RA112Response;
import com.via.app.ws.message.responses.RA114Response;
import com.via.app.ws.message.responses.RA160Response;
import com.via.app.ws.message.responses.RA161Response;
import com.via.app.ws.message.responses.RA162Response;
import com.via.app.ws.message.responses.RA164Response;


public class ComentariosAnexos extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = ComentariosAnexos.class.getSimpleName();
	private static final int MAX_MEMORY_SIZE = 1024 * 1024 * 2;
	private String paramsLocation = "";
	private String coreSys = "";
	private Boolean isOk = false;
	private String uuid = "";
	private String ctipo ="";
	private String saveFile;
	private String numProcesso;
	private String exercicioFiscal;
	private String cif;
	private String localFullName;
	private String nomeOriginal;
	private String localPath;
	private String msgErro;
	private RA160Response wResponseComentario;
	private RA164Response wResponseEliminaComentario;
	private String statusComentario;
	private String statusUpload;
	private LinkedHashMap<String, String> digitaParams;
	private String idComment = "";


	
	

	public Boolean getIsOk() {
		return isOk;
	}
	public String getSaveFile() {
		return saveFile;
	}
	public void setSaveFile(String saveFile) {
		this.saveFile = saveFile;
	}
	public String getMsgErro() {
		return msgErro;
	}
	public void setMsgErro(String msgErro) {
		this.msgErro = msgErro;
	}
	public RA160Response getwResponseComentario() {
		return wResponseComentario;
	}
	public void setwResponseComentario(RA160Response wResponseComentario) {
		this.wResponseComentario = wResponseComentario;
	}
	public ComentariosAnexos() {
		super();
	}	

	

	public RA164Response getwResponseEliminaComentario() {
		return wResponseEliminaComentario;
	}
	public void setwResponseEliminaComentario(RA164Response wResponseEliminaComentario) {
		this.wResponseEliminaComentario = wResponseEliminaComentario;
	}
	private void initVars(HttpServletRequest request) {
				logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
				isOk = true;
				numProcesso = "";
				localFullName = "";
				statusComentario = "";
				statusUpload = "";
				msgErro = "";
				exercicioFiscal = "";
				cif = "";
				ctipo ="";
				paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
				logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
				coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
				logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);
				digitaParams = LoadParameters.loadParams(paramsLocation + File.separator + "digitaParams.xml", uuid);

				localPath = digitaParams.get("localPath");
				if (localPath == null || "".equals(localPath)) {
					localPath = ".." + File.separator + "Configs" + File.separator + "BIMRating" + File.separator + "FICHEIROS"
							+ File.separator + "BIM Rating" + File.separator;
				
					logger.info("{}  [{}] {} Pasta de output  ", uuid, CLASS_NAME,localPath);
				}
				
				logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);
		
	}

	public void initUpload(HttpServletRequest request) {
		logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
		isOk = true;
		numProcesso = "";
		localFullName = "";
		statusComentario = "";
		statusUpload = "";
		msgErro = "";
		exercicioFiscal = "";
		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);
		digitaParams = LoadParameters.loadParams(paramsLocation + File.separator + "digitaParams.xml", uuid);

		localPath = digitaParams.get("localPath");
		if (localPath == null || "".equals(localPath)) {
			localPath = ".." + File.separator + "Configs" + File.separator + "BIMRating" + File.separator + "FICHEIROS"
					+ File.separator + "BIM Rating" + File.separator;
		
			logger.info("{}  [{}] {} Pasta de output  ", uuid, CLASS_NAME,localPath);
		}
		
		logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);

}

	public Boolean aprovaAnexoSemNrProcesso(HttpServletRequest request) {
		initVars(request);
		logger.debug("{}  [{}] aprovaAnexo sem numero de processo start",uuid , CLASS_NAME);
		executaCriaDigita(request);
		if (Boolean.TRUE.equals(isOk))
			enviaDigitaFTP(request);

			if (Boolean.TRUE.equals(isOk))
				executaGuardaDigita(request);
			

			if (Boolean.TRUE.equals(isOk))
				apagaFicheiroLocal();
			
		logger.debug("{}  [{}] aprovaAnexo sem numero de processo end",uuid , CLASS_NAME);
			return isOk;
	}

	public Boolean aprovaAnexo(HttpServletRequest request){
		initVars(request);
		logger.debug("{}  [{}] aprovaAnexo  start",uuid , CLASS_NAME);
		executaCriaDigita(request);

		if (Boolean.TRUE.equals(isOk)){
		localFullName = localPath + File.separator + saveFile;
		enviaDigitaFTP(request);


		if (Boolean.TRUE.equals(isOk))
				executaGuardaDigita(request);

		if (Boolean.TRUE.equals(isOk))		
			apagaFicheiroLocal();
		}

		logger.debug("{}  [{}] aprovaAnexo com numero de processo end",uuid , CLASS_NAME);
		return isOk;
	}	

	public boolean CriarComentario(HttpServletRequest request) {
		initVars(request);
		wResponseComentario = executaCriarComentario(request);
		// Verifica se foi carregado um ficheiro
		if (Boolean.TRUE.equals(isOk) && checkFileUpload(request)) {
			// Chama o central para gerar um numero de processo
			executaCriaDigita(request);

			// Faz FTP do ficheiro para o destino
			if (Boolean.TRUE.equals(isOk))
				enviaDigitaFTP(request);

			// Apaga o ficheiro local
			apagaFicheiroLocal();

			// Chama o central para comunicar o envio de ficheiro
			if (Boolean.TRUE.equals(isOk) ) {
				executaGuardaDigita(request);
			}

			// Se deu erro chama o central para eliminar o comentario
			if (Boolean.FALSE.equals(isOk) ) {
				executaEliminaComentario(request);
			}
		}
		return isOk;
	}

	public boolean ApagaComentario(HttpServletRequest request) {
		wResponseEliminaComentario = null;
		initVars(request);
		wResponseEliminaComentario = executa164EliminaComentario(request);
		return isOk;
	}

	public boolean editarComentario(HttpServletRequest request) {	
		initVars(request);
	statusComentario = "P";
	modificaComentario(request);
	statusComentario = "D";
	if (Boolean.TRUE.equals(isOk)  && checkFileUpload(request)) {
		// Se existe um ficheiro anterior, chama o central para eliminar
		executaEliminaDigita(request);

		// Se nao existir, chama o central para gerar um numero de processo
		if (Boolean.TRUE.equals(isOk)  && numProcesso.isEmpty()) {
			statusComentario = "A";
			executaCriaDigita(request);
		}
		else {
			statusComentario = "D";
		}

		// Faz FTP do ficheiro para o destino
		if (Boolean.TRUE.equals(isOk) ) {
			statusComentario = "A";
			enviaDigitaFTP(request);
		}else {
			statusComentario = "D";
		}
			
		// Apaga o ficheiro local
		apagaFicheiroLocal();

		// Chama o central para comunicar o envio de ficheiro
		if (Boolean.TRUE.equals(isOk) ) {
			statusComentario = "A";
			executaGuardaDigita(request);
		}
		else {
			statusComentario = "D";
		}
	}
 return isOk;
}

	public RA161Response modificaComentario(HttpServletRequest request){
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		authBean.setUuid(UUID.randomUUID().toString());
		uuid = authBean.getUuid();

		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		RA161Request wsRequest = new RA161Request();

		wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
		wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
		wsRequest.setCOMENTARIO(new String(request.getParameter("COMENTARIO").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));
		wsRequest.setIDCOMENT(request.getParameter("IDCOMENT") != null  ? request.getParameter("IDCOMENT") : "" );
		wsRequest.setNOME(request.getParameter("NOME"));
		//wsRequest.setIMODEXEC(statusComentario);
		
		
		
		authBean.getViaHeader().setCodServico("RA161");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_161 ws = new RAWebServices_161();
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);

		logger.debug("{} [{}]  Request : " + wsRequest);
		logger.debug("{} [{}]  HEARDER coreSys   : " + coreSys);
		logger.debug("{} [{}]  HEARDER Params   : " + paramsLocation);
		logger.debug("{} [{}]  HEARDER uuid   : " + uuid);
		logger.debug("{} [{}]  HEARDER Service code    : " + ServiceCodes.WS_VERSION);

		RA161Response wsResponse = ws.RA161_ModificaçãoComentarioGR(coreSys, paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA161Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA161Request().getViaHeader());
		logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {
		
			msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
		}
		else if(errorCode.equalsIgnoreCase("VI9837") ){
			authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
		}
		else {
			//REVER COM  PA 2025-03-02
			//statusUpload =   wsResponse.getRA161Output().getREVISAO().trim();
			saveFile = wsResponse.getRA161Output().getNOMESERVIDOR().trim();
			msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
		}
		
		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);	
				return wsResponse;
	}


	
	public RA160Response executaCriarComentario(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA160Request wsRequest = new RA160Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
				wsRequest.setIDCOMENT(request.getParameter("IDCOMENT") != null  ? request.getParameter("IDCOMENT") : "" );
				wsRequest.setCOMENTARIO(new String(request.getParameter("COMENTARIO").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));
				wsRequest.setTIPOCOMENT(request.getParameter("TIPOCOMENT"));
				wsRequest.setNOMEUSER((String)request.getSession().getAttribute("userName"));
				wsRequest.setCUSERID((String)request.getSession().getAttribute("userXnuc"));
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "000" );
				if(request.getParameter("NOME")!=null)
					wsRequest.setNOME(new String(request.getParameter("NOME").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));

		
				authBean.getViaHeader().setCodServico("RA160");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_160 ws = new RAWebServices_160();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA160Response wsResponse = ws.RA160_InserçãoComentarioGR(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA160Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA160Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				} 
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

					idComment = wsResponse.getRA160Output().getIDCOMENT();
					request.getSession().setAttribute("ResponseHeader160", wsResponse.getRA160Request());
					saveFile = wsResponse.getRA160Output().getNOMESERVIDOR().trim();
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}
	

	
	public RA161Response executaModificaComentario(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA161Request wsRequest = new RA161Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
				wsRequest.setIDCOMENT(request.getParameter("IDCOMENT"));
				wsRequest.setCOMENTARIO(new String(request.getParameter("COMENTARIO").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));
				if(request.getParameter("NOME")!= null)
					wsRequest.setNOME(new String(request.getParameter("NOME").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));

		
				authBean.getViaHeader().setCodServico("RA161");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_161 ws = new RAWebServices_161();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA161Response wsResponse = ws.RA161_ModificaçãoComentarioGR(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA161Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA161Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				} 
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

					idComment = wsResponse.getRA161Output().getIDCOMENT();
					request.getSession().setAttribute("ResponseHeader161", wsResponse.getRA161Request());
					saveFile = wsResponse.getRA161Output().getNOMESERVIDOR().trim();
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}

	public RA164Response executa164EliminaComentario(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
	
		
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA164Request wsRequest = new RA164Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
				wsRequest.setIDCOMENT(idComment != null  ? idComment : "" );
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "000" );
				wsRequest.setTIPOCOMENT(request.getParameter("TIPOCOMENT"));wsRequest.setTIPOCOMENT(request.getParameter("TIPOCOMENT"));														   

				authBean.getViaHeader().setCodServico("RA164");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_164 ws = new RAWebServices_164();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA164Response wsResponse = ws.RA164_ApagarComentarioGR(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA164Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA164Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
	 
				} else {
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
					request.getSession().setAttribute("ResponseHeader164", wsResponse.getRA164Request());

														   
																						  
																	 
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}

	public RA162Response executaEliminaComentario(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
	
		
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA162Request wsRequest = new RA162Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
				wsRequest.setIDCOMENT(request.getParameter("IDCOMENT") != null  ? request.getParameter("IDCOMENT") : "" );
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "000" );
																		   

				authBean.getViaHeader().setCodServico("RA162");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_162 ws = new RAWebServices_162();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA162Response wsResponse = ws.RA162_ApagarComentarioGR(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA162Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA162Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
	 
				} else {
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
					request.getSession().setAttribute("ResponseHeader162", wsResponse.getRA162Request());

														   
																						  
																	 
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}




	public RA111Response executaCriaDigita(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();

				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA111Request wsRequest = new RA111Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
				if(request.getParameter("EXERCICIO") != null) {
					String exercicioFiscal = request.getParameter("EXERCICIO");
					String [] temp = exercicioFiscal.split("\\/");
					wsRequest.setMES(temp[1]);
					wsRequest.setANO(temp[0]);
				}
				
				if(request.getParameter("IDCOMENT") != null){
					wsRequest.setIDCOMENT(request.getParameter("IDCOMENT"));
				}
				else{
					wsRequest.setIDCOMENT(idComment);
				}

				wsRequest.setVERSAO(request.getParameter("VERSAO") != null ? request.getParameter("VERSAO"): "");
				wsRequest.setGFICHEIRO(request.getParameter("sGFICHEIRO") != null  ? request.getParameter("sGFICHEIRO") : "" );
				//wsRequest.set
				authBean.getViaHeader().setCodServico("RA111");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_111 ws = new RAWebServices_111();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA111Response wsResponse = ws.RA111_CriarDIGITA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA111Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA111Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				if(isOk){
					cif = wsResponse.getRA111Output().getCIF();
					exercicioFiscal = wsResponse.getRA111Output().getANO() + wsResponse.getRA111Output().getMES() + wsResponse.getRA111Output().getVERSAO();
					numProcesso = wsResponse.getRA111Output().getCPROCESSO().trim().replaceAll("^0+(?!$)", "");
					ctipo = wsResponse.getRA111Output().getTIPOCOMENT();
					logger.debug("{}  [{}]  numProcesso: " , uuid, CLASS_NAME);
				}
		
				logger.trace("{}  [{}] chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}
		
	public  void enviaDigitaFTP(HttpServletRequest request) {
				logger.trace("{}  [{}] transferenciaFTP start", uuid, CLASS_NAME);
	
			String serverIP = digitaParams.get("remoteHost");
			String username = digitaParams.get("remoteUser");
			String password = digitaParams.get("remotePass");
			int port =  21;
	
			logger.debug("{} [{}]  serverIP: {} ",uuid, CLASS_NAME, serverIP);
			logger.debug("{} [{}]  username: {} ",uuid, CLASS_NAME,username);
			logger.debug("{} [{}]  password: {} " ,uuid, CLASS_NAME, password);
	
			WsFTP wsFTP = new WsFTP();
			if(digitaParams.get("remotePort") != null && !digitaParams.get("remotePort").isEmpty()) {
				port = Integer.valueOf(digitaParams.get("remotePort"));
			}
			
		isOk = wsFTP.connect(username, password, serverIP,port);
		if (Boolean.TRUE.equals(isOk) ) {
			String remoteDest = digitaParams.get("remotePath");

			isOk = wsFTP.changeDirectory(remoteDest, numProcesso, true);

			if (Boolean.TRUE.equals(isOk) ) {
				remoteDest = remoteDest + File.separator + numProcesso  + File.separator + saveFile;

				isOk = wsFTP.upload(localFullName, remoteDest);
				if (Boolean.FALSE.equals(isOk) ) {
					//authBean.setMsgErro("Erro ao carregar o ficheiro");
					msgErro ="Erro ao carregar o ficheiro";
					logger.error("{} [{}] wsFTP.upload(): Erro ao carregar o ficheiro",uuid ,  CLASS_NAME);
				}
			} else {
				//authBean.setMsgErro("Erro no acesso à pasta remota do servidor DIGITA");
				isOk = false;
				msgErro ="Erro no acesso à pasta remota do servidor DIGITA";
				logger.error("{} [{}]  wsFTP.changeDirectory(): Erro no acesso à pasta remota do servidor DIGITA",uuid ,  CLASS_NAME);
			}
			wsFTP.disconnect();
		} else {
			//authBean.setMsgErro("Erro na conexão ao servidor DIGITA");
			msgErro ="Erro na conexão ao servidor DIGITA";
			isOk = false;
			logger.error("{} [{}]  wsFTP.connect(): Erro na conexão ao servidor DIGITA",uuid ,  CLASS_NAME);
		}
	}

	public RA112Response executaGuardaDigita(HttpServletRequest request) {
			// valida sessao java
			var authBean = (Sessao) request.getSession().getAttribute("Login");
			authBean.setUuid(UUID.randomUUID().toString());
			uuid = authBean.getUuid();

			logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
			RA112Request wsRequest = new RA112Request();
			wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
			wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
			if(request.getParameter("EXERCICIO") != null) {
				String exercicioFiscal = request.getParameter("EXERCICIO");
				String [] temp = exercicioFiscal.split("\\/");
				wsRequest.setMES(temp[1]);
				wsRequest.setANO(temp[0]);
			}
			if(request.getParameter("IDCOMENT") != null){
				wsRequest.setIDCOMENT(request.getParameter("IDCOMENT"));
			}
			else{
				wsRequest.setIDCOMENT(idComment);
			}

			wsRequest.setVERSAO(request.getParameter("VERSAO") != null ? request.getParameter("VERSAO"): "");
			wsRequest.setGFICHEIRO(saveFile != null  ? saveFile : "" );
			wsRequest.setCPROCESSO(numProcesso);
			authBean.getViaHeader().setCodServico("RA112");
			wsRequest.setViaHeader(authBean.getViaHeader());
			RAWebServices_112 ws = new RAWebServices_112();
			logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
			RA112Response wsResponse = ws.RA112_GuardarDIGITA(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
	authBean.setViaHeader(wsResponse.getRA112Request().getViaHeader());
			logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA112Request().getViaHeader());
			logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
			isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
					|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
			logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
	
			String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
	
			authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
			authBean.setErroCode(errorCode);
			if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
					|| errorCode.equalsIgnoreCase("VI8011")) {
	
				msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
				logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
			}
			else if(errorCode.equalsIgnoreCase("VI9837") ){
				authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
			}
			 else {
				msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
				logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
			}
	
			logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
			return wsResponse;
		}

public boolean checkFileUpload(HttpServletRequest request) {
	localPath = digitaParams.get("localPath");
if (localPath == null || "".equals(localPath)) {
	localPath = ".." + File.separator + "Configs" + File.separator + "BIMRating" + File.separator + "FICHEIROS"
			+ File.separator + "BIM Rating" + File.separator;

	logger.info("{}  [{}] {} Pasta de output  ", uuid, CLASS_NAME,localPath);
}

Object fileObject = request.getAttribute("fileInput");
logger.info("{}  [{}] {} File upload Object ", uuid, CLASS_NAME,fileObject);
if (fileObject == null) {
	// no file
	logger.info("{}  [{}]  no file  ", uuid, CLASS_NAME);
	return false;
} else if (fileObject instanceof FileUploadException) {
	// File upload is failed
	logger.info("{}  [{}] File upload is failed ", uuid, CLASS_NAME);
	return false;
}

InputStream inputStream = null;

try {
	FileItem item = (FileItem) fileObject;
	nomeOriginal = FilenameUtils.getName(item.getName());
	inputStream = item.getInputStream();
	logger.info("{}  [{}] {}  Save file: ", uuid, CLASS_NAME,saveFile);
	

	ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
	int nRead = 0;
	byte[] data = new byte[4096];
	int length = 0;
	while ((nRead = inputStream.read(data, 0, data.length)) != -1) {
		outputStream.write(data, 0, nRead);
		length += nRead;
	}
	outputStream.flush();
	File file = new File(localPath);
	if (!file.exists()) {
		file.mkdir();
	}

	logger.info("{}  [{}] {} Local: ", uuid, CLASS_NAME,localPath);
	logger.info("{}  [{}] {}  Nome: ", uuid, CLASS_NAME,saveFile);
	logger.info("{}  [{}]  Tamanho: {} bytes ", uuid, CLASS_NAME,length);


	localFullName = localPath + File.separator + saveFile;
	try (FileOutputStream fileOut = new FileOutputStream(new File(localFullName).getAbsoluteFile())) {
		fileOut.write(outputStream.toByteArray(), 0, length);
		fileOut.flush();
	} catch (IOException e) {
		logger.error(e.getMessage());
		throw e;
	}

} catch (Exception e) {
	e.printStackTrace();
	logger.error(e.getMessage());;
	return false;
}

request.getSession().setAttribute("sGFICHEIRO", saveFile);
request.getSession().setAttribute("nomeFicheiroOriginal", nomeOriginal);
return true;
}

	public RA114Response executaEliminaDigita(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				if(msgErro==null)
					msgErro = "";
				logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
				isOk = true;
				String paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
				logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
				String coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid)
						.get("coreSys");
				logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);
		
				logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);
		
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA114Request wsRequest = new RA114Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setIDGR(request.getParameter("IDGR")  != null ? request.getParameter("IDGR") : "00000"  );
				wsRequest.setIDCOMENT(idComment);
				wsRequest.setVERSAO(request.getParameter("VERSAO"));
				authBean.getViaHeader().setCodServico("RA114");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_114 ws = new RAWebServices_114();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA114Response wsResponse = ws.RA114_EliminarDIGITA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA114Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA114Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = msgErro + (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
		
				if (Boolean.TRUE.equals(isOk)){
					numProcesso = wsResponse.getRA114Output().getCPROCESSO().replaceAll("^0+(?!$)", "");
					logger.debug("{}  [{}] numProcesso: {} " , uuid, CLASS_NAME,numProcesso);
				}

				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}

	public void apagaFicheiroLocal() {
		try {
			File localFile = new File(localFullName);
			Files.delete(localFile.toPath());
		} catch (NoSuchFileException e) {

		} catch (IOException e) {
			e.printStackTrace();
			logger.error("{}  [{}] {} Local: ",uuid , CLASS_NAME ,e.getMessage());
		}
	}


	public Boolean apagaFicheiroLocal(String fileName) {
		Boolean result = true;
		try {
			File localFile = new File(localFullName);
			Files.delete(localFile.toPath());
		} catch (NoSuchFileException e) {
			e.printStackTrace();
			result = true;
		} catch (IOException e) {
			e.printStackTrace();
			result = false;
			logger.error("{}  [{}] {} Local: ",uuid , CLASS_NAME ,e.getMessage());
		}

		return result;
	}
	
}
