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
import com.via.app.ws.RAWebServices_959;
import com.via.app.ws.message.requests.RA959RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Response;
import com.via.app.ws.message.responses.RA208Output;
import com.via.app.ws.message.responses.RA208Response;
import com.via.app.ws.message.responses.RA959Occurs;
import com.via.app.ws.message.responses.RA959Output;
import com.via.app.ws.message.responses.RA959Response;

@WebServlet("/RA9590")
public class RA9590_Auditoria extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA9590_Auditoria.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA9590_Auditoria() {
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "959", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "959");
		session.setAttribute("RA109Response", wResponse);


		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {

			logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
			RA959RequestHeader wsRequest = isValideInput(request,paramStr, true);
			initVars(request);
			chamaAS400(request.getSession(false), wsRequest);

		} 
		
		try {
			RA189Response responselistbox = RA1890_ListBoxs.getListBox(request,"RA9591","","");
			request.getSession().setAttribute("RA9591Listbox", responselistbox);
		} catch (Exception e) {
			e.printStackTrace();
		}



	try {
		if (paramStr != null) {
			RA189Response responselistbox2;

			if(paramStr != null && paramStr.contains("FASTPATH=S") ) {
				 responselistbox2 = RA1890_ListBoxs.getListBox(request,"RA9592","01","");
			}else{
				 responselistbox2 = RA1890_ListBoxs.getListBox(request,"RA9592",request.getParameter("valor3"),"");

			}
			request.getSession().setAttribute("RA9592Listbox", responselistbox2);
		}

	} catch (Exception e) {
		e.printStackTrace();
	}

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
			response.sendRedirect("./pages/RA9590_AuditoriaInteracoes.jsp");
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "959", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "959");
		session.setAttribute("RA109Response", wResponse);;


		//prepara o pedido e depois faz a chamada
		RA959RequestHeader wsRequest = isValideInput(request,"", false);
		initVars(request);
		if(request.getParameter("btt_execute") != null  && !request.getParameter("btt_execute").isEmpty()){
			chamaAS400(request.getSession(false), wsRequest);
		}
		else if(request.getParameter("input_first_page_RA9590") != null  && !request.getParameter("input_first_page_RA9590").isEmpty()){
			chamaAS400(request.getSession(false), wsRequest);
		}
		else if(request.getParameter("input_next_page_RA9590") != null  && !request.getParameter("input_next_page_RA9590").isEmpty()){
			chamaAS400(request.getSession(false), wsRequest);
		}
		else{
			RA189Response responselistbox2 = RA1890_ListBoxs.getListBox(request,"RA9592",request.getParameter("C2COD"),"");
			request.getSession().setAttribute("RA9592Listbox", responselistbox2);
			wsRequest.setGrupoAccoes(request.getParameter("C2COD"));
			session.setAttribute("RA959RequestHeader", wsRequest);
		}
		
		
		try {
			response.sendRedirect("./pages/RA9590_AuditoriaInteracoes.jsp");

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA959Request");
		session.removeAttribute("RA959Response");
		session.removeAttribute("cli-cif");
		session.removeAttribute("cli-name");
		session.removeAttribute("RA9591Listbox");
		session.removeAttribute("RA9592Listbox");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

	private RA959RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath)  {
		// Formata campos para o copy
		isOk = true;
		RA959RequestHeader wsRequest = new RA959RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		
	
		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setGrupoAccoes("01");
			}
			else{
			
				wsRequest.setCIF(request.getParameter("valor1")  == null? "" : request.getParameter("valor1") );
				wsRequest.setDTACCAOMAX(request.getParameter("valor6")  == null? "" : request.getParameter("valor6") );
				wsRequest.setDTACCAOMIN(request.getParameter("valor5")  == null? "" : request.getParameter("valor5"));
				wsRequest.setGrupoAccoes(request.getParameter("valor3")  == null? "" : request.getParameter("valor3"));
				wsRequest.setTipoAccoes(request.getParameter("valor4")  == null? "" : request.getParameter("valor4") );
				wsRequest.setXNUC(request.getParameter("valor2")  == null? "" : request.getParameter("valor2") );
				wsRequest.setIDAUDIT_PAG(request.getParameter("valor7")  == null? "" : request.getParameter("valor7") );
			
			}
		} else {


			wsRequest.setCIF(request.getParameter("CIF")  == null? "" : request.getParameter("CIF") );
			wsRequest.setDTACCAOMAX(request.getParameter("DTACCAOMAX")  == null? "" : request.getParameter("DTACCAOMAX") );
			wsRequest.setDTACCAOMIN(request.getParameter("DTACCAOMIN")  == null? "" : request.getParameter("DTACCAOMIN"));
			wsRequest.setGrupoAccoes(request.getParameter("SELECT_GRUPOACAO")  == null? "" : request.getParameter("SELECT_GRUPOACAO"));
			wsRequest.setTipoAccoes(request.getParameter("SELECT_TACAO")  == null? "" : request.getParameter("SELECT_TACAO") );
			wsRequest.setXNUC(request.getParameter("XNUC")  == null? "" : request.getParameter("XNUC") );
		
	}
				if (request.getParameter("input_next_page_RA9590") != null
				&& !request.getParameter("input_next_page_RA9590").isEmpty()) {
			RA959Response occuResponse = (RA959Response) session.getAttribute("RA959Response");
			session.setAttribute("RA959BeginPage", true);
			Stream<RA959Occurs> stream = occuResponse.getRA959ListOccurs().stream();
			RA959Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA959RequestHeader) session.getAttribute("RA959RequestHeader");
			wsRequest.setIDAUDIT_PAG(nextPage.getIDAUDIT());

		} else if (request.getParameter("input_first_page_RA9590") != null
				&& !request.getParameter("input_first_page_RA9590").isEmpty()) {
			wsRequest = (RA959RequestHeader) session.getAttribute("RA959RequestHeader");
			// Limpar campos paginaçao
			
			session.setAttribute("RA959BeginPage", false);
			wsRequest.setIDAUDIT_PAG("0000");
		} 


		authBean.getViaHeader().setCodServico("RA959");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA959RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA959RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		RAWebServices_959 ws = new RAWebServices_959();
		RA959Response wsResponse = ws.RA959_AuditTrail(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA959RequestHeader().getViaHeader());

		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA959RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA959NextPage", false);

		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA959NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok")) {
			session.setAttribute("RA959NextPage", true);
		} else {
			session.setAttribute("RA959BeginPage", false);
		}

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
			session.setAttribute("RA959Response", wsResponse);
		}

		if(wsResponse.getRA959Output().getIDAUDIT_PAG().contentEquals("S")){

		} 

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
