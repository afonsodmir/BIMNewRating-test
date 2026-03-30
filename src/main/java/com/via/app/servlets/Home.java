package com.via.app.servlets;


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

@WebServlet("/RA0000")
public class Home extends HttpServlet {



	

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = Home.class.getSimpleName();

	public Home() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				HttpSession session = request.getSession();
				Sessao authBean = (Sessao)session.getAttribute("Login");
		uuid = authBean.getUuid();

		logger.trace("{}  [{}]doGet Start",uuid,CLASS_NAME);

		session.removeAttribute("voltaPaginaAnterior");

		response.sendRedirect("./pages/Home.jsp");


		logger.trace("{}  [{}]doGet End",uuid,CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session = request.getSession();
		Sessao authBean = (Sessao)session.getAttribute("Login");
		authBean.setUuid(UUID.randomUUID().toString());

		uuid = authBean.getUuid();

		logger.trace("{}  [{}]doPost Start",uuid,CLASS_NAME);
		response.sendRedirect("Home.jsp");
		logger.trace("{}  [{}]doPost End",uuid,CLASS_NAME);
	}


}
