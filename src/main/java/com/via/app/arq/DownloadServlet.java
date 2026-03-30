package com.via.app.arq;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.util.LinkedHashMap;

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

import com.via.app.arq.Sessao;

import via.webservice.params.LoadParameters;

@WebServlet("/Download")
public class DownloadServlet extends HttpServlet {

	private String coreSys = "";
	private String paramsLocation = "";

	
	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = DownloadServlet.class.getSimpleName();
	private LinkedHashMap<String, String> digitaParams;

	String processo;
	String filename;
	String localFullName;

	public DownloadServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				HttpSession session = request.getSession();
				Sessao authBean = (Sessao)session.getAttribute("Login");					
		String uuid = authBean.getUuid();

		logger.trace(uuid + "{}  [{}]doGet Start");

		if (request.getParameterMap().size() == 2 && request.getParameterMap().containsKey("processo")
				&& request.getParameterMap().containsKey("filename")) {

			// Os valores passam no url como parametros
			processo = request.getParameter("processo").toString();
			filename = request.getParameter("filename").toString();

			logger.debug(uuid + "{}  [{}]Processo: " + processo);
			logger.debug(uuid + "{}  [{}]Filename: " + filename);

			initVars(request);
			localFullName = localFullName + File.separator + filename;

			transferenciaFTP(request);

			File downloadFile = new File(localFullName);
			if (downloadFile.exists()) {
				FileInputStream inStream = new FileInputStream(downloadFile);

				ServletContext context = getServletContext();

				String mimeType = context.getMimeType(localFullName);
				if (mimeType == null) {
					mimeType = "application/octet-stream";
				}
				logger.debug(uuid + "{}  [{}]MIME type: " + mimeType);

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
				
				Files.delete(downloadFile.toPath());

			} else {
				response.sendRedirect("./pages/ClientDetail.jsp");
			}

		} else {
			authBean.setMsgErro("Não existe ficheiro para descarregar");
			response.sendRedirect("./pages/ClientDetail.jsp");
		}

		logger.trace(uuid + "{}  [{}]doGet End");
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				HttpSession session = request.getSession();
				Sessao authBean = (Sessao)session.getAttribute("Login");	
		String uuid = authBean.getUuid();

		logger.trace(uuid + "{}  [{}]doPost Start");

		HttpSession sessao = request.getSession(false);
		if (sessao == null || !authBean.isAuthenticated()) {
			response.sendRedirect("./");
		}

		response.sendRedirect("./pages/ClientDetail.jsp");

		logger.trace(uuid + "{}  [{}]doPost End");
	}

	private void initVars(HttpServletRequest request) {

		logger.trace(uuid + "{}  [{}]initVars Start");

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug(uuid + "{}  [{}]paramsLocation: " + paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug(uuid + "{}  [{}]coreSys: " + coreSys);

		digitaParams = LoadParameters.loadParams(paramsLocation + File.separator + "digitaParams.xml", uuid);

		localFullName = digitaParams.get("localPath");

		logger.trace(uuid + "{}  [{}]initVars End");
	}

	private void transferenciaFTP(HttpServletRequest request) {
		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");	
		logger.debug(uuid + "{}  [{}]transferenciaFTP start");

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
		if (wsFTP.connect(username, password, serverIP,port)) {
			String remoteDest = digitaParams.get("remotePath");

			if (wsFTP.changeDirectory(remoteDest, processo, true)) {
				remoteDest = remoteDest + File.separator + processo + File.separator + filename;

				if (!wsFTP.download(localFullName, remoteDest)) {
					authBean.setMsgErro("Erro ao descarregar o ficheiro");
				}
			}

			wsFTP.disconnect();
		}
	}
}
