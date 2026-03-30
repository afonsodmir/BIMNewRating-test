package com.via.app.servlets;

import java.io.File;
import java.util.UUID;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import via.webservice.params.LoadParameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.ws.RAWebServices_359;
import com.via.app.ws.message.requests.RA359Request;
import com.via.app.ws.message.requests.RA359RequestHeader;
import com.via.app.ws.message.responses.RA359Response;

public class RA3590_PesFatPercentualRVAupdate extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA3590_PesFatPercentualRVAupdate.class.getSimpleName();


	public  RA359Response Update(HttpServletRequest request, String opcao, String subOpcao) {
		// valida sessao java
		var authBean = (Sessao) request.getSession().getAttribute("Login");
		authBean.setUuid(UUID.randomUUID().toString());
		String uuid = authBean.getUuid();

		logger.trace("{}  [{}] initVars Start", uuid, CLASS_NAME);
		boolean isOk = true;
		String paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		logger.debug("{}  [{}] paramsLocation: {}  ", uuid, CLASS_NAME, paramsLocation);
		String coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid)
				.get("coreSys");
		logger.debug("{}  [{}] coreSys: {}  ", uuid, CLASS_NAME, coreSys);

		logger.trace("{}  [{}] initVars End", uuid, CLASS_NAME);

		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		RA359Request wsRequest = new RA359Request();
		wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
		wsRequest.setVERSAO(request.getParameter("VERSAO") == null? "" : request.getParameter("VERSAO"));
		wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") == null? "" : request.getParameter("EXERCICIO"));
		

		authBean.getViaHeader().setCodServico("RA359");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_359 ws = new RAWebServices_359();
		RA359Response wsResponse = ws.RA359_PesoFaturacaoPercentRVAUpdate(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA359Request().getViaHeader());
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA359Request().getViaHeader());
		logger.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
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
		} else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);
		}

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
		return wsResponse;
	}

}
