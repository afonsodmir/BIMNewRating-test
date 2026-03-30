package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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
import com.via.app.ws.RAWebServices_103;
import com.via.app.ws.RAWebServices_104;
import com.via.app.ws.message.requests.RA103Request;
import com.via.app.ws.message.requests.RA104Request;
import com.via.app.ws.message.responses.RA103Response;
import com.via.app.ws.message.responses.RA104Response;

@WebServlet("/RA1030")
public class RA1030_EstadoBotaoVoltar extends HttpServlet {
	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA1030_EstadoBotaoVoltar.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession();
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
		logger.trace("{}  [{}] doGet Start", uuid, CLASS_NAME);
		//Guarda a mensagem antiga do quando venha de um redirect com erro....
		String msgOld = "";
		if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
			logger.trace("{}  [{}] Vai guardar a mensagem anterior...", uuid, CLASS_NAME);
			msgOld = authBean.getMsgErro();
		}


		RA103Request wsRequest = new RA103Request();
		wsRequest.setITIPOBOTAO("V");
		authBean.getViaHeader().setCodServico("RA103");
		authBean.setUuid(uuid);
		wsRequest.setViaHeader(authBean.getViaHeader());
		initVars(request);
		
		RA103Response wsResponse = chama103_AS400(request.getSession(false), wsRequest);

		session.setAttribute("cli-cif", wsResponse.getRA103Output().getCHVREDIR09());
		session.setAttribute("cli-name", wsResponse.getRA103Output().getCHVREDIR10());

				//Volta a pagina
		if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
					logger.trace("{}  [{}] Vai repor o erro guardado e reencaminhar...", uuid, CLASS_NAME);
					logger.trace("{}  [{}] Erro anterior: {}", uuid, CLASS_NAME,msgOld);
					if(authBean.getMsgErro().trim().isEmpty()){
						authBean.setMsgErro(msgOld);	
					}
					else {
						authBean.setMsgErro(authBean.getMsgErro()+"|"+msgOld);	
					}
	
					session.setAttribute("Login", authBean);
		}

		response.sendRedirect("./" + wsResponse.getRA103Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
				+ wsResponse.getRA103Output().getCHVREDIR01() + "&valor2="
				+ wsResponse.getRA103Output().getCHVREDIR02() + "&valor3="
				+ wsResponse.getRA103Output().getCHVREDIR03() + "&valor4="
				+ wsResponse.getRA103Output().getCHVREDIR04() + "&valor5="
				+ wsResponse.getRA103Output().getCHVREDIR05() + "&valor6="
				+ wsResponse.getRA103Output().getCHVREDIR06() + "&valor7="
				+ wsResponse.getRA103Output().getCHVREDIR07() + "&valor8="	
				+ wsResponse.getRA103Output().getCHVREDIR08() + "&valor9="	
				+ wsResponse.getRA103Output().getCHVREDIR09() + "&valor10="										
				+ wsResponse.getRA103Output().getCHVREDIR10());



		logger.trace("{}  [{}]doGet End", uuid, CLASS_NAME);
	}


	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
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
		HttpSession session = request.getSession();
		// Fim valida sessao java
		authBean.setUuid(UUID.randomUUID().toString());
		uuid = authBean.getUuid();
		logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);

		if (request.getParameter("btt_execute_voltar") != null
		&& !request.getParameter("btt_execute_voltar").isEmpty()) {
			RA103Request wsRequest = isValideInput103(request);
			initVars(request);
			RA103Response wsResponse = chama103_AS400(request.getSession(false), wsRequest);
		
			session.setAttribute("cli-cif", wsResponse.getRA103Output().getCHVREDIR09());
			session.setAttribute("cli-name", wsResponse.getRA103Output().getCHVREDIR10());

			if (Boolean.TRUE.equals(isOk) )
			response.sendRedirect("./" + wsResponse.getRA103Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="	
					+ wsResponse.getRA103Output().getCHVREDIR01() + "&valor2="
					+  URLEncoder.encode(wsResponse.getRA103Output().getCHVREDIR02(), StandardCharsets.UTF_8) + "&valor3="
					+  URLEncoder.encode(wsResponse.getRA103Output().getCHVREDIR03(), StandardCharsets.UTF_8) + "&valor4="						
					+  wsResponse.getRA103Output().getCHVREDIR04() + "&valor5="
					+  URLEncoder.encode(wsResponse.getRA103Output().getCHVREDIR05(), StandardCharsets.UTF_8) + "&valor6="
					+  URLEncoder.encode(wsResponse.getRA103Output().getCHVREDIR06(), StandardCharsets.UTF_8) + "&valor7="	
					+  wsResponse.getRA103Output().getCHVREDIR07() + "&valor8="	
					+  wsResponse.getRA103Output().getCHVREDIR08() + "&valor9="	
					+  wsResponse.getRA103Output().getCHVREDIR09() + "&valor10="										
					+  wsResponse.getRA103Output().getCHVREDIR10());

		}
		else{
			RA104Request wsRequest = isValideInput104(request);
			initVars(request);
			RA104Response wsResponse = chama104_AS400(request.getSession(false), wsRequest);

			if (Boolean.TRUE.equals(isOk) )
			response.sendRedirect("./" + wsResponse.getRA104Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
			+ wsResponse.getRA104Output().getCHVREDIR01() + "&valor2="
			+ wsResponse.getRA104Output().getCHVREDIR02() + "&valor3="
			+ wsResponse.getRA104Output().getCHVREDIR03() + "&valor4="
			+ wsResponse.getRA104Output().getCHVREDIR04() + "&valor5="
			+ wsResponse.getRA104Output().getCHVREDIR05() + "&valor6="
			+ wsResponse.getRA104Output().getCHVREDIR06() + "&valor7="
			+ wsResponse.getRA104Output().getCHVREDIR07() + "&valor8="	
			+ wsResponse.getRA104Output().getCHVREDIR08() + "&valor9="	
			+ wsResponse.getRA104Output().getCHVREDIR09() + "&valor10="										
			+ wsResponse.getRA104Output().getCHVREDIR10());
		}

		if (Boolean.FALSE.equals(isOk) )
		response.sendRedirect("pages/RA0001_ErrorLogin.jsp");

		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private RA103Request isValideInput103(HttpServletRequest request) {
		// Formata campos para o copy
		isOk = true;
		RA103Request wsRequest = new RA103Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		if (request.getParameter("btt_execute_voltar") != null
				&& !request.getParameter("btt_execute_voltar").isEmpty()) {
			wsRequest.setITIPOBOTAO("V");
		} else {
			wsRequest.setITIPOBOTAO("I");
		}
		authBean.getViaHeader().setCodServico("RA103");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());
		return wsRequest;
	}

		private RA104Request isValideInput104(HttpServletRequest request) {
		// Formata campos para o copy
		isOk = true;
		RA104Request wsRequest = new RA104Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setITIPOBOTAO("");
		authBean.getViaHeader().setCodServico("RA104");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());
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

	private RA103Response chama103_AS400(HttpSession session, RA103Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_103 ws = new RAWebServices_103();
				logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		RA103Response wsResponse = ws.RA103_BotaoRedirect(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA103Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA103Request().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);

		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
		return wsResponse;
	}

	private RA104Response chama104_AS400(HttpSession session, RA104Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_104 ws = new RAWebServices_104();
		RA104Response wsResponse = ws.RA104_BotaoInicio(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA104Request().getViaHeader());
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA104Request().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);

		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
		}

		session.setAttribute("Login", authBean);

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
		return wsResponse;
	}

	    public static boolean contemCaracteresPortugueses(String texto) {
        if (texto == null || texto.isEmpty()) {
            return false;
        }
        
        // Regex simplificada para caracteres portugueses
        return texto.matches(".*[áàâãéèêíïóôõöúüçñÁÀÂÃÉÈÊÍÏÓÔÕÖÚÜÇÑ].*");
    }
    
    public static String encodeSePortugues(String texto) {
        return encodeSePortugues(texto, StandardCharsets.UTF_8);
    }
    
    public static String encodeSePortugues(String texto, java.nio.charset.Charset charset) {
        if (texto == null) return null;
        
        if (contemCaracteresPortugueses(texto)) {
            try {
                return URLEncoder.encode(texto, charset.toString())
                    .replace("+", "%20"); // Opcional: substituir + por %20
            } catch (Exception e) {
                // Log do erro e retorno do texto original
                System.err.println("Erro ao codificar: " + e.getMessage());
                return texto;
            }
        }
        return texto;
    }
}
