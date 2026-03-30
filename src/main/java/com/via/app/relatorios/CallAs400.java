package com.via.app.relatorios;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.via.app.ws.message.requests.RA179RequestHeader;
import com.via.app.ws.message.responses.RA179Occurs;
import com.via.app.ws.message.responses.RA179Response;
import com.via.app.ws.RAWebServices_179;
import com.via.app.arq.Sessao;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import via.webservice.params.LoadParameters;

public class CallAs400 {

	public static final Logger LOGGER = LogManager.getLogger("BIMAppV2");
	public static final String CLASS_NAME = CallAs400.class.getSimpleName();
	
	private CallAs400() { throw new IllegalStateException("Utility class!");}

	public static RA179Response chamaCentral(Map<?, ?> input,  Sessao authBean, HttpServletRequest request)  {
		
		String uuid = authBean.getUuid();
		String paramsLocation = request.getServletContext().getInitParameter("paramsLocation");
		String coreSys = LoadParameters.loadParams(paramsLocation + File.separator + "wsParameters.xml", uuid).get("coreSys");

		LOGGER.debug("{}  [{}]chamaCentral start",uuid,CLASS_NAME);

		RA179RequestHeader wsRequest = new RA179RequestHeader();

		HttpSession session = request.getSession(false);

		wsRequest.setIDTIPOIND_PAG("");
		wsRequest.setORDEM_PAG("");
		wsRequest.setCIF(session.getAttribute("cli-cif").toString());
		//wsRequest.setIDGR(session.getAttribute("IDGR").toString());
		wsRequest.setEXERCICIO(input.get("exercicio").toString() != null  ? input.get("exercicio").toString() : "" );
		wsRequest.setVERSAO(input.get("versao").toString() != null  ? input.get("versao").toString() : "" );
		wsRequest.setCTIPO(ReportType.getReportTypeToCentral(ReportType.getReportTypeFromString(input.get("reportType").toString())));
		wsRequest.setNOME("");
		wsRequest.setCAE("");
		wsRequest.setNUIT("");
		wsRequest.setCURSOR("");
		
		authBean.getViaHeader().setCodServico("RA179");
		wsRequest.setViaHeader(authBean.getViaHeader());

		LOGGER.debug(uuid + "{}  [{}]sCodServico: RA179",uuid,CLASS_NAME );
		LOGGER.debug(uuid + "{}  [{}]Request : {} " ,uuid,CLASS_NAME, wsRequest);

		boolean isFc = false;
		RA179Response wsResponse = new RA179Response();
		List<RA179Occurs> occurs = new ArrayList<>();
		
		int call = 1;
		while(!isFc) {
			
			LOGGER.trace(uuid + " [" + CLASS_NAME + "] calling central number " + call);
    		RAWebServices_179 ws = new RAWebServices_179();
			LOGGER.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
    		wsResponse = ws.RA179_Relatorios(coreSys, paramsLocation, uuid, Constants.WS_VERSION, wsRequest);
			LOGGER.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA179RequestHeader().getViaHeader());
			LOGGER.debug("{}  [{}] Response : {} ", uuid, CLASS_NAME, wsResponse);
    		LOGGER.info(uuid + " [" + CLASS_NAME + "] Status after call " + wsResponse.getErrorheader());
    		
    		isFc = wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("fc");
    		boolean hasError = !wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("ok") && !wsResponse.getErrorheader().getINDERROS().equalsIgnoreCase("fc");
    		
    		if(hasError) {
    			LOGGER.error(uuid + " [" + CLASS_NAME + "] central returned error " + wsResponse.getErrorheader());
    			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();

    			LOGGER.debug(uuid + "{}  [{}]msgErro: " + msgErro);

    			authBean.setMsgErro(msgErro);
    			break;
    			
    		} else {
    			wsRequest.setCURSOR(wsResponse.getRA179Output().getCURSOR());
        		wsRequest.setIDTIPOIND_PAG(wsResponse.getRA179Output().getIDTIPOIND_PAG());
        		wsRequest.setORDEM_PAG(wsResponse.getRA179Output().getORDEM_PAG());

        		occurs.addAll(wsResponse.getRA179ListOccurs());
        		
        		call++;
        		LOGGER.debug(uuid + " [" + CLASS_NAME + "] call output " + wsResponse.getRA179Output());
    		}
		}

		LOGGER.debug(uuid + "{}  [{}] chamaCentral End");
		wsResponse.setRA179ListOccurs(occurs);
		return wsResponse;
	}
}
