package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.xml.ws.BindingProvider;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.bim.login.ad.ArrayOfstring;
import com.bim.login.ad.IUsersServiceAD;
import com.bim.login.ad.Users;
import com.bim.login.ad.UsersServiceAD;
import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.arq.UserDataInfo;
import com.via.app.listners.StartupListner;
import com.via.app.ws.message.requests.RA101Request;
import com.via.app.ws.message.responses.RA101Response;
import com.via.app.ws.RAWebServices_101;

import via.webservice.params.LoadParameters;

/**
 * Servlet implementation class LoginADServlet
 * 
 * 2022-01-26 ODAFONSO
 * 
 * Falta implementar a logica de ir buscar o perfil ao Central
 * Neste momento o perfil deve estar martelado no jsp,podem confirmar no
 * Header.jsp
 * 
 * 2022-01-28 MatheusPeres
 * Implementado o metodo que vai ao central buscar a lista de perfis baseado no
 * xnuc
 * 
 * 
 */
@WebServlet("/RA1010")
public class RA1010_Login extends HttpServlet {
	private String coreSys = "";
	private String paramsLocation = "";

	private UserDataInfo userInformantion = new UserDataInfo();
	private String uuid = "";

	private static final long serialVersionUID = 1L;
	public static final String CLASS_NAME = RA1010_Login.class.getSimpleName();
	public static final Logger logger = LogManager.getLogger("BIMAppV2");
	private boolean isOk;

