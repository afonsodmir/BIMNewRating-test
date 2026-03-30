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
import com.via.app.errors.ARCK0001;
import com.via.app.ws.RAWebServices_501;
import com.via.app.ws.message.requests.RA501Request;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA189Response;
import com.via.app.ws.message.responses.RA501Output;
import com.via.app.ws.message.responses.RA501Response;

@WebServlet("/RA5010")
public class RA5010_CriarExercicioFiscal extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA5010_CriarExercicioFiscal.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;

	public RA5010_CriarExercicioFiscal() {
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "501", "");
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

		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "501");
		session.setAttribute("RA109Response", wResponse);

		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			logger.trace("{}  [{}] FASTPATH Start", uuid, CLASS_NAME);
			RA501Request wsRequest = isValideInput(request,paramStr, true,pedidoDados);
			initVars(request);
			chamaAS400(request.getSession(false), wsRequest,pedidoDados);

		} else {

				try {
					RA189Response responselistbox = RA1890_ListBoxs.getListBox(request,"RA5011","","");
					request.getSession().setAttribute("RA5011Listbox", responselistbox);
					RA189Response responselistbox2 = RA1890_ListBoxs.getListBox(request,"RA5012","","");
					request.getSession().setAttribute("RA5012Listbox", responselistbox2);
					RA189Response responselistbox3 = RA1890_ListBoxs.getListBox(request,"RA5013","","");
					request.getSession().setAttribute("RA5013Listbox", responselistbox3);
					RA189Response responselistbox4 = RA1890_ListBoxs.getListBox(request,"RA5014","01","");
					request.getSession().setAttribute("RA5014Listbox", responselistbox4);
					//edidoDados = true;
					//RA501Request wsRequest = isValideInput(request, false,pedidoDados);
					//initVars(request);
					//chamaAS400(request.getSession(false), wsRequest,pedidoDados);
				} catch (Exception e) {
					e.printStackTrace();
			}
		}


		try {

			response.sendRedirect("./pages/RA5010_CriarExercicioFiscal.jsp");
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "501", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "501");
		request.getSession().setAttribute("RA109Response", wResponse);

		RA501Request wsRequest = isValideInput(request, "",false,pedidoDados);
		
		initVars(request);
		String Pagina = "";
		if(request.getParameter("AceitaCriarAss") != null  && !request.getParameter("AceitaCriarAss").isEmpty()){
			System.out.println("Aqui:" +request.getParameter("AceitaCriarAss"));
			logger.trace("{}  [{}] Executa sem pedido de dados (popup confirmação)", uuid, CLASS_NAME);
			chamaAS400(request.getSession(false), wsRequest,false);
			Pagina = "./RA1030";
		}
		else if(request.getParameter("btCriarAss") !=null && !request.getParameter("btCriarAss").isEmpty()){
			logger.trace("{}  [{}] Executa pedido de dados", uuid, CLASS_NAME);
			chamaAS400(request.getSession(false), wsRequest,true);
			Pagina = "./pages/RA5010_CriarExercicioFiscal.jsp";
			RA501Response wResponse501PedidoDados  = (RA501Response) request.getSession().getAttribute("RA501Response");
			if(isOk && wResponse501PedidoDados != null){
				if(!wResponse501PedidoDados.getRA501Output().getINDPOPUP().equalsIgnoreCase("S")){
					logger.trace("{}  [{}] Executa transação logo apos o pedido de dados...", uuid, CLASS_NAME);
					chamaAS400(request.getSession(false), wsRequest,false);
					Pagina = "./RA1030";
				}
				
			}
		}
		else{
			RA189Response responselistbox4 = RA1890_ListBoxs.getListBox(request,"RA5014",request.getParameter("C2COD"),"");
			request.getSession().setAttribute("RA5014Listbox", responselistbox4);
			RA501Response wsResponse501 = new RA501Response();
			wsResponse501.setRA501Output(new RA501Output());
			wsResponse501.getRA501Output().setANO(wsRequest.getANO());
			wsResponse501.getRA501Output().setMES(wsRequest.getMES());
			wsResponse501.getRA501Output().setTIPOEMPRESA(request.getParameter("C2COD"));
			request.getSession().setAttribute("RA501Response", wsResponse501);
			Pagina = "./pages/RA5010_CriarExercicioFiscal.jsp";
		}



		try {
			if(isOk){
				response.sendRedirect(Pagina);
			}
			else{
				response.sendRedirect("./pages/RA5010_CriarExercicioFiscal.jsp");
		}

		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void CleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA501Request");
		session.removeAttribute("RA501Response");
	}

	private RA501Request isValideInput(HttpServletRequest request,String paramStr, boolean fastPath, boolean pedidoDados) {
		// Formata campos para o copy
		isOk = true;
		RA501Request wsRequest = new RA501Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		
		wsRequest.setANO(request.getParameter("SELECT_ANO"));
		wsRequest.setMES(request.getParameter("SELECT_MES"));
		wsRequest.setPRIORIDADE(request.getParameter("SELECT_PRIO"));
		wsRequest.setTIPOEMPRESA(request.getParameter("SELECT_TIPOE"));

		authBean.getViaHeader().setCodServico("RA501");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA501Request", wsRequest);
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

	private void chamaAS400(HttpSession session, RA501Request wsRequest, boolean pedidoDados) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_501 ws = new RAWebServices_501();
		RA501Response wsResponse;
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		if(pedidoDados){
			 wsResponse = ws.RA5010_CriarExercFiscal(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		}else{
			 wsResponse = ws.RA501_CriarExercFiscal(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		}

		authBean.setViaHeader(wsResponse.getRA501Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA501Request().getViaHeader());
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
			session.setAttribute("RA501Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
