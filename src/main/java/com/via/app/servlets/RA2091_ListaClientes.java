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

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.ws.RAWebServices_209;
import com.via.app.ws.message.requests.RA209RequestHeader;
import com.via.app.ws.message.responses.RA209Occurs;
import com.via.app.ws.message.responses.RA209Response;

import via.webservice.params.LoadParameters;

@WebServlet("/RA2091")
public class RA2091_ListaClientes extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA2091_ListaClientes.class.getSimpleName();
	private String coreSys = "";
	private  String paramsLocation = "";
	boolean isOk = true;

	public RA2091_ListaClientes() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				//valida sessao java
				var authBean = (Sessao) request.getSession().getAttribute("Login");
				if (authBean == null) {
					response.sendRedirect("./RA1010");
					return;
				}
		
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				//valida sessao java
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		if (authBean == null) {
			response.sendRedirect("./RA1010");
			return;
		}

		authBean.setUuid(UUID.randomUUID().toString());

		uuid = authBean.getUuid();

		logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);
		RA209RequestHeader wsRequest = isValideInput(request);
		initVars(request);
		chamaAS400(request.getSession(false), wsRequest);
		try {
			response.sendRedirect("./pages/RA2090_PesquisaClientes.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private RA209RequestHeader isValideInput(HttpServletRequest request) {
		// Formata campos para o copy
		isOk = true;
		RA209RequestHeader wsRequest = new RA209RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");

		if (request.getParameter("input_next_page_RA209_Listacliente") != null
				&& !request.getParameter("input_next_page_RA209_Listacliente").isEmpty()) {
			RA209Response occuResponse = (RA209Response) session.getAttribute("RA209Response");
			session.setAttribute("RA209BeginPage", true);
			Stream<RA209Occurs> stream = occuResponse.getRA209ListOccurs().stream();
			RA209Occurs nextPage = stream.reduce((first, second) -> second).orElse(null);
			wsRequest = (RA209RequestHeader) session.getAttribute("RA209RequestHeader");
			wsRequest.setCIF_PAG(nextPage.getCIF());

		} else if (request.getParameter("input_first_page_RA209_Listacliente") != null
				&& !request.getParameter("input_first_page_RA209_Listacliente").isEmpty()) {
			wsRequest = (RA209RequestHeader) session.getAttribute("RA209RequestHeader");
			// Limpar campos paginaçao
			session.setAttribute("RA209BeginPage", false);
			wsRequest.setCIF_PAG("");
		} else {

		}

		authBean.getViaHeader().setCodServico("RA209");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA209RequestHeader", wsRequest);
		return wsRequest;
	}

	private void initVars(HttpServletRequest request) {

		logger.trace("{}  [{}]initVars Start", uuid, CLASS_NAME);

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}] paramsLocation: {} ", uuid, CLASS_NAME, paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug("{}  [{}]coreSys: {} ", uuid, CLASS_NAME, coreSys);

		logger.trace("{}  [{}]initVars End", uuid, CLASS_NAME);
	}

	private void chamaAS400(HttpSession session, RA209RequestHeader wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_209 ws = new RAWebServices_209();
		RA209Response wsResponse = ws.RA209_ListaClientes(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA209RequestHeader().getViaHeader());
		//Campos In e Out 
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA209RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);

		
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA209NextPage", false);

		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA209NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok")) {
			session.setAttribute("RA209NextPage", true);
		} else {
			session.setAttribute("RA209BeginPage", false);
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
			session.setAttribute("RA209Response", wsResponse);
		}

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
