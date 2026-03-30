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
import com.via.app.ws.RAWebServices_951;
import com.via.app.ws.message.requests.RA951RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Occurs;
import com.via.app.ws.message.responses.RA951Occurs;
import com.via.app.ws.message.responses.RA951Response;

@WebServlet("/RA9510")
public class RA9510_AuditoriaDetalheInteracao extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA9510_AuditoriaDetalheInteracao.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA9510_AuditoriaDetalheInteracao() {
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

				response.sendRedirect("./pages/RA9510_AuditoriaDetalheInteracao.jsp");
			} catch (Exception e) {
				
		}
		return;
		}
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "951", "");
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
		+ wsResponse.getRA102Output().getCHVREDIR04());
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "951");
		session.setAttribute("RA109Response", wResponse);


		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {

			logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
			RA951RequestHeader wsRequest = isValideInput(request,paramStr, true);
			initVars(request);
			chamaAS400(request.getSession(false), wsRequest);

		} 
		//Volta a pagina
		try {
				response.sendRedirect("./pages/RA9510_AuditoriaDetalheInteracao.jsp");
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "951", "");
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
		+ wsResponse.getRA102Output().getCHVREDIR04());
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina

		
		//Lista botoes...
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "951");
		session.setAttribute("RA109Response", wResponse);


		//prepara o pedido e depois faz a chamada
		RA951RequestHeader wsRequest = isValideInput(request,"", false);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {
			response.sendRedirect("./pages/RA9510_AuditoriaDetalheInteracao.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA951Request");
		session.removeAttribute("RA951Response");
				Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

	private RA951RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath)  {
		// Formata campos para o copy
		isOk = true;
		RA951RequestHeader wsRequest = new RA951RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
	
		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setCIF(request.getParameter("CIF")  == null? "" : request.getParameter("CIF") );
				wsRequest.setCHAVEELECT(request.getParameter("CHAVEELECT")  == null? "" : request.getParameter("CHAVEELECT") );
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO")  == null? "" : request.getParameter("EXERCICIO"));
				wsRequest.setIDAUDIT(request.getParameter("IDAUDIT")  == null? "" : request.getParameter("IDAUDIT"));
				wsRequest.setIDGR(request.getParameter("IDGR")  == null? "" : request.getParameter("IDGR") );
				wsRequest.setVERSAODF(request.getParameter("VERSAODF")  == null? "" : request.getParameter("VERSAODF") );
				wsRequest.setVERSAORVA(request.getParameter("VERSAORVA")  == null? "" : request.getParameter("VERSAORVA") );
				wsRequest.setXNUC(request.getParameter("XNUC")  == null? "" : request.getParameter("XNUC") );
			}
			else{
			wsRequest.setCIF(request.getParameter("valor1")  == null? "" : request.getParameter("valor1") );
			wsRequest.setCHAVEELECT(request.getParameter("valor8")  == null? "" : request.getParameter("valor8") );
			wsRequest.setEXERCICIO(request.getParameter("valor4")  == null? "" : request.getParameter("valor4"));
			wsRequest.setIDAUDIT(request.getParameter("valor2")  == null? "" : request.getParameter("valor2"));
			wsRequest.setIDGR(request.getParameter("valor3")  == null? "" : request.getParameter("valor3") );
			wsRequest.setVERSAODF(request.getParameter("valor6")  == null? "" : request.getParameter("valor6") );
			wsRequest.setVERSAORVA(request.getParameter("valor5")  == null? "" : request.getParameter("valor5") );
			wsRequest.setXNUC(request.getParameter("valor7")  == null? "" : request.getParameter("valor7") );
			}
		} else {
			wsRequest.setCIF(request.getParameter("CIF")  == null? "" : request.getParameter("CIF") );
			wsRequest.setCHAVEELECT(request.getParameter("CHAVEELECT")  == null? "" : request.getParameter("CHAVEELECT") );
			wsRequest.setEXERCICIO(request.getParameter("EXERCICIO")  == null? "" : request.getParameter("EXERCICIO"));
			wsRequest.setIDAUDIT(request.getParameter("IDAUDIT")  == null? "" : request.getParameter("IDAUDIT"));
			wsRequest.setIDGR(request.getParameter("IDGR")  == null? "" : request.getParameter("IDGR") );
			wsRequest.setVERSAODF(request.getParameter("VERSAODF")  == null? "" : request.getParameter("VERSAODF") );
			wsRequest.setVERSAORVA(request.getParameter("VERSAORVA")  == null? "" : request.getParameter("VERSAORVA") );
			wsRequest.setXNUC(request.getParameter("XNUC")  == null? "" : request.getParameter("XNUC") );
		}


				if (request.getParameter("input_next_page_RA9510") != null
				&& !request.getParameter("input_next_page_RA9510").isEmpty()) {
			RA951Response occuResponse = (RA951Response) session.getAttribute("RA951Response");
			session.setAttribute("RA951BeginPage", true);
			Stream<RA951Occurs> stream = occuResponse.getRA951ListOccurs().stream();
			RA951Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA951RequestHeader) session.getAttribute("RA951RequestHeader");
			wsRequest.setNCAMPO_PAG(nextPage.getNCAMPO());

		} else if (request.getParameter("input_first_page_RA9510") != null
				&& !request.getParameter("input_first_page_RA9510").isEmpty()) {
			wsRequest = (RA951RequestHeader) session.getAttribute("RA951RequestHeader");
			// Limpar campos paginaçao
			session.setAttribute("RA951BeginPage", false);
			wsRequest.setNCAMPO_PAG("0000");
		} 


		authBean.getViaHeader().setCodServico("RA951");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA951RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA951RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_951 ws = new RAWebServices_951();
		RA951Response wsResponse;
		List<RA951Occurs> sListBox = new ArrayList<RA951Occurs>();
		do{
			logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			wsResponse = ws.RA951_AuditoriaDetalhe(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
			authBean.setViaHeader(wsResponse.getRA951RequestHeader().getViaHeader());
			sListBox.addAll(wsResponse.getRA951ListOccurs());
			logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
			if(wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK") ||wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("FC")){
			int lastIndex = wsResponse.getRA951ListOccurs().size() - 1;
			String campoPaginacao = wsResponse.getRA951ListOccurs().get(lastIndex).getNCAMPO();
			wsRequest.setNCAMPO_PAG(campoPaginacao);
		}
		}while (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK"));
		wsResponse.setRA951ListOccurs(sListBox);
		logger.debug("{}  [{}]  Request : {} ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {} ", uuid, CLASS_NAME, wsResponse.getRA951RequestHeader().getViaHeader());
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

			authBean.setMsgErro(msgErro);

		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA951Response", wsResponse);
		}

		if(wsResponse.getRA951Output().getNCAMPO_PAG().contentEquals("S")){

		} 

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
