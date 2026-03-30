package com.via.app.servlets;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import via.webservice.params.LoadParameters;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.ws.RAWebServices_639;
import com.via.app.ws.message.requests.RA639RequestHeader;
import com.via.app.ws.message.responses.RA639Occurs;
import com.via.app.ws.message.responses.RA639Response;

public class RA6390_CarregamentoDemonstracaoFinanceira extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA6390_CarregamentoDemonstracaoFinanceira.class.getSimpleName();

	public static RA639Response getListBox(HttpServletRequest request, String CIF,String EXERCICIO,String VERSAO) {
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
		RA639RequestHeader wsRequest = new RA639RequestHeader();
		wsRequest.setCIF(CIF);
		wsRequest.setEXERCICIO(EXERCICIO);
		wsRequest.setVERSAO(VERSAO);
		authBean.getViaHeader().setCodServico("RA639");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_639 ws = new RAWebServices_639();
		List<RA639Occurs> sListBox = new ArrayList<RA639Occurs>();
		RA639Response wsResponse = null;
		do{
			wsResponse = ws.RA639_ListaCheckPoints(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
			authBean.setViaHeader(wsResponse.getRA639RequestHeader().getViaHeader());
			sListBox.addAll(wsResponse.getRA639ListOccurs());
			logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
			if(wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK") ||wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("FC")){
			int lastIndex = wsResponse.getRA639ListOccurs().size() - 1;
			String IDCHECKPOINT_PA = wsResponse.getRA639ListOccurs().get(lastIndex).getIDCHECKPOINT();
			wsRequest.setIDCHECKPOINT_PAG(IDCHECKPOINT_PA);
		}
		}while (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK"));


		logger.debug("{}  [{}]  Request : {} ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {} ", uuid, CLASS_NAME, wsResponse.getRA639RequestHeader().getViaHeader());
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
