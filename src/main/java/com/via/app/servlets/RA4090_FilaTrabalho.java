package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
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
import com.via.app.ws.RAWebServices_409;
import com.via.app.ws.message.requests.RA409RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Response;
import com.via.app.ws.message.responses.RA409Occurs;
import com.via.app.ws.message.responses.RA409Response;

@WebServlet("/RA4090")
public class RA4090_FilaTrabalho extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA4090_FilaTrabalho.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA4090_FilaTrabalho() {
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
		
		//Guarda a mensagem antiga do quando venha de um redirect com erro....
		String msgOld = "";
		if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
			logger.trace("{}  [{}] Vai guardar a mensagem anterior...", uuid, CLASS_NAME);
			msgOld = authBean.getMsgErro();
		}
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "409", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "409");
		session.setAttribute("RA109Response", wResponse);

		initVars(request);
		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {

			logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
			RA409RequestHeader wsRequest = isValideInput(request,paramStr, true);
			
			chamaAS400(request.getSession(false), wsRequest);

		}
		RA189Response responselistbox = RA1890_ListBoxs.getListBox(request,"RA409","","");
		request.getSession().setAttribute("RA409Listbox", responselistbox);
					 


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

		//Volta a pagina
		try {
			response.sendRedirect("./pages/RA4090_FilaTrabalho.jsp");
			/*
			if(isOk){
				response.sendRedirect("./pages/RA4090_FilaTrabalho.jsp");
			}
				else{
				session.setAttribute("voltaPaginaAnterior", "S");
				response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
				+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
				+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
				+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
				+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
			}
			*/
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.trace("{}  [{}]doGet End", uuid, CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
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
		HttpSession session = request.getSession();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "409", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "409");
		session.setAttribute("RA109Response", wResponse);


		//prepara o pedido e depois faz a chamada
		RA409RequestHeader wsRequest = isValideInput(request,"", false);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {
			response.sendRedirect("./pages/RA4090_FilaTrabalho.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA409Request");
		session.removeAttribute("RA409Response");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.removeAttribute("cli-cif");
		session.removeAttribute("cli-name");
		session.setAttribute("Login",authBean);
	}

	private RA409RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		RA409RequestHeader wsRequest = new RA409RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");

		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") && paramStr.contains("ORIGEM=Especial")) {
				wsRequest.setCIF(request.getParameter("CLI-CIF"));
				session.setAttribute("cli-cif", request.getParameter("CLI-CIF"));
				session.setAttribute("cli-name", Sessao.decode(request.getParameter("CLI-NOME")));
				wsRequest.setTIPOACTIVID("02");
			}
			else if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setTIPOACTIVID("02");
			}
			else{

				wsRequest.setCIF(request.getParameter("valor1"));
				wsRequest.setCIF_PAG(request.getParameter("valor2"));
				wsRequest.setIDGR_PAG(request.getParameter("valor3"));
				wsRequest.setSEQ_PAG(request.getParameter("valor4"));
				wsRequest.setTIPOACTIVID(request.getParameter("valor5"));
			}
		} else {
				wsRequest = (RA409RequestHeader) session.getAttribute("RA409RequestHeader");
				if(wsRequest == null)
				wsRequest = new RA409RequestHeader();
				wsRequest.setCIF(request.getParameter("CLI-CIF"));
				wsRequest.setTIPOACTIVID(request.getParameter("TIPOACTIVID"));
				wsRequest.setCIF_PAG("");
				wsRequest.setIDGR_PAG("");
				wsRequest.setSEQ_PAG("");
		}
				if (request.getParameter("input_next_page_RA4090") != null
				&& !request.getParameter("input_next_page_RA4090").isEmpty()) {
			RA409Response occuResponse = (RA409Response) session.getAttribute("RA409Response");
			session.setAttribute("RA409BeginPage", true);
			Stream<RA409Occurs> stream = occuResponse.getRA409ListOccurs().stream();
			RA409Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA409RequestHeader) session.getAttribute("RA409RequestHeader");
			if(wsRequest.getCIF() == null){
				wsRequest.setCIF("");
			}
			if(wsRequest.getTIPOACTIVID() == null){
				wsRequest.setTIPOACTIVID(request.getParameter("input_combo"));
			}
			wsRequest.setSEQ_PAG(nextPage.getSEQ());
			wsRequest.setCIF_PAG(nextPage.getCIF());
			wsRequest.setIDGR_PAG(nextPage.getIDGR());

		} else if (request.getParameter("input_first_page_RA4090") != null
				&& !request.getParameter("input_first_page_RA4090").isEmpty()) {
			wsRequest = (RA409RequestHeader) session.getAttribute("RA409RequestHeader");
			// Limpar campos paginaçao
			session.setAttribute("RA409BeginPage", false);
			wsRequest.setSEQ_PAG("0");
			wsRequest.setCIF_PAG("");
			wsRequest.setIDGR_PAG("");
			if(wsRequest.getCIF() == null){
				wsRequest.setCIF("");
			}
			if(wsRequest.getTIPOACTIVID() == null){
				wsRequest.setTIPOACTIVID("");
			}
		} 


		authBean.getViaHeader().setCodServico("RA409");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA409RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA409RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_409 ws = new RAWebServices_409();
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		RA409Response wsResponse = ws.RA409_ListaFilaTrabalho(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA409RequestHeader().getViaHeader());

		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA409RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA409NextPage", false);

		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA409NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok")) {
			session.setAttribute("RA409NextPage", true);
		} else {
			session.setAttribute("RA409BeginPage", false);
		}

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
			session.setAttribute("RA409Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
