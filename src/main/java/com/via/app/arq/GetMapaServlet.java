package com.via.app.arq;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;

import jakarta.inject.Inject;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.servlets.RA1020_Acessos;
import com.via.app.ws.RAWebServices_903;
import com.via.app.ws.RAWebServices_919;
import com.via.app.ws.message.requests.RA903Request;
import com.via.app.ws.message.requests.RA919RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA903Response;
import com.via.app.ws.message.responses.RA919Response;

import coreSys.CoreSys;
import via.webservice.params.LoadParameters;

@WebServlet("/GetMapa")
public class GetMapaServlet extends HttpServlet {

	private String coreSys = "";
	private String paramsLocation = "";

	
	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = GetMapaServlet.class.getSimpleName();

	String processo;
	String filename;
	String centralFullName;
	String localFullName;
	boolean isOk = true;

	public GetMapaServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException  {
		HttpSession session = request.getSession();

		Sessao authBean = (Sessao)session.getAttribute("Login");		
				if (authBean == null) {
					response.sendRedirect("./RA1010");
					return;
				}
		
		String uuid = authBean.getUuid();
		isOk = true;
		RA102Response wsResponse = null;
		logger.trace( "{}  [{}]doGet Start", uuid, CLASS_NAME);

		if (request.getParameterMap().size() == 2 && request.getParameterMap().containsKey("processo") && request.getParameterMap().containsKey("filename")) {
					// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		wsResponse = RA1020_Acessos.validaAcessos(request, "903", "");
		
			// Os valores passam no url como parametros
			processo = request.getParameter("processo").toString();
			logger.debug( "{}  [{}]processo: {}  " , uuid, CLASS_NAME, processo);

			filename = request.getParameter("filename").toString();
			logger.debug( "{}  [{}]Filename: {}" , uuid, CLASS_NAME, filename);
		} else {
			isOk = false;
		}

		initVars(request);

		if (Boolean.TRUE.equals(isOk) ) {
			transferenciaFTP();
		}
		File downloadFile = new File(localFullName);

		if (Boolean.TRUE.equals(isOk)  && downloadFile.exists()) {
			chamaCentral(request, response);
		}



		if (Boolean.TRUE.equals(isOk)  && downloadFile.exists()) {
			AtualizaLista(request ,wsResponse);
		}

		if (Boolean.TRUE.equals(isOk)  && downloadFile.exists()) {
		/* 
		try (FileInputStream inStream = new FileInputStream(downloadFile);
			OutputStream outStream = response.getOutputStream()) {
			
			ServletContext context = getServletContext();
			String mimeType = context.getMimeType(downloadFile.getAbsolutePath());
			
			if (mimeType == null) {
				mimeType = "text/csv";
				logger.debug("{}  [{}] MIME type definido como: {}", uuid, CLASS_NAME, mimeType);
			}
			
			response.setContentType(mimeType);
			response.setContentLength((int) downloadFile.length());
			
			String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader("Content-Disposition", headerValue);
			
			byte[] buffer = new byte[4096];
			int bytesRead;
			
			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}
			
			outStream.flush();
		}*/
		session.setAttribute("DownloadFile", localFullName);
		}
		try {
				if (Boolean.TRUE.equals(isOk) ) {
					response.sendRedirect(request.getHeader("referer"));
				} else {
					authBean.setMsgErro("Não existe ficheiro para descarregar");
					response.sendRedirect(request.getHeader("referer"));
				}
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.trace( "{}  [{}]doGet End", uuid, CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		logger.trace(uuid + "{}  [{}]doPost Start");

		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");	
		String uuid = authBean.getUuid();

		HttpSession sessao = request.getSession(false);
		if (sessao == null || !authBean.isAuthenticated()) {
			response.sendRedirect("./");
		}

		response.sendRedirect(request.getHeader("referer"));
		
		initVars(request);

		logger.trace(uuid + "{}  [{}]doPost End");
	}

	private void initVars(HttpServletRequest request) {

		logger.trace( "{}  [{}]initVars Start", uuid, CLASS_NAME);

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug( "{}  [{}]paramsLocation: " , uuid, CLASS_NAME, paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug( "{}  [{}]coreSys: " , uuid, CLASS_NAME, coreSys);

		centralFullName = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("MapasOrigem"); 
		logger.debug( "{}  [{}] Origem: {}" , uuid, CLASS_NAME, centralFullName);
		
		localFullName = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("MapasDestino");
		logger.debug("{}  [{}] Destino: {} " , uuid, CLASS_NAME, localFullName);
		
		logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);
	}

	private void transferenciaFTP() throws IOException{

		logger.debug( "{}  [{}]transferenciaFTP start", uuid, CLASS_NAME);

		CoreSys cs = new CoreSys(paramsLocation, uuid);
		
		localFullName = localFullName + File.separator + filename;
			
		isOk = cs.GetSftp(filename, centralFullName, localFullName, true, false);

		
		logger.debug( "{}  [{}]transferenciaFTP END", uuid, CLASS_NAME);
	}
	
	private void chamaCentral(HttpServletRequest request, HttpServletResponse response) throws IOException {
		
		logger.debug( "{}  [{}] chamaCentral start" ,uuid, CLASS_NAME);

		RA903Request wsRequest = new RA903Request();
		Sessao authBean = (Sessao) request.getSession().getAttribute("Login");
		wsRequest.setCUSERID(authBean.getViaHeader().getLogin());
		wsRequest.setIDPEDIDO(processo);
		authBean.getViaHeader().setCodServico("RA903");
		authBean.setUuid(uuid);
		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());
		logger.debug( "{}  [{}]Request : {}" , uuid, CLASS_NAME, wsRequest);

		
		RAWebServices_903 ws = new RAWebServices_903();
		RA903Response wsResponse = ws.RA903_DownloadMapa(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);


		logger.debug(uuid + "{}  [{}]VIAHeader: {}" , uuid, CLASS_NAME, wsResponse.getRA903Request().getViaHeader());
		logger.debug(uuid + "{}  [{}]Response : {}",  uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok");
		logger.debug(uuid + "{}  [{}] isOk: {}" , uuid, CLASS_NAME, isOk);

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20") || errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug(uuid + "{}  [{}]msgErro: {}" , uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			response.sendRedirect("./");

		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug(uuid + "{}  [{}]msgErro: {}" , uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);

			logger.debug(uuid + "{}  [{}]Response :  {}"  , uuid, CLASS_NAME, wsResponse.getRA903Output());
		}

		logger.debug(  "{}  [{}] chamaCentral End", uuid, CLASS_NAME);	
	}
	
		private void AtualizaLista(HttpServletRequest request,RA102Response wsResponse102) {

		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);

		RA919RequestHeader wsRequest = new RA919RequestHeader();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");

		wsRequest.setIDPEDIDO_PAG(wsResponse102.getRA102Output().getCHVREDIR01()  != null  ? wsResponse102.getRA102Output().getCHVREDIR01() : "");
		wsRequest.setDESCMAPA(wsResponse102.getRA102Output().getCHVREDIR05()  != null  ? wsResponse102.getRA102Output().getCHVREDIR05() : "" );
		wsRequest.setDTFIM(wsResponse102.getRA102Output().getCHVREDIR03()  != null  ? wsResponse102.getRA102Output().getCHVREDIR03() : "");
		wsRequest.setDTINICIO( wsResponse102.getRA102Output().getCHVREDIR02()   != null  ? wsResponse102.getRA102Output().getCHVREDIR02() : "");
		wsRequest.setIDMAPA(wsResponse102.getRA102Output().getCHVREDIR04()   != null  ? wsResponse102.getRA102Output().getCHVREDIR04() : "");
		authBean.getViaHeader().setCodServico("RA919");
		authBean.setUuid(uuid);
		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		RAWebServices_919 ws = new RAWebServices_919();
		RA919Response wsResponse = ws.RA919_ListaResultadosMapas(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA919RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA919RequestHeader().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA919NextPage", false);

		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA919NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok")) {
			session.setAttribute("RA919NextPage", true);
		} else {
			session.setAttribute("RA919BeginPage", false);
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
			session.setAttribute("RA919Response", wsResponse);
		}


		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}
}
