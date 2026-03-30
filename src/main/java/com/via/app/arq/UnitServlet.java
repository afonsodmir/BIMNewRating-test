package com.via.app.arq;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.via.app.arq.Sessao;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@WebServlet("/Unit")
public class UnitServlet extends HttpServlet {

	private String uuid = "";
	private String servletToCall = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = UnitServlet.class.getSimpleName();

	public UnitServlet() {
		super();
	}

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		logger.trace("{}  [{}] doGet Start", uuid, CLASS_NAME);
		HttpSession session = request.getSession(true);
		session.invalidate();
		request.getSession(true);
		try {
			response.sendRedirect("./RA1010");
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}] doGet End", uuid, CLASS_NAME);
	}
}
