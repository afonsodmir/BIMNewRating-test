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

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.arq.Sessao;


import via.webservice.params.LoadParameters;

@WebServlet("/Acessos")
public class Acessos extends HttpServlet {


	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = Acessos.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";

	public Acessos() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");
		authBean.setUuid(UUID.randomUUID().toString());

		uuid = authBean.getUuid();

		logger.trace("{}  [{}]doGet Start",uuid,CLASS_NAME);
		if(isValideInput(request)) {
			initVars(request);
			chamaAS400(request,response);
		}
		logger.trace("{}  [{}]doGet End",uuid,CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");
		authBean.setUuid(UUID.randomUUID().toString());

		uuid = authBean.getUuid();

		logger.trace( "{}  [{}] doPost Start",uuid,CLASS_NAME);
		if(isValideInput(request)) {
			initVars(request);
			chamaAS400(request,response);
		}
		response.sendRedirect("./pages/Home.jsp");
		logger.trace("{}  [{}] doPost End",uuid,CLASS_NAME);
	}



	private boolean isValideInput(HttpServletRequest request) {
		boolean isOK = true;


		return isOK;
	}

	private void initVars(HttpServletRequest request) {

		logger.trace("{}  [{}]initVars Start",uuid,CLASS_NAME);

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}]paramsLocation: {} " ,uuid,CLASS_NAME, paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug("{}  [{}]coreSys: {} " ,uuid,CLASS_NAME, coreSys);

		logger.trace("{}  [{}]initVars End",uuid,CLASS_NAME);
	}
	
	
	private void chamaAS400(HttpServletRequest request,HttpServletResponse response) throws IOException {
		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");
		String origem = null;
		String destino = null;
		String origemDados;
		String id = null;
		
		logger.trace("{}  [{}] chamaAS400 Start",uuid,CLASS_NAME);
		
		if (request.getParameter("Origem") != null && !(request.getParameter("Origem").equals("null"))) {
			origem = request.getParameter("Origem");
		}
		if (request.getParameter("Destino") != null && !(request.getParameter("Destino").equals("null"))) {
			destino = request.getParameter("Destino");
		}

		if (request.getParameter("Id") != null && !(request.getParameter("Id").equals("null"))) {
			id = request.getParameter("Id");
		}
		
		if (request.getParameter("OrigemDados") != null && !(request.getParameter("OrigemDados").equals("null"))) {
			origemDados = request.getParameter("OrigemDados");
		}
		
		logger.trace("{}  [{}] Id  = {} ",uuid,CLASS_NAME, id);	
		
		if(id != null && !id.trim().contentEquals("3")) {
			response.sendRedirect(destino);
		}
		else {
			String msgErro = ("Não tem permissão para aceder este registo");
			logger.debug( "{}  [{}]msgErro:  {} " ,uuid,CLASS_NAME, msgErro);
			authBean.setMsgErro(msgErro);
			response.sendRedirect("./pages/"+origem+".jsp");
		}
		logger.trace("{}  [{}]chamaAS400 End",uuid,CLASS_NAME);	
	}
}
