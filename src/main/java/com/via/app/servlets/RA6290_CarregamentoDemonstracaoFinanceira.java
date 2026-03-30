package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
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
import com.via.app.ws.RAWebServices_629;
import com.via.app.ws.RAWebServices_639;
import com.via.app.ws.RAWebServices_889;
import com.via.app.ws.message.requests.RA629RequestHeader;
import com.via.app.ws.message.requests.RA639RequestHeader;
import com.via.app.ws.message.requests.RA889RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Occurs;
import com.via.app.ws.message.responses.RA629Occurs;
import com.via.app.ws.message.responses.RA629Response;
import com.via.app.ws.message.responses.RA639Response;
import com.via.app.ws.message.responses.RA889Response;

@WebServlet("/RA6290")
public class RA6290_CarregamentoDemonstracaoFinanceira extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA6290_CarregamentoDemonstracaoFinanceira.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA6290_CarregamentoDemonstracaoFinanceira() {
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "629", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "629");
		session.setAttribute("RA109Response", wResponse);


		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {

			logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
			RA629RequestHeader wsRequest = isValideInput(request,paramStr, true);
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
				response.sendRedirect("./pages/RA6290_CarregamentoDemonstracaoFinanceira.jsp");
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "629", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "629");
		session.setAttribute("RA109Response", wResponse);


		//prepara o pedido e depois faz a chamada
		RA629RequestHeader wsRequest = isValideInput(request,"", false);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {
			response.sendRedirect("./pages/RA6290_CarregamentoDemonstracaoFinanceira.jsp.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA629Request");
		session.removeAttribute("RA629Response");
				Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

	private RA629RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		isOk = true;
		RA629RequestHeader wsRequest = new RA629RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
	
		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setEXERCICIO(request.getParameter("EXERCICIO"));	
				wsRequest.setVERSAO(request.getParameter("VERSAO"));

				wsRequest.setTEMPLATE(request.getParameter("TEMPLATE") != null  ? new String(request.getParameter("TEMPLATE").getBytes(), StandardCharsets.UTF_8) : "" );
				wsRequest.setESTADO(request.getParameter("ESTADO") != null  ? new String(request.getParameter("ESTADO").getBytes(), StandardCharsets.UTF_8) : "" );
	}
			else{
				wsRequest.setTEMPLATE(URLDecoder.decode(request.getParameter("valor2"), StandardCharsets.UTF_8));
				wsRequest.setESTADO(URLDecoder.decode(request.getParameter("valor3"), StandardCharsets.UTF_8));
				wsRequest.setEXERCICIO(request.getParameter("valor5"));	
				wsRequest.setVERSAO(request.getParameter("valor6"));
			}
		} else {
				wsRequest = (RA629RequestHeader) session.getAttribute("RA629RequestHeader");
				wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		}
				if (request.getParameter("input_next_page_RA6290") != null
				&& !request.getParameter("input_next_page_RA6290").isEmpty()) {
			RA629Response occuResponse = (RA629Response) session.getAttribute("RA629Response");
			session.setAttribute("RA629BeginPage", true);
			Stream<RA629Occurs> stream = occuResponse.getRA629ListOccurs().stream();
			RA629Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA629RequestHeader) session.getAttribute("RA629RequestHeader");
			wsRequest.setORDEM_PAG(nextPage.getORDEM());

		} else if (request.getParameter("input_first_page_RA6290") != null
				&& !request.getParameter("input_first_page_RA6290").isEmpty()) {
			wsRequest = (RA629RequestHeader) session.getAttribute("RA629RequestHeader");
			// Limpar campos paginaçao
			session.setAttribute("RA629BeginPage", false);
			wsRequest.setORDEM_PAG("0");
		} 


		authBean.getViaHeader().setCodServico("RA629");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA629RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA629RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_629 ws = new RAWebServices_629();
		List<RA629Occurs> listaBal = new ArrayList<RA629Occurs>();
		RA629Response wsResponse;
		String campoPaginacao;
		do{
			logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			wsResponse = ws.RA629_ConsultaBalanco(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
			authBean.setViaHeader(wsResponse.getRA629RequestHeader().getViaHeader());
			listaBal.addAll(wsResponse.getRA629ListOccurs());
			logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
			if(wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK") || wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("FC")){
				int lastIndex = wsResponse.getRA629ListOccurs().size() - 1;
				campoPaginacao = wsResponse.getRA629ListOccurs().get(lastIndex).getORDEM();
				wsRequest.setORDEM_PAG(campoPaginacao);
			}
		}while (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK"));
		wsResponse.setRA629ListOccurs(listaBal);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA629RequestHeader().getViaHeader());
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
			session.setAttribute("RA629Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}


		private RA639Response listaCheckpoints(HttpServletRequest request,String paramStr) {
				// valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				authBean.setUuid(UUID.randomUUID().toString());
				uuid = authBean.getUuid();
				logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
				RA639RequestHeader wsRequest = new RA639RequestHeader();
				wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
				
				if (paramStr != null &&  paramStr.contains("FASTPATH=REDIRECT")) {
					wsRequest.setEXERCICIO(request.getParameter("valor5"));	
					wsRequest.setVERSAO(request.getParameter("valor6"));
				}
				else{

					wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") != null  ? request.getParameter("EXERCICIO") : "" );
					wsRequest.setVERSAO(request.getParameter("VERSAO") != null  ? request.getParameter("VERSAO") : "" );
	
				}

				authBean.getViaHeader().setCodServico("RA639");
				wsRequest.setViaHeader(authBean.getViaHeader());
				RAWebServices_639 ws = new RAWebServices_639();
				logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
				RA639Response wsResponse = ws.RA639_ListaCheckPoints(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
				authBean.setViaHeader(wsResponse.getRA639RequestHeader().getViaHeader());
				logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA639RequestHeader().getViaHeader());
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
				request.getSession().setAttribute("RM709ListOccurs", (List)wsResponse.getRA639ListOccurs());
				request.getSession().setAttribute("RA639Response", wsResponse);
				logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
				return wsResponse;
	}
}
