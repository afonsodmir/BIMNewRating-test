package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import via.webservice.params.LoadParameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.errors.ARCK0001;
import com.via.app.ws.RAWebServices_309;
import com.via.app.ws.RAWebServices_329;
import com.via.app.ws.RAWebServices_349;
import com.via.app.ws.RAWebServices_706;
import com.via.app.ws.message.requests.RA309RequestHeader;
import com.via.app.ws.message.requests.RA329RequestHeader;
import com.via.app.ws.message.requests.RA349RequestHeader;
import com.via.app.ws.message.requests.RA706Request;
import com.via.app.ws.message.requests.RA706RequestHeader;
import com.via.app.ws.message.responses.*;

@WebServlet("/RA7060")
public class RA7060_ConsultaRVA extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA7060_ConsultaRVA.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;

	public RA7060_ConsultaRVA() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		// incio valida sessao java
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		if (authBean == null) {
			try {
				response.sendRedirect("./RA1010");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return;
		}

		// Fim valida sessao java
		authBean.setUuid(UUID.randomUUID().toString());
		uuid = authBean.getUuid();
		logger.trace("{}  [{}]doGet Start", uuid, CLASS_NAME);
		
		if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
			logger.trace("{}  [{}] Vai executar redirect porque veio com indicador", uuid, CLASS_NAME);
			session.removeAttribute("voltaPaginaAnterior");
			try {

				response.sendRedirect("./pages/RA7060_DetalheAlteracoesDadosCliente.jsp");
			} catch (Exception e) {
				
		}
		return;
		}
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "706", "");
		boolean success = (wsResponse.getRA102Output().getIACESSO().equalsIgnoreCase("S"));


		if (!success) {
			logger.trace("{}  [{}] Utilizador nao tem acesso...", uuid, CLASS_NAME);
			authBean.setMsgErro("Utilizador nao tem acesso...");
			
			session.setAttribute("Login", authBean);
			logger.trace("{}  [{}] Fim Valida se tem acesso a pagina , encaminhar para pagina de erro...", uuid,
					CLASS_NAME);
			try {
					session.setAttribute("voltaPaginaAnterior", "S");
					response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
		+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina

		//Limpa dados sessao da transação
		cleanValues(request);


		//Lista botoes...
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "706");
		session.setAttribute("RA109Response", wResponse);		

		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			logger.trace("{}  [{}] FASTPATH Start", uuid, CLASS_NAME);
			RA706Request wsRequest = isValideInput(request,paramStr, true);
			initVars(request);
			if(Boolean.TRUE.equals(isOk)){
				distcapitaisRVA(session,request);
			}
			if(Boolean.TRUE.equals(isOk)){
				pesofaturRVA(session,request);
			}
			if(Boolean.TRUE.equals(isOk)){
				pesofaturperRVA(session,request);
			}
			if(Boolean.TRUE.equals(isOk)){
				chamaAS400(request.getSession(false), wsRequest);
			}
			
			

		}
		
				//Volta a pagina
		try {
			if(isOk){
				response.sendRedirect("./pages/RA7060_ConsultaRVA.jsp");
			}
				else{
				session.setAttribute("voltaPaginaAnterior", "S");
				response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
				+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
				+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
				+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
				+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]doGet End", uuid, CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				HttpSession session = request.getSession();
		// incio valida sessao java
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		if (authBean == null) {
			try {
				response.sendRedirect("./RA1010");
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		// Fim valida sessao java
		authBean.setUuid(UUID.randomUUID().toString());
		uuid = authBean.getUuid();
		logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);


		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "706", "");
		boolean success = (wsResponse.getRA102Output().getIACESSO().equalsIgnoreCase("S"));


		if (!success) {
			logger.trace("{}  [{}] Utilizador nao tem acesso...", uuid, CLASS_NAME);
			authBean.setMsgErro("Utilizador nao tem acesso...");
			
			session.setAttribute("Login", authBean);
			logger.trace("{}  [{}] Fim Valida se tem acesso a pagina , encaminhar para pagina de erro...", uuid,
					CLASS_NAME);
			try {
					session.setAttribute("voltaPaginaAnterior", "S");
					response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
		+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina

		
		//Lista botoes...
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "706");
		session.setAttribute("RA109Response", wResponse);
		
		//prepara o pedido e depois faz a chamada
		RA706Request wsRequest = isValideInput(request,"", false);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {

			if(isOk)
			response.sendRedirect("./pages/RA7060_ConsultaRVA.jsp");
			else
					response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
		+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA706Request");
		session.removeAttribute("RA706Response");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

	private RA706Request isValideInput(HttpServletRequest request,String paramStr, boolean fastPath)  {
		// Formata campos para o copy
		isOk = true;
		RA706Request wsRequest = new RA706Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));

		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO")!= null  ? request.getParameter("EXERCICIO") : "" );
				wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "00" ) ;
				wsRequest.setCAE(request.getParameter("CAE")!= null  ? request.getParameter("CAE") : "" );
				wsRequest.setESTADO(request.getParameter("ESTADO") != null  ? request.getParameter("ESTADO") : "" );
				wsRequest.setTEMPLATE(request.getParameter("TEMPLATE") != null  ? request.getParameter("TEMPLATE") : "" );
			}


		} else {
				//wsRequest = (RA706RequestHeader) session.getAttribute("RA706RequestHeader");
				//wsRequest.setATRIBUTOS(request.getParameter("SELECT_ALTERADOS"));
		}


		authBean.getViaHeader().setCodServico("RA706");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA706Request", wsRequest);
		return wsRequest;
	}

	private void initVars(HttpServletRequest request) {
		logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
		isOk = true;
		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);

		logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);

	}

		private RA309Response distcapitaisRVA(HttpSession session,HttpServletRequest request) {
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
		
							String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else if(errorCode.equalsIgnoreCase("RA1")){
					isOk = true;
					authBean.setMsgErro("");
				}
				else {
					String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				session.setAttribute("RM219Output", (RA309Output) wsResponse.getRA309Output());
				session.setAttribute("RM219ListOccurs", (ArrayList<RA309Occurs>) wsResponse.getRA309ListOccurs());
				return wsResponse;
	}


	private RA329Response pesofaturRVA(HttpSession session,HttpServletRequest request) {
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
		
							String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else if(errorCode.equalsIgnoreCase("RA1")){
					isOk = true;
					authBean.setMsgErro("");
				}
				else {
					String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				session.setAttribute("RM239ListOccurs", (List) wsResponse.getRA329ListOccurs());
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}

	private RA349Response pesofaturperRVA(HttpSession session,HttpServletRequest request) {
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
		
							String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else if(errorCode.equalsIgnoreCase("RA1")){
					isOk = true;
					authBean.setMsgErro("");
				}
				else {
					String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}

				session.setAttribute("RM259ListOccurs", (List) wsResponse.getRA349ListOccurs());
		
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}



	private void chamaAS400(HttpSession session, RA706Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.getViaHeader().setCodServico("RA706");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_706 ws = new RAWebServices_706();
		RA706Response wsResponse = ws.RA706_ConsultaRVAFechado(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA706Request().getViaHeader());
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA706Request().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);

		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA706Response", wsResponse);
			session.setAttribute("180Output", (RA706Output) wsResponse.getRA706Output());
			session.setAttribute("hasRVA", true);
		}

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
