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
import com.via.app.ws.RAWebServices_189;
import com.via.app.ws.message.requests.RA189RequestHeader;
import com.via.app.ws.message.responses.RA189Occurs;
import com.via.app.ws.message.responses.RA189Response;

public class RA1890_ListBoxs extends HttpServlet {
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA1890_ListBoxs.class.getSimpleName();

	public static RA189Response getListBox(HttpServletRequest request, String codigoTabela,String filtro,String campoPaginacao) {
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
		RA189RequestHeader wsRequest = new RA189RequestHeader();
		wsRequest.setCODTABLE(codigoTabela);
		wsRequest.setCAMPO_PAG(campoPaginacao);
		wsRequest.setCAMPOF(filtro);
		authBean.getViaHeader().setCodServico("RA189");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_189 ws = new RAWebServices_189();
		List<RA189Occurs> sListBox = new ArrayList<RA189Occurs>();
		RA189Response wsResponse = null;
		do{
			logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
			wsResponse = ws.RA189_ListBoxs(coreSys,
			paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
			authBean.setViaHeader(wsResponse.getRA189RequestHeader().getViaHeader());
			sListBox.addAll(wsResponse.getRA189ListOccurs());
			logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
			if(wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK") ||wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("FC")){
			int lastIndex = wsResponse.getRA189ListOccurs().size() - 1;
			campoPaginacao = wsResponse.getRA189ListOccurs().get(lastIndex).getCAMPO();
			wsRequest.setCAMPO_PAG(campoPaginacao);
		}
		}while (wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("OK"));

		wsResponse.setRA189ListOccurs(sListBox);
		logger.debug("{}  [{}]  Request : {} ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {} ", uuid, CLASS_NAME, wsResponse.getRA189RequestHeader().getViaHeader());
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