	/**
	 * @see HttpServlet#HttpServlet()
	 */
	public RA1010_Login() {
		super();
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		uuid = UUID.randomUUID().toString();
		initVars(request);
		String user = request.getRemoteUser().split("\\\\", 2)[1];
		userInformantion = new UserDataInfo();
		logger.debug("{}  [{}]  Windows User ->  {} ", uuid, CLASS_NAME, user);
		try {
			String activaAD = StartupListner.getLoginADParams().get("ADActivo");
			HttpSession session = request.getSession(false);
			if (activaAD.equalsIgnoreCase("S")) {

				hasValidAdLogin(user);

				if (userInformantion.isIlogin()) {
					session.setAttribute("isAuthenticated", true);
					session.setAttribute("userXnuc", userInformantion.getUserXnuc());
					session.setAttribute("userName", userInformantion.getUserName());
					session.setAttribute("email", userInformantion.getEmail());
					// PErfil AD
					session.setAttribute("GPERFILAD1", userInformantion.getgPerfilad1());
					session.setAttribute("GPERFILAD2", userInformantion.getgPerfilad2());
					session.setAttribute("GPERFILAD3", userInformantion.getgPerfilad3());
					session.setAttribute("GPERFILAD4", userInformantion.getgPerfilad4());
					session.setAttribute("GPERFILAD5", userInformantion.getgPerfilad5());
					session.setAttribute("GPERFILAD6", userInformantion.getgPerfilad6());
					session.setAttribute("GPERFILAD7", userInformantion.getgPerfilad7());
					session.setAttribute("GPERFILAD8", userInformantion.getgPerfilad8());
					session.setAttribute("GPERFILAD9", userInformantion.getgPerfilad9());
					session.setAttribute("GPERFILAD10", userInformantion.getgPerfilad10());
					session.setAttribute("GPERFILAD11", userInformantion.getgPerfilad11());
					session.setAttribute("GPERFILAD12", userInformantion.getgPerfilad12());
					session.setAttribute("GPERFILAD13", userInformantion.getgPerfilad13());
					session.setAttribute("GPERFILAD14", userInformantion.getgPerfilad14());
					session.setAttribute("GPERFILAD15", userInformantion.getgPerfilad15());
					session.setAttribute("GPERFILAD16", userInformantion.getgPerfilad16());
					session.setAttribute("GPERFILAD17", userInformantion.getgPerfilad17());
					session.setAttribute("GPERFILAD18", userInformantion.getgPerfilad18());
					session.setAttribute("GPERFILAD19", userInformantion.getgPerfilad19());
					session.setAttribute("GPERFILAD20", userInformantion.getgPerfilad20());
				//Vai forçar o perfil
				String strPerfils = StartupListner.getLoginADParams().get(user+"_Perfil");
				if(strPerfils != null && !strPerfils.isEmpty()){
				String[] myArray = strPerfils.split("\\|");
				int num = 1;
				for (String s : myArray) {
					session.setAttribute("GPERFILAD"+num, s);
					num++;
				}

				for (int i =num; i <= 20; i++) {
					session.setAttribute("GPERFILAD"+i, " ");
				}  
				}
				} else {
					isOk = false;
				}

			} else {
				if (user.length() > 10)
					user = user.substring(0, 10);
				session.setAttribute("isAuthenticated", true);
				session.setAttribute("userXnuc", user);
				session.setAttribute("userName", user);
				session.setAttribute("email", user + "Demo@via.com");
				String strPerfils = StartupListner.getLoginADParams().get(user+"_Perfil");
				if(strPerfils != null && !strPerfils.isEmpty()){
				String[] myArray = strPerfils.split("\\|");
				int num = 1;
				for (String s : myArray) {
					session.setAttribute("GPERFILAD"+num, s);
					num++;
				}

				for (int i =num; i <= 20; i++) {
					session.setAttribute("GPERFILAD"+i, " ");
				}  
				}
				else{
				session.setAttribute("GPERFILAD1", "YGAPRAT01");
				session.setAttribute("GPERFILAD2", "YGAPRAT02");
				session.setAttribute("GPERFILAD3", "YGAPRAT03");
				session.setAttribute("GPERFILAD4", "YGAPRAT04");
				session.setAttribute("GPERFILAD5", "YGAPRAT05");
				session.setAttribute("GPERFILAD6", "YGAPRAT06");
				session.setAttribute("GPERFILAD7", "YGAPRAT07");
				session.setAttribute("GPERFILAD8", "YGAPRAT08");
				session.setAttribute("GPERFILAD9", "YGAPRAT09");
				session.setAttribute("GPERFILAD10", " ");
				session.setAttribute("GPERFILAD11", " ");
				session.setAttribute("GPERFILAD12", " ");
				session.setAttribute("GPERFILAD13", " ");
				session.setAttribute("GPERFILAD14", " ");
				session.setAttribute("GPERFILAD15", " ");
				session.setAttribute("GPERFILAD16", " ");
				session.setAttribute("GPERFILAD17", " ");
				session.setAttribute("GPERFILAD18", " ");
				session.setAttribute("GPERFILAD19", " ");
				session.setAttribute("GPERFILAD20", " ");
				}
			}
			if (Boolean.TRUE.equals(isOk) ) {
				ListaPerfisLogin(request, response);
			}

		} catch (Exception e) {
			isOk = false;
			e.printStackTrace();
		}

		if (Boolean.TRUE.equals(isOk) ) {
			try {
				response.sendRedirect("RA0000");
			} catch (Exception e) {
				e.printStackTrace();
			}

		} else {
			try {
				response.sendRedirect("pages/RA0001_ErrorLogin.jsp");
			} catch (Exception e) {
				e.printStackTrace();
			}

		}
	}

	private void hasValidAdLogin(String username) {

		logger.debug("{}  [{}]  RemoteUser -> {} ", uuid, CLASS_NAME, username);
		logger.debug("{}  [{}]  adEndpoint -> {} ", uuid, CLASS_NAME,
				StartupListner.getLoginADParams().get("adEndpoint"));
		String endpoint = StartupListner.getLoginADParams().get("adEndpoint");
		UsersServiceAD ws = new UsersServiceAD();
		IUsersServiceAD wss = ws.getBasicHttpBindingIUsersServiceAD();

		Map<String, Object> requestContext = ((BindingProvider) wss).getRequestContext();
		requestContext.put(BindingProvider.ENDPOINT_ADDRESS_PROPERTY, endpoint);

		try {
			Users user = wss.getUserByXnuc(username);
			userInformantion.setUserXnuc(username);
			userInformantion.setUserName(user.getXnucName().getValue());
			userInformantion.setEmail(user.getEmailAddress().getValue());
			userInformantion.setIlogin(true);
			logger.trace("{}  [{}]  Ws user Xnuc ->  {} ", uuid, CLASS_NAME, user.getXnuc().getValue());

		} catch (Exception e) {
			logger.error("{}  [{}] Error getting AD user! {}", uuid, CLASS_NAME, e.getMessage(), e);
			e.printStackTrace();
		}
		try {

			ArrayOfstring perfils = wss.getUsersGroupMembers(username);
			logger.trace("{}  [{}]  Ws user Xnuc ->  {} ", uuid, CLASS_NAME, perfils.getString());

			if (StartupListner.getLoginADParams().get("listavalidaAD") != null) {
				List<String> profiles = ProfileFilter(perfils);
				StoreProfile(profiles);
			} else {
				StoreProfile(perfils);
			}

		} catch (Exception e) {
			logger.error("{}  [{}] Error getting AD user! {} {} ", uuid, CLASS_NAME, e.getMessage(), e);
			e.printStackTrace();
		}

	}

