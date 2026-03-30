package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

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
import com.via.app.arq.UploadServlet;
import com.via.app.errors.ARCK0001;
import com.via.app.modulos.ComentariosAnexos;
import com.via.app.modulos.Digita;
import com.via.app.ws.RAWebServices_402;
import com.via.app.ws.message.requests.RA402Request;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA111Response;
import com.via.app.ws.message.responses.RA189Response;
import com.via.app.ws.message.responses.RA402Response;

@WebServlet("/RA4020")
public class RA4020_SubmeterGrauRisco extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA4020_SubmeterGrauRisco.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	Digita callDigita;
	public RA4020_SubmeterGrauRisco() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
		boolean pedidoDados = true;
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
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "402", "");
		boolean success = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");

		if (!success) {
			logger.trace("{}  [{}] Utilizador nao tem acesso...", uuid, CLASS_NAME);
			authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
			authBean.setErroCode(wsResponse.getErrorheader().getERRCODE().trim());
			if ((wsResponse.getErrorheader().getDESCERR()).trim().isEmpty()) {
				authBean.setMsgErro(ARCK0001.SEM_MSG_ERROR);
			} else {
				authBean.setMsgErro((wsResponse.getErrorheader().getDESCERR()).trim());
			}
			session.setAttribute("Login", authBean);
			logger.trace("{}  [{}] Fim Valida se tem acesso a pagina , encaminhar para pagina de erro...", uuid,
					CLASS_NAME);
			try {
				if (paramStr.contains("FASTPATH=S")) {
					response.sendRedirect("pages/" + request.getParameter("ORIGEM") + ".jsp");
				} else {
					response.sendRedirect("pages/RA0001_ErrorLogin.jsp");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina

		CleanValues(request);

		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "402");
		session.setAttribute("RA109Response", wResponse);

		
		RA402Request wsRequest = isValideInput(request,paramStr, true);

		try {

			response.sendRedirect("./pages/RA4020_SubmeterGrauRisco.jsp");
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.trace("{}  [{}]doGet End", uuid, CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				boolean pedidoDados = false;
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "402", "");
		boolean success = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");

		if (!success) {
			logger.trace("{}  [{}] Utilizador nao tem acesso...", uuid, CLASS_NAME);
			authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
			authBean.setErroCode(wsResponse.getErrorheader().getERRCODE().trim());
			authBean.setMsgErro((wsResponse.getErrorheader().getDESCERR()).trim());

			if ((wsResponse.getErrorheader().getDESCERR()).trim().isEmpty()) {
				authBean.setMsgErro(ARCK0001.SEM_MSG_ERROR);
			} else {
				authBean.setMsgErro((wsResponse.getErrorheader().getDESCERR()).trim());
			}
			logger.trace("{}  [{}] Fim Valida se tem acesso a pagina , encaminhar para pagina de erro...", uuid,
					CLASS_NAME);
			try {
				response.sendRedirect("pages/RA0001_ErrorLogin.jsp");
			} catch (Exception e) {
				e.printStackTrace();
			}
			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "402");
		request.getSession().setAttribute("RA109Response", wResponse);

		RA402Request wsRequest;
		initVars(request);
		
		ComentariosAnexos criarComentario = new ComentariosAnexos();

		if(isOk){
			isOk = criarComentario.CriarComentario(request); 
			if(isOk){
				wsRequest = isValideInput(request,"", false);
				chamaAS400(request.getSession(),wsRequest);
				request.getSession().setAttribute("RA160Response", criarComentario.getwResponseComentario());
				if (Boolean.FALSE.equals(isOk)){
					boolean Ok = criarComentario.ApagaComentario(request);
						if (Boolean.FALSE.equals(Ok))
							authBean.setMsgErro(criarComentario.getMsgErro());					
				}
			}
			}
			else{
				authBean.setMsgErro(criarComentario.getMsgErro());
				request.getSession().setAttribute("Login", authBean);
			}
		



		try {

			if(isOk){
				response.sendRedirect("./RA1030");
			}
			else{
				response.sendRedirect("./pages/RA4020_SubmeterGrauRisco.jsp");
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void CleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA402Request");
		session.removeAttribute("RA402Response");
	}

	private RA402Request isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		RA402Request wsRequest = new RA402Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setIDGR(request.getParameter("IDGR"));
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		if (fastPath) {
			if (paramStr != null && paramStr.contains("FASTPATH=S") && paramStr.contains("ORIGEM=Especial")) {
				wsRequest.setCIF(request.getParameter("CLI-CIF"));
				session.setAttribute("cli-cif", request.getParameter("CLI-CIF"));
				session.setAttribute("cli-name", Sessao.decode(request.getParameter("CLI-NOME")));
				session.setAttribute("IDGR", request.getParameter("IDGR"));
				wsRequest.setIDGR(request.getParameter("IDGR")  == null ? "" : request.getParameter("IDGR"));
				wsRequest.setCAE(request.getParameter("CAE")  == null ? "" : request.getParameter("CAE"));
				wsRequest.setSECTOR(request.getParameter("SECTOR")  == null ? "" : request.getParameter("SECTOR"));
				wsRequest.setSEGMENTO(request.getParameter("SEGMENTO")  == null ? "" : request.getParameter("SEGMENTO"));
				wsRequest.setSEQ(request.getParameter("SEQ") == null ? "" : request.getParameter("SEQ"));
				wsRequest.setGRREVISTO(request.getParameter("GRREVISTO") == null ? "" : request.getParameter("GRREVISTO") );
			}
			else if (paramStr != null && paramStr.contains("FASTPATH=S") ) {
				wsRequest.setIDGR(request.getParameter("IDGR")  == null ? "" : request.getParameter("IDGR"));
				wsRequest.setCAE(request.getParameter("CAE")  == null ? "" : request.getParameter("CAE"));
				wsRequest.setSECTOR(request.getParameter("SECTOR")  == null ? "" : request.getParameter("SECTOR"));
				wsRequest.setSEGMENTO(request.getParameter("SEGMENTO")  == null ? "" : request.getParameter("SEGMENTO"));
				wsRequest.setSEQ(request.getParameter("SEQ") == null ? "" : request.getParameter("SEQ"));
				wsRequest.setGRREVISTO(request.getParameter("GRREVISTO") == null ? "" : request.getParameter("GRREVISTO") );
			}
			else{
			wsRequest.setCIF(request.getParameter("valor1"));
			wsRequest.setIDGR(request.getParameter("valor2")  == null ? "" : request.getParameter("valor2"));
			wsRequest.setCAE(request.getParameter("valor5")  == null ? "" : request.getParameter("valor5"));
			wsRequest.setSECTOR(request.getParameter("valor6")  == null ? "" : request.getParameter("valor6"));
			wsRequest.setSEGMENTO(request.getParameter("valor4")  == null ? "" : request.getParameter("valor4"));
			wsRequest.setSEQ(request.getParameter("valor3") == null ? "" : request.getParameter("valor3"));
			wsRequest.setGRREVISTO(request.getParameter("valor7") == null ? "" : request.getParameter("valor7") );
			}
		} 
		else {
			wsRequest.setIDGR(request.getParameter("IDGR")  == null ? "" : request.getParameter("IDGR"));
			wsRequest.setCAE(request.getParameter("CAE")  == null ? "" : request.getParameter("CAE"));
			wsRequest.setSECTOR(request.getParameter("SECTOR")  == null ? "" : request.getParameter("SECTOR"));
			wsRequest.setSEGMENTO(request.getParameter("SEGMENTO")  == null ? "" : request.getParameter("SEGMENTO"));
			wsRequest.setSEQ(request.getParameter("SEQ") == null ? "" : request.getParameter("SEQ"));
			wsRequest.setGRREVISTO(request.getParameter("GRREVISTO") == null ? "" : request.getParameter("GRREVISTO") );
			}

		authBean.getViaHeader().setCodServico("RA402");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA402Request", wsRequest);
		return wsRequest;
	}

	private void initVars(HttpServletRequest request) {
		logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
		isOk = true;
		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);
		callDigita = new Digita();
		logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);

	}

	private RA402Response chamaAS400(HttpSession session, RA402Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_402 ws = new RAWebServices_402();
		RA402Response wsResponse;
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			wsResponse = ws.RA402_SubmeterAprovação(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA402Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA402Request().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011") ) {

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
			session.setAttribute("RA402Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
		return wsResponse;
	}

}
