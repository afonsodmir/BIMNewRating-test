package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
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
import com.via.app.ws.RAWebServices_879;
import com.via.app.ws.RAWebServices_889;
import com.via.app.ws.RAWebServices_889;
import com.via.app.ws.message.requests.RA879RequestHeader;
import com.via.app.ws.message.requests.RA889RequestHeader;
import com.via.app.ws.message.requests.RA889RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Occurs;
import com.via.app.ws.message.responses.RA879Occurs;
import com.via.app.ws.message.responses.RA879Response;
import com.via.app.ws.message.responses.RA889Response;
import com.via.app.ws.message.responses.RA889Response;

@WebServlet("/RA8790")
public class RA8790_CarregamentoDemonstracaoFinanceira extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA8790_CarregamentoDemonstracaoFinanceira.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA8790_CarregamentoDemonstracaoFinanceira() {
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "879", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "879");
		session.setAttribute("RA109Response", wResponse);


		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {

			logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
			RA879RequestHeader wsRequest = isValideInput(request,paramStr, true);
			initVars(request);
			chamaAS400(request.getSession(false), wsRequest);
			if(isOk){
				listaCheckpoints(request,paramStr);
			}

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
			if(isOk){
				response.sendRedirect("./pages/RA8790_CarregamentoDemonstracaoFinanceira.jsp");
			}else{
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "879", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "879");
		session.setAttribute("RA109Response", wResponse);


		//prepara o pedido e depois faz a chamada
		RA879RequestHeader wsRequest = isValideInput(request,"", false);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {
			response.sendRedirect("./pages/RA8790_CarregamentoDemonstracaoFinanceira.jsp.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA879Request");
		session.removeAttribute("RA879Response");
				Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

	private RA879RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		RA879RequestHeader wsRequest = new RA879RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
	
		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO"));	
				wsRequest.setVERSAO(request.getParameter("VERSAO"));

				wsRequest.setTEMPLATE(request.getParameter("TEMPLATE") != null  ? request.getParameter("TEMPLATE") : "" );
				wsRequest.setESTADO(request.getParameter("ESTADO") != null  ? request.getParameter("ESTADO") : "" );
	}
			else{
				wsRequest.setCIF(request.getParameter("valor4"));
				wsRequest.setTEMPLATE(URLDecoder.decode(request.getParameter("valor2"), StandardCharsets.UTF_8));
				wsRequest.setESTADO(URLDecoder.decode(request.getParameter("valor3"), StandardCharsets.UTF_8));				
				wsRequest.setEXERCICIO(request.getParameter("valor5"));	
				wsRequest.setVERSAO(request.getParameter("valor6"));
			}
		} else {
				wsRequest = (RA879RequestHeader) session.getAttribute("RA879RequestHeader");
				wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		}
				if (request.getParameter("input_next_page_RA8790") != null
				&& !request.getParameter("input_next_page_RA8790").isEmpty()) {
			RA879Response occuResponse = (RA879Response) session.getAttribute("RA879Response");
			session.setAttribute("RA879BeginPage", true);
			Stream<RA879Occurs> stream = occuResponse.getRA879ListOccurs().stream();
			RA879Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA879RequestHeader) session.getAttribute("RA879RequestHeader");
			wsRequest.setORDEM_PAG(nextPage.getORDEM());

		} else if (request.getParameter("input_first_page_RA8790") != null
				&& !request.getParameter("input_first_page_RA8790").isEmpty()) {
			wsRequest = (RA879RequestHeader) session.getAttribute("RA879RequestHeader");
			// Limpar campos paginaçao
			session.setAttribute("RA879BeginPage", false);
			wsRequest.setORDEM_PAG("0");
		} 


		authBean.getViaHeader().setCodServico("RA879");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA879RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA879RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_879 ws = new RAWebServices_879();
		List<RA879Occurs> listaBal = new ArrayList<RA879Occurs>();
		RA879Response wsResponse;
		String campoPaginacao;
		do{
			logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			wsResponse = ws.RA879_CarregBalancoProv(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
			authBean.setViaHeader(wsResponse.getRA879RequestHeader().getViaHeader());
			listaBal.addAll(wsResponse.getRA879ListOccurs());
			logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
			if(wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK") || wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("FC")){
				int lastIndex = wsResponse.getRA879ListOccurs().size() - 1;
				campoPaginacao = wsResponse.getRA879ListOccurs().get(lastIndex).getORDEM();
				wsRequest.setORDEM_PAG(campoPaginacao);
			}
		}while (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK"));
		wsResponse.setRA879ListOccurs(listaBal);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA879RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RM190Output", listaBal);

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
			session.setAttribute("RA879Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}


		private RA889Response listaCheckpoints(HttpServletRequest request,String paramStr) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA889RequestHeader wsRequest = new RA889RequestHeader();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				
				if (paramStr != null &&  paramStr.contains("FASTPATH=REDIRECT")) {
					wsRequest.setCIF(request.getParameter("valor4"));
					wsRequest.setEXERCICIO(request.getParameter("valor5"));	
					wsRequest.setVERSAO(request.getParameter("valor6"));
				}
				else{

					wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
					wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "" );
	
				}

				authBean.getViaHeader().setCodServico("RA889");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_889 ws = new RAWebServices_889();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA889Response wsResponse = ws.RA889_ListaCheckPointsProv(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
				authBean.setViaHeader(wsResponse.getRA889RequestHeader().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA889RequestHeader().getViaHeader());
				logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
				isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
						|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
				logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);
		
				String errorCode = wsResponse.getErrorheader().getERRCODE().trim();
		
				authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
				authBean.setErroCode(errorCode);
				if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
						|| errorCode.equalsIgnoreCase("VI8011")) {
		
							String msgErro =  (wsResponse.getErrorheader().getDESCERR()).trim();
							authBean.setMsgErro(msgErro);
					logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				else if(errorCode.equalsIgnoreCase("VI9837") ){
					authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
				}
				else {
					String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
					authBean.setMsgErro(msgErro);
					logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
				}
				request.getSession().setAttribute("RM709ListOccurs", (List)wsResponse.getRA889ListOccurs());
				request.getSession().setAttribute("RA889Response", wsResponse);
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}
}
