package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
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
import com.via.app.ws.RAWebServices_679;
import com.via.app.ws.RAWebServices_679;
import com.via.app.ws.message.requests.RA679RequestHeader;
import com.via.app.ws.message.requests.RA679RequestHeader;
import com.via.app.ws.message.requests.RA679RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA679Occurs;
import com.via.app.ws.message.responses.RA679Response;
import com.via.app.ws.message.responses.RA679Response;
import com.via.app.ws.message.responses.RA679Occurs;
import com.via.app.ws.message.responses.RA679Response;

@WebServlet("/RA6790")
public class RA6790_IndicadoresRacios extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA6790_IndicadoresRacios.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;

	public RA6790_IndicadoresRacios() {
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

				response.sendRedirect("./pages/RA6790_DetalheAlteracoesDadosCliente.jsp");
			} catch (Exception e) {
				
		}
		return;
		}
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "679", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "679");
		session.setAttribute("RA109Response", wResponse);		

		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			logger.trace("{}  [{}] FASTPATH Start", uuid, CLASS_NAME);
			RA679RequestHeader wsRequest = isValideInput(request,paramStr, true);
			initVars(request);
			chamaAS400(request.getSession(false), wsRequest);

		}
		
				//Volta a pagina
		try {
			if(isOk){
				response.sendRedirect("./pages/RA6790_IndicadoresRacios.jsp");
			}
				else{
				session.setAttribute("voltaPaginaAnterior", "S");
			response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR02(), StandardCharsets.UTF_8) + "&valor3="
		+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR03(), StandardCharsets.UTF_8) + "&valor4="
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "679", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "679");
		session.setAttribute("RA109Response", wResponse);
		
		//prepara o pedido e depois faz a chamada
		RA679RequestHeader wsRequest = isValideInput(request,"", false);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {

			if(isOk)
			response.sendRedirect("./pages/RA6790_IndicadoresRacios.jsp");
			else
			response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR02(), StandardCharsets.UTF_8) + "&valor3="
		+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR03(), StandardCharsets.UTF_8) + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA679Request");
		session.removeAttribute("RA679Response");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

	private RA679RequestHeader isValideInput(HttpServletRequest request,String paramStr, boolean fastPath)  {
		// Formata campos para o copy
		isOk = true;
		RA679RequestHeader wsRequest = new RA679RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));

		if (fastPath) {
			
			if (paramStr != null && paramStr.contains("FASTPATH=S") && paramStr.contains("ORIGEM=Especial")) {
				wsRequest.setCIF(request.getParameter("CLI-CIF"));
				session.setAttribute("cli-cif", request.getParameter("CLI-CIF"));
				session.setAttribute("cli-name", Sessao.decode(request.getParameter("CLI-NOME")));
				session.setAttribute("IDGR", request.getParameter("IDGR"));


			}
			else if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
			wsRequest.setEXERCICIO(request.getParameter("EXERCICIO")  != null  ? request.getParameter("EXERCICIO")  : "");
			wsRequest.setVERSAO(request.getParameter("VERSAO")  != null  ? request.getParameter("VERSAO") : "");
			wsRequest.setDTAPROV(request.getParameter("DTAPROV") != null  ? request.getParameter("DTAPROV") : "" );
			wsRequest.setDTFECHO(request.getParameter("DTFECHO")  != null  ? request.getParameter("DTFECHO") : "");
		}
			else{
				
				wsRequest.setEXERCICIO(request.getParameter("valor2")  != null  ? request.getParameter("valor2")  : "");
				wsRequest.setVERSAO(request.getParameter("valor3")  != null  ? request.getParameter("valor3") : "");
				//wsRequest.setDTAPROV(request.getParameter("valor4") != null  ? request.getParameter("valor4") : "" );
				//wsRequest.setDTFECHO(request.getParameter("valor5")  != null  ? request.getParameter("valor5") : "");
		
			}
		} else {
			wsRequest.setEXERCICIO(request.getParameter("EXERCICIO")  != null  ? request.getParameter("EXERCICIO")  : "");
			wsRequest.setVERSAO(request.getParameter("VERSAO")  != null  ? request.getParameter("VERSAO") : "");
			wsRequest.setDTAPROV(request.getParameter("DTAPROV") != null  ? request.getParameter("DTAPROV") : "" );
			wsRequest.setDTFECHO(request.getParameter("DTFECHO")  != null  ? request.getParameter("DTFECHO") : "");
	
		}
				if (request.getParameter("input_next_page_RA6790") != null
				&& !request.getParameter("input_next_page_RA6790").isEmpty()) {
			RA679Response occuResponse = (RA679Response) session.getAttribute("RA679Response");
			session.setAttribute("RA679BeginPage", true);
			Stream<RA679Occurs> stream = occuResponse.getRA679ListOccurs().stream();
			RA679Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA679RequestHeader) session.getAttribute("RA679RequestHeader");
			wsRequest.setNCAMPO_PAG(nextPage.getNCAMPO());

		} else if (request.getParameter("input_first_page_RA6790") != null
				&& !request.getParameter("input_first_page_RA6790").isEmpty()) {
			wsRequest = (RA679RequestHeader) session.getAttribute("RA679RequestHeader");
			// Limpar campos paginaçao
			session.setAttribute("RA679BeginPage", false);
			wsRequest.setNCAMPO_PAG("");
		} 





		authBean.getViaHeader().setCodServico("RA679");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA679Request", wsRequest);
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




	private void chamaAS400(HttpSession session, RA679RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_679 ws = new RAWebServices_679();
		List<RA679Occurs> listaBal = new ArrayList<RA679Occurs>();
		RA679Response wsResponse;
		String campoPaginacao;
		do{
			logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			wsResponse = ws.RA679_IndicadoresRacios(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
			authBean.setViaHeader(wsResponse.getRA679RequestHeader().getViaHeader());
			listaBal.addAll(wsResponse.getRA679ListOccurs());
			logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
			if(wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK") || wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("FC")){
				int lastIndex = wsResponse.getRA679ListOccurs().size() - 1;
				campoPaginacao = wsResponse.getRA679ListOccurs().get(lastIndex).getNCAMPO();
				wsRequest.setNCAMPO_PAG(campoPaginacao);
			}
		}while (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK"));
		wsResponse.setRA679ListOccurs(listaBal);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA679RequestHeader().getViaHeader());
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

		}
		else if(errorCode.equalsIgnoreCase("VI9837") ){
			authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
		}
		
		else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA679Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}



}
