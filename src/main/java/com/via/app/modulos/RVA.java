package com.via.app.modulos;


import java.io.File;
import java.util.LinkedHashMap;
import java.util.UUID;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import via.webservice.params.LoadParameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.ws.RAWebServices_309;
import com.via.app.ws.RAWebServices_329;
import com.via.app.ws.RAWebServices_349;
import com.via.app.ws.RAWebServices_702;
import com.via.app.ws.message.requests.RA309RequestHeader;
import com.via.app.ws.message.requests.RA329RequestHeader;
import com.via.app.ws.message.requests.RA349RequestHeader;
import com.via.app.ws.message.requests.RA702Request;
import com.via.app.ws.message.requests.RA702RequestHeader;
import com.via.app.ws.message.responses.RA309Response;
import com.via.app.ws.message.responses.RA329Response;
import com.via.app.ws.message.responses.RA349Response;
import com.via.app.ws.message.responses.RA702Response;


public class RVA extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RVA.class.getSimpleName();
	private String paramsLocation = "";
	private String coreSys = "";
	private boolean isOk = false;
	private String uuid = "";
	private String msgErro;
	private LinkedHashMap<String, String> digitaParams;
	private RA309Response distcapitaisRVA_response;
	private RA329Response pesofaturRVA_response;
	private RA349Response pesofaturperRVA_response;
	private RA702Response consultaRVA_response;

	public RVA() {
		super();
	}			
	
	public boolean isOk() {
		return isOk;
	}
	public String getMsgErro() {
		return msgErro;
	}



	
	public RA309Response getDistcapitaisRVA_response() {
		return distcapitaisRVA_response;
	}

	public RA329Response getPesofaturRVA_response() {
		return pesofaturRVA_response;
	}

	public RA349Response getPesofaturperRVA_response() {
		return pesofaturperRVA_response;
	}

	private void initResponse(){
		distcapitaisRVA_response = new RA309Response();
		pesofaturRVA_response = new RA329Response();
		pesofaturperRVA_response = new RA349Response();
	}

	private void initVars(HttpServletRequest request) {
				logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
				isOk = true;
				paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
				logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
				coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
				logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);
				digitaParams = LoadParameters.loadParams(paramsLocation + File.separator + "digitaParams.xml", uuid);
				logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);
		
	}


	public Boolean obterRVA(HttpServletRequest request){
		initVars(request);
		initResponse();
		if(Boolean.TRUE.equals(isOk)){
			distcapitaisRVA_response = distcapitaisRVA(request);
		}
		if(Boolean.TRUE.equals(isOk)){
			pesofaturRVA_response = pesofaturRVA(request);
		}
		if(Boolean.TRUE.equals(isOk)){
			pesofaturperRVA_response = pesofaturperRVA(request);
		}
		if(Boolean.TRUE.equals(isOk)){
			consultaRVA_response = consultaRVA(request);
		}
		
		return isOk;
	}
		

	





	private RA309Response distcapitaisRVA(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();

				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA309RequestHeader wsRequest = new RA309RequestHeader();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO")!= null  ? request.getParameter("VERSAO") : "" );

		
				authBean.getViaHeader().setCodServico("RA309");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_309 ws = new RAWebServices_309();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA309Response wsResponse = ws.RA309_DistribCapitalRVA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA309RequestHeader().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA309RequestHeader().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}


	private RA329Response pesofaturRVA(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
		
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA329RequestHeader wsRequest = new RA329RequestHeader();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "" );

		
				authBean.getViaHeader().setCodServico("RA329");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_329 ws = new RAWebServices_329();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA329Response wsResponse = ws.RA329_PesoFaturacaoRVA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
				authBean.setViaHeader(wsResponse.getRA329RequestHeader().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA329RequestHeader().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					 msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}

	private RA349Response pesofaturperRVA(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA349RequestHeader wsRequest = new RA349RequestHeader();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "" );

		
				authBean.getViaHeader().setCodServico("RA349");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_349 ws = new RAWebServices_349();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA349Response wsResponse = ws.RA349_PesoFaturacaoPercentRVA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
				authBean.setViaHeader(wsResponse.getRA349RequestHeader().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA349RequestHeader().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}

	private RA702Response consultaRVA(HttpServletRequest request) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA702Request wsRequest = new RA702Request();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "" );
				authBean.getViaHeader().setCodServico("RA702");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_702 ws = new RAWebServices_702();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA702Response wsResponse = ws.RA702_ConsultaRVA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
				authBean.setViaHeader(wsResponse.getRA702Request().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA702Request().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}	
}
