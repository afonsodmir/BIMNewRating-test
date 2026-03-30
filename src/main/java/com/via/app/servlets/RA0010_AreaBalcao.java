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
import com.via.app.ws.RAWebServices_509;
import com.via.app.ws.message.requests.RA259RequestHeader;
import com.via.app.ws.message.requests.RA509RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA509Occurs;
import com.via.app.ws.message.responses.RA509Response;

@WebServlet("/RA0010")
public class RA0010_AreaBalcao extends HttpServlet {



	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA0010_AreaBalcao.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA0010_AreaBalcao() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				HttpSession session = request.getSession();
		// incio valida sessao java
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		uuid = authBean.getUuid();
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
	
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "010", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "010");
		session.setAttribute("RA109Response", wResponse);


		//Volta a pagina
		try {
				response.sendRedirect("./pages/RA0010_AreaBalcao.jsp");

		} catch (Exception e) {
			e.printStackTrace();
		}




		logger.trace("{}  [{}]doGet End",uuid,CLASS_NAME);
	}
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");
		authBean.setUuid(UUID.randomUUID().toString());

		uuid = authBean.getUuid();

		logger.trace("{}  [{}]doPost Start",uuid,CLASS_NAME);
		session.setAttribute("cli-cif", request.getParameter("CLI-CIF"));
		initVars(request);
		RA509RequestHeader wsRequest = isValideInput(request);
		chamaAS400( session,  wsRequest);
		if(isOk)
			response.sendRedirect("./RA5090?FASTPATH=S");
		else
			response.sendRedirect("./pages/RA0010_AreaBalcao.jsp");


		logger.trace("{}  [{}]doPost End",uuid,CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("cli-cif");
		session.removeAttribute("cli-name");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}


	
	private RA509RequestHeader isValideInput(HttpServletRequest request) {
		// Formata campos para o copy
		isOk = true;
		RA509RequestHeader wsRequest = new RA509RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
	
		authBean.getViaHeader().setCodServico("RA509");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA509RequestHeader", wsRequest);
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

	private void chamaAS400(HttpSession session, RA509RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_509 ws = new RAWebServices_509();
		RA509Response wsResponse = ws.RA509_ListaExercPend(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA509RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA509RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA509NextPage", false);

		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA509NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok")) {
			session.setAttribute("RA509NextPage", true);
		} else {
			session.setAttribute("RA509BeginPage", false);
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
			session.setAttribute("RA509Response", wsResponse);
			if(wsResponse != null)
			session.setAttribute("cli-name", wsResponse.getRA509Output().getNOME());
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}


}