	private List<String> ProfileFilter(ArrayOfstring perfils) {
		List<String> fProfile = new ArrayList<String>();
		String paramPerf = "";
		boolean contains = false;
		paramPerf = StartupListner.getLoginADParams().get("listavalidaAD");
		if (paramPerf != null) {
			String[] listaPerf = paramPerf.split("\\|");
			for (String perfil : perfils.getString()) {
				contains = Arrays.stream(listaPerf).anyMatch(perfil::equals);
				if (contains) {
					fProfile.add(perfil);
					contains = false;
				}
			}
		}
		return fProfile;
	}

	private void StoreProfile(List<String> perfils) {
		int count = 1;
		for (String perfil : perfils) {
			if (count == 1)
				userInformantion.setgPerfilad1(perfil);
			if (count == 2)
				userInformantion.setgPerfilad2(perfil);
			if (count == 3)
				userInformantion.setgPerfilad3(perfil);
			if (count == 4)
				userInformantion.setgPerfilad4(perfil);
			if (count == 5)
				userInformantion.setgPerfilad5(perfil);
			if (count == 6)
				userInformantion.setgPerfilad6(perfil);
			if (count == 7)
				userInformantion.setgPerfilad7(perfil);
			if (count == 8)
				userInformantion.setgPerfilad8(perfil);
			if (count == 9)
				userInformantion.setgPerfilad9(perfil);
			if (count == 10)
				userInformantion.setgPerfilad10(perfil);
			if (count == 11)
				userInformantion.setgPerfilad11(perfil);
			if (count == 12)
				userInformantion.setgPerfilad12(perfil);
			if (count == 13)
				userInformantion.setgPerfilad13(perfil);
			if (count == 14)
				userInformantion.setgPerfilad14(perfil);
			if (count == 15)
				userInformantion.setgPerfilad15(perfil);
			if (count == 16)
				userInformantion.setgPerfilad16(perfil);
			if (count == 17)
				userInformantion.setgPerfilad17(perfil);
			if (count == 18)
				userInformantion.setgPerfilad18(perfil);
			if (count == 19)
				userInformantion.setgPerfilad19(perfil);
			if (count == 20)
				userInformantion.setgPerfilad20(perfil);
			count++;
		}

	}

	private void StoreProfile(ArrayOfstring perfils) {
		int count = 1;

		for (String perfil : perfils.getString()) {
			if (count == 1)
				userInformantion.setgPerfilad1(perfil);
			if (count == 2)
				userInformantion.setgPerfilad2(perfil);
			if (count == 3)
				userInformantion.setgPerfilad3(perfil);
			if (count == 4)
				userInformantion.setgPerfilad4(perfil);
			if (count == 5)
				userInformantion.setgPerfilad5(perfil);
			if (count == 6)
				userInformantion.setgPerfilad6(perfil);
			if (count == 7)
				userInformantion.setgPerfilad7(perfil);
			if (count == 8)
				userInformantion.setgPerfilad8(perfil);
			if (count == 9)
				userInformantion.setgPerfilad9(perfil);
			if (count == 10)
				userInformantion.setgPerfilad10(perfil);
			if (count == 11)
				userInformantion.setgPerfilad11(perfil);
			if (count == 12)
				userInformantion.setgPerfilad12(perfil);
			if (count == 13)
				userInformantion.setgPerfilad13(perfil);
			if (count == 14)
				userInformantion.setgPerfilad14(perfil);
			if (count == 15)
				userInformantion.setgPerfilad15(perfil);
			if (count == 16)
				userInformantion.setgPerfilad16(perfil);
			if (count == 17)
				userInformantion.setgPerfilad17(perfil);
			if (count == 18)
				userInformantion.setgPerfilad18(perfil);
			if (count == 19)
				userInformantion.setgPerfilad19(perfil);
			if (count == 20)
				userInformantion.setgPerfilad20(perfil);
			count++;
		}
	}

