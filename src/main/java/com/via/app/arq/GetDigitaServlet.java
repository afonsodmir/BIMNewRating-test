package com.via.app.arq;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.LinkedHashMap;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.arq.Sessao;

import via.webservice.params.LoadParameters;

@WebServlet("/GetDigita")
public class GetDigitaServlet extends HttpServlet {

	private String coreSys = "";
	private String paramsLocation = "";


	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = GetDigitaServlet.class.getSimpleName();
	private LinkedHashMap<String, String> digitaParams;

	String processo;
	String filename;
	String localFullName;
	boolean isOk = true;

	public GetDigitaServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				HttpSession session = request.getSession();
				Sessao authBean = (Sessao)session.getAttribute("Login");
		String uuid = authBean.getUuid();
		isOk = true;
		logger.trace("{}  [{}]doGet Start",uuid ,CLASS_NAME);

		if (request.getParameterMap().size() == 2 && request.getParameterMap().containsKey("processo")
				&& request.getParameterMap().containsKey("filename")) {

			// Os valores passam no url como parametros
			processo = request.getParameter("processo").toString();
			filename = Sessao.decode(request.getParameter("filename").toString());

			logger.debug("{}  [{}] Processo: {}",uuid ,CLASS_NAME, processo );
			logger.debug("{}  [{}] Filename: {}",uuid ,CLASS_NAME, filename );
		} else {
			isOk = false;
		}
		
		initVars(request);

		if (Boolean.TRUE.equals(isOk) ) {
			localFullName = localFullName + File.separator + filename;

			isOk = transferenciaFTP();
		}
		
		File downloadFile = new File(localFullName);
		if (isOk && downloadFile.exists()) {
			FileInputStream inStream = new FileInputStream(downloadFile);

			ServletContext context = getServletContext();

			String mimeType = context.getMimeType(localFullName);
			if (mimeType == null) {
				mimeType = "application/octet-stream";
			}
			logger.debug( "{}  [{}]MIME type: {}",uuid ,CLASS_NAME, mimeType );

			response.setContentType(mimeType);
			response.setContentLength((int) downloadFile.length());

			String headerKey = "Content-Disposition";
			String headerValue = String.format("attachment; filename=\"%s\"", downloadFile.getName());
			response.setHeader(headerKey, headerValue);

			OutputStream outStream = response.getOutputStream();

			byte[] buffer = new byte[4096];
			int bytesRead = -1;

			while ((bytesRead = inStream.read(buffer)) != -1) {
				outStream.write(buffer, 0, bytesRead);
			}

			inStream.close();
			outStream.close();
		}
		
		if (Boolean.TRUE.equals(isOk) ) {
			Files.delete(downloadFile.toPath());
		} else {
			authBean.setMsgErro("Não existe ficheiro para descarregar");
			response.sendRedirect(request.getHeader("referer"));
		}

		logger.trace(uuid ,CLASS_NAME, "{}  [{}]doGet End");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				HttpSession session = request.getSession();
				Sessao authBean = (Sessao)session.getAttribute("Login");
		String uuid = authBean.getUuid();

		logger.trace( "{}  [{}]doPost Start",uuid,CLASS_NAME);

		HttpSession sessao = request.getSession(false);
		if (sessao == null || !authBean.isAuthenticated()) {
			response.sendRedirect("./");
		}

		response.sendRedirect(request.getHeader("referer"));

		logger.trace("{}  [{}]doPost End",uuid,CLASS_NAME);
	}

	private void initVars(HttpServletRequest request) {

		logger.trace( "{}  [{}]initVars Start",uuid,CLASS_NAME);

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug( "{}  [{}]paramsLocation: {}",uuid,CLASS_NAME,paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug( "{}  [{}]coreSys: {}",uuid,CLASS_NAME,coreSys );

		digitaParams = LoadParameters.loadParams(paramsLocation + File.separator + "digitaParams.xml", uuid);

		localFullName = digitaParams.get("localPath");

		logger.trace("{}  [{}]initVars End",uuid,CLASS_NAME);
	}

	private boolean transferenciaFTP() {

		logger.debug("{}  [{}]transferenciaFTP start",uuid,CLASS_NAME);

		String serverIP = digitaParams.get("remoteHost");
		String username = digitaParams.get("remoteUser");
		String password = digitaParams.get("remotePass");
		int port =  21;

		logger.debug("{} [{}]  serverIP: {} ",uuid, CLASS_NAME, serverIP);
		logger.debug("{} [{}]  username: {} ",uuid, CLASS_NAME,username);
		logger.debug("{} [{}]  password: {} " ,uuid, CLASS_NAME, password);

		WsFTP wsFTP = new WsFTP();
		if(digitaParams.get("remotePort") != null && !digitaParams.get("remotePort").isEmpty()) {
			port = Integer.valueOf(digitaParams.get("remotePort"));
		}
		isOk = wsFTP.connect(username, password, serverIP,port); 
		
		if (Boolean.TRUE.equals(isOk) ) {
			String remoteDest = digitaParams.get("remotePath");

			isOk = wsFTP.changeDirectory(remoteDest, processo, true); 
	
			if (Boolean.TRUE.equals(isOk) ) {
				remoteDest = remoteDest + File.separator + processo + File.separator + filename;
				logger.debug("{} [{}]  remotePath: {} " ,uuid, CLASS_NAME, remoteDest);
				logger.debug("{} [{}]  localFullName: {} " ,uuid, CLASS_NAME, localFullName);
				isOk = wsFTP.download(localFullName, remoteDest); 
			}

			wsFTP.disconnect();
		}
		
		return isOk;
	}
}
