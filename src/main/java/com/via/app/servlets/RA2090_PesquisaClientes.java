package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.errors.ARCK0001;
import com.via.app.ws.RAWebServices_209;
import com.via.app.ws.message.requests.RA201Request;
import com.via.app.ws.message.requests.RA209RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Response;
import com.via.app.ws.message.responses.RA209Response;

import via.webservice.params.LoadParameters;

@WebServlet("/RA2090")
public class RA2090_PesquisaClientes extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA2090_PesquisaClientes.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = true;
	boolean redirect = false;
	public RA2090_PesquisaClientes() {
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

		logger.trace("{}  [{}]doGet Start", uuid, CLASS_NAME);

		//Guarda a mensagem antiga do quando venha de um redirect com erro....
		String msgOld = "";
		if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
			logger.trace("{}  [{}] Vai guardar a mensagem anterior...", uuid, CLASS_NAME);
			msgOld = authBean.getMsgErro();
		}
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "209", "");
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
		CleanValues(request);

		// Fim valida se tem acesso a pagina
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "209");
		session.setAttribute("RA109Response", wResponse);
		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			RA209RequestHeader wsRequest = isValideInput(request,paramStr,true);
			initVars(request);
			chamaAS400(request.getSession(false), wsRequest);

		}

		RA189Response responselistbox = RA1890_ListBoxs.getListBox(request,"RA209","","");
		request.getSession().setAttribute("RA209Listbox", responselistbox);

						//Volta a pagina
						if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
							logger.trace("{}  [{}] Vai executar redirect porque veio com indicador", uuid, CLASS_NAME);
							session.removeAttribute("voltaPaginaAnterior");
							logger.trace("{}  [{}] Erro anterior: {}", uuid, CLASS_NAME,msgOld);
							if(authBean.getMsgErro().trim().isEmpty()){
								authBean.setMsgErro(msgOld);	
							}
							else {
								authBean.setMsgErro(authBean.getMsgErro()+"|"+msgOld);	
							}
			
							session.setAttribute("Login", authBean);
						}

		try {
			response.sendRedirect("./pages/RA2090_PesquisaClientes.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// valida sessao java
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		if (authBean == null) {
			response.sendRedirect("./RA1010");
			return;
		}

		authBean.setUuid(UUID.randomUUID().toString());

		uuid = authBean.getUuid();

		logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
		RA209RequestHeader wsRequest = isValideInput(request,"", false);
			
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {
			response.sendRedirect("./pages/RA2090_PesquisaClientes.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void CleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA209RequestHeader");
		session.removeAttribute("RA209Response");
		session.setAttribute("RA209NextPage", false);
		session.setAttribute("RA209BeginPage", false);
		session.removeAttribute("cli-cif");
		session.removeAttribute("cli-name");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
		redirect = false;
	}

	private RA209RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		RA209RequestHeader wsRequest = new RA209RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");


		
		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S")) {


			}
			else{

				wsRequest.setCIF(request.getParameter("valor1").trim());
				wsRequest.setNOME(request.getParameter("valor2").trim());
				wsRequest.setNUIT(request.getParameter("valor3").trim());
				wsRequest.setACTIVIDADES(request.getParameter("valor4").trim());
				wsRequest.setCIF_PAG(request.getParameter("valor5").trim());
				
				if(request.getParameter("valor5") != null && !request.getParameter("valor5").isEmpty()){
					redirect = true;
				}

			}


		}else{
		if (request.getParameter("CIF_CLIENT") != null && !request.getParameter("CIF_CLIENT").isEmpty()) {
			wsRequest.setCIF(request.getParameter("CIF_CLIENT").trim());
		} else {
			wsRequest.setCIF("");
		}

		wsRequest.setCIF_PAG("");

		if (request.getParameter("NOME_CLIENT") != null && !request.getParameter("NOME_CLIENT").isEmpty()) {
			wsRequest.setNOME(request.getParameter("NOME_CLIENT").trim());
		} else {
			wsRequest.setNOME("");
		}

		if (request.getParameter("NUIT_CLIENT") != null && !request.getParameter("NUIT_CLIENT").isEmpty()) {
			wsRequest.setNUIT(request.getParameter("NUIT_CLIENT").trim());
		}
		
		if (request.getParameter("SELECT_ACTIVIROFF") != null && !request.getParameter("SELECT_ACTIVIROFF").isEmpty()) {
			wsRequest.setACTIVIDADES(request.getParameter("SELECT_ACTIVIROFF").trim());
		}
	}
		authBean.getViaHeader().setCodServico("RA209");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA209RequestHeader", wsRequest);
		return wsRequest;
	}

	private RA209RequestHeader formatFastPath(HttpServletRequest request) {
		// Formata campos para o copy
		isOk = true;
		RA209RequestHeader wsRequest = new RA209RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");

		if (request.getParameter("valor1") != null && !request.getParameter("valor1").isEmpty()) {
			wsRequest.setCIF(request.getParameter("valor1").trim());
		} else {
			wsRequest.setCIF("");
		}

		wsRequest.setCIF_PAG("");

		if (request.getParameter("valor2") != null && !request.getParameter("valor2").isEmpty()) {
			wsRequest.setNOME(request.getParameter("valor2").trim());
		} else {
			wsRequest.setNOME("");
		}

		if (request.getParameter("valor3") != null && !request.getParameter("valor3").isEmpty()) {
			wsRequest.setNUIT(request.getParameter("valor3").trim());
		} else {
			wsRequest.setNUIT("");
		}

		if (request.getParameter("valor4") != null && !request.getParameter("valor4").isEmpty()) {
			wsRequest.setCIF_PAG(request.getParameter("valor4").trim());
		} else {
			wsRequest.setCIF_PAG("");
		}
		authBean.getViaHeader().setCodServico("RA209");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA209RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA209RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_209 ws = new RAWebServices_209();
		// Campos In e Out
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		RA209Response wsResponse = ws.RA209_ListaClientes(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA209RequestHeader().getViaHeader());
		logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA209RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA209NextPage", false);
		session.setAttribute("RA209BeginPage", false);
		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA209NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok") ) {
			session.setAttribute("RA209NextPage", true);
		}

		if(redirect)
		session.setAttribute("RA209BeginPage", true);


		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);

		} 
		
		else if(errorCode.equalsIgnoreCase("VI9837") ){
			authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
		}
		else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA209Response", wsResponse);
		}

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