	private void initVars(HttpServletRequest request) {

		isOk = true;
		logger.trace("{}  [{}]  initVars Start", uuid, CLASS_NAME);

		paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}]  paramsLocation: {} ", uuid, CLASS_NAME, paramsLocation);

		coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");
		logger.debug(" coreSys: {} ", coreSys);

		logger.trace("{}  [{}]  initVars End", uuid, CLASS_NAME);
	}

	// Preenche Lista de Privilégios do perfil
	private void ListaPerfisLogin(HttpServletRequest request, HttpServletResponse response) throws IOException {

		logger.debug("{}  [{}]   RA101Login start", uuid, CLASS_NAME);

		HttpSession session = request.getSession();

		RA101Request wsRequest = new RA101Request();
		Sessao authBean = new Sessao();

		authBean.setAuthenticated((boolean) session.getAttribute("isAuthenticated"));
		authBean.setUserId((String) session.getAttribute("userXnuc"));
		authBean.setUuid(uuid);
		authBean.getViaHeader().setLogin((String) session.getAttribute("userXnuc"));
		authBean.getViaHeader().setNomeCliente((String) session.getAttribute("userName"));

		wsRequest.setXNUC(session.getAttribute("userXnuc").toString());
		// perfies AD
		wsRequest.setGPERFILAD1(session.getAttribute("GPERFILAD1").toString());
		wsRequest.setGPERFILAD2(session.getAttribute("GPERFILAD2").toString());
		wsRequest.setGPERFILAD3(session.getAttribute("GPERFILAD3").toString());
		wsRequest.setGPERFILAD4(session.getAttribute("GPERFILAD4").toString());
		wsRequest.setGPERFILAD5(session.getAttribute("GPERFILAD5").toString());
		wsRequest.setGPERFILAD6(session.getAttribute("GPERFILAD6").toString());
		wsRequest.setGPERFILAD7(session.getAttribute("GPERFILAD7").toString());
		wsRequest.setGPERFILAD8(session.getAttribute("GPERFILAD8").toString());
		wsRequest.setGPERFILAD9(session.getAttribute("GPERFILAD9").toString());
		wsRequest.setGPERFILAD10(session.getAttribute("GPERFILAD10").toString());
		wsRequest.setGPERFILAD11(session.getAttribute("GPERFILAD11").toString());
		wsRequest.setGPERFILAD12(session.getAttribute("GPERFILAD12").toString());
		wsRequest.setGPERFILAD13(session.getAttribute("GPERFILAD13").toString());
		wsRequest.setGPERFILAD14(session.getAttribute("GPERFILAD14").toString());
		wsRequest.setGPERFILAD15(session.getAttribute("GPERFILAD15").toString());
		wsRequest.setGPERFILAD16(session.getAttribute("GPERFILAD16").toString());
		wsRequest.setGPERFILAD17(session.getAttribute("GPERFILAD17").toString());
		wsRequest.setGPERFILAD18(session.getAttribute("GPERFILAD18").toString());
		wsRequest.setGPERFILAD19(session.getAttribute("GPERFILAD19").toString());
		wsRequest.setGPERFILAD20(session.getAttribute("GPERFILAD20").toString());

		authBean.getViaHeader().setCodServico("RA101");
		wsRequest.setViaHeader(authBean.getViaHeader());
		logger.debug("{}  [{}]  sCodServico: RA101", uuid, CLASS_NAME);

		RAWebServices_101 ws = new RAWebServices_101();
		RA101Response wsResponse = ws.RA101_Login(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA101Request().getViaHeader());
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}]  VIAHeader: {} ", uuid, CLASS_NAME, wsResponse.getRA101Request().getViaHeader());
		logger.debug("{}  [{}]  Response : {} ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}]  isOk: {} ", uuid, CLASS_NAME, isOk);

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("  msgErro: {} ", msgErro);

			authBean.setMsgErro(msgErro);

		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA101Output", wsResponse.getRA101Output());

		}
		session.setAttribute("Login", authBean);

		logger.debug("{}  [{}]   RA101Login End", uuid, CLASS_NAME);
	}

}
