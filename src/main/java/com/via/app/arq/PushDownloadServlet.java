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

@WebServlet("/PushDownload")
public class PushDownloadServlet extends HttpServlet {


	
	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	private static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = PushDownloadServlet.class.getSimpleName();

	String localFullName;

	public PushDownloadServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				HttpSession session = request.getSession();
				Sessao authBean = (Sessao)session.getAttribute("Login");					
		uuid = authBean.getUuid();

		logger.trace( "{}  [{}]doGet Start", uuid, CLASS_NAME);

		if (session.getAttribute("DownloadFile") != null) {

			localFullName = (String) session.getAttribute("DownloadFile");
			File downloadFile = new File(localFullName);
			if (downloadFile.exists()) {
				FileInputStream inStream = new FileInputStream(downloadFile);

				ServletContext context = getServletContext();

				String mimeType = context.getMimeType(localFullName);
				if (mimeType == null) {
					mimeType = "application/octet-stream";
				}
				logger.debug( "{}  [{}]MIME type: {} ",  uuid, CLASS_NAME, mimeType);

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
				session.removeAttribute("DownloadFile");
				Files.delete(downloadFile.toPath());

			} else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
			logger.trace( "{}  [{}]doGet End" ,uuid, CLASS_NAME);

			}

		} else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
		}

		logger.trace( "{}  [{}]doGet End" ,uuid, CLASS_NAME);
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

		logger.trace( "{}  [{}]doPost End", uuid, CLASS_NAME);
	}


}
