package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.UUID;
import java.util.stream.Stream;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import via.webservice.params.LoadParameters;

import org.apache.commons.fileupload2.core.DiskFileItemFactory;
import org.apache.commons.fileupload2.core.FileItem;
import org.apache.commons.fileupload2.core.FileUploadException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FormulaEvaluator;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.via.app.ServiceCodes;
import com.via.app.arq.Sessao;
import com.via.app.errors.ARCK0001;
import com.via.app.ws.RAWebServices_705;
import com.via.app.ws.message.requests.RA703Request;
import com.via.app.ws.message.requests.RA705Request;
import com.via.app.ws.message.requests.RA705RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA705Response;


@WebServlet("/RA7050")
public class RA7050_FecharRVA extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA7050_FecharRVA.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	public RA7050_FecharRVA() {
		super();
	}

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
		logger.trace("{}  [{}]doGet Start", uuid, CLASS_NAME);
		
		//Guarda a mensagem antiga do quando venha de um redirect com erro....
		String msgOld = "";
		if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
			logger.trace("{}  [{}] Vai guardar a mensagem anterior...", uuid, CLASS_NAME);
			msgOld = authBean.getMsgErro();
		}
	
		String paramStr = request.getQueryString();
		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "705", "");
		boolean success = (wsResponse.getRA102Output().getIACESSO().equalsIgnoreCase("S"));


		if (!success) {
			logger.trace("{}  [{}] Utilizador nao tem acesso...", uuid, CLASS_NAME);
			authBean.setMsgErro("Utilizador nao tem acesso...");
			
			session.setAttribute("Login", authBean);
			logger.trace("{}  [{}] Fim Valida se tem acesso a pagina , encaminhar para pagina de erro...", uuid,
					CLASS_NAME);
			try {
					session.setAttribute("voltaPaginaAnterior", "S");
					response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
		+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina

		//Limpa dados sessao da transação
		cleanValues(request);


		//Lista botoes...
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "705");
		session.setAttribute("RA109Response", wResponse);		

		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			logger.trace("{}  [{}] FASTPATH Start", uuid, CLASS_NAME);
			RA705Request wsRequest = isValideInput(request,paramStr, true);
			initVars(request);
		//	chamaAS400(request.getSession(false), wsRequest);

		}
		
				//Volta a pagina
				if(session.getAttribute("voltaPaginaAnterior") != null && ((String)session.getAttribute("voltaPaginaAnterior")).equalsIgnoreCase("S")){
					logger.trace("{}  [{}] Vai executar redirect porque veio com indicador", uuid, CLASS_NAME);
					session.removeAttribute("voltaPaginaAnterior");
					logger.trace("{}  [{}] Erro anterior: {}", uuid, CLASS_NAME,msgOld);
					if(authBean.getMsgErro().trim().isEmpty()){
						authBean.setMsgErro(msgOld);	
					}
					else {
						authBean.setMsgErro(authBean.getMsgErro()+"|"+msgOld);	
					}
	
					session.setAttribute("Login", authBean);
				}

		try {
			response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
			+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
			+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
			+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
			+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
	
		} catch (Exception e) {
			e.printStackTrace();
		}
		logger.trace("{}  [{}]doGet End", uuid, CLASS_NAME);
	}

	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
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
		logger.trace("{}  [{}] doPost Start", uuid, CLASS_NAME);


		// Inicio Valida se tem acesso a pagina
		logger.trace("{}  [{}] Inicio Valida se tem acesso a pagina", uuid, CLASS_NAME);
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "705", "");
		boolean success = (wsResponse.getRA102Output().getIACESSO().equalsIgnoreCase("S"));


		if (!success) {
			logger.trace("{}  [{}] Utilizador nao tem acesso...", uuid, CLASS_NAME);
			authBean.setMsgErro("Utilizador nao tem acesso...");
			
			session.setAttribute("Login", authBean);
			logger.trace("{}  [{}] Fim Valida se tem acesso a pagina , encaminhar para pagina de erro...", uuid,
					CLASS_NAME);
			try {
					session.setAttribute("voltaPaginaAnterior", "S");
					response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
		+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
			} catch (Exception e) {
				e.printStackTrace();
			}

			return;
		}
		logger.trace("{}  [{}] Fim Valida se tem acesso a pagina", uuid, CLASS_NAME);
		// Fim valida se tem acesso a pagina

		
		//Lista botoes...
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "705");
		session.setAttribute("RA109Response", wResponse);
		
		//prepara o pedido e depois faz a chamada
		
		initVars(request);
		RA705Request wsRequest = isValideInput(request,"", true);
		chamaAS400(request.getSession(false), wsRequest);
		
			try {

				if(Boolean.FALSE.equals(isOk)){
					session.setAttribute("voltaPaginaAnterior", "S");
	
						response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
			+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
			+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
			+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
			+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
				}
				else{
					response.sendRedirect("./RA1030");
				}
			} catch (Exception e) {
				e.printStackTrace();
			}

		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA705Request");
		session.removeAttribute("RA705Response");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}



	private RA705Request isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		try {
			request.setCharacterEncoding("UTF-8");
		} catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		RA705Request wsRequest = new RA705Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		wsRequest.setVERSAO(request.getParameter("VERSAO") == null? "" : request.getParameter("VERSAO"));
		wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") == null? "" : request.getParameter("EXERCICIO"));
		wsRequest.setCAE(request.getParameter("CAE") == null? "" : request.getParameter("CAE"));
		wsRequest.setESTADO(request.getParameter("ESTADO") == null? "" : request.getParameter("ESTADO"));
		wsRequest.setTEMPLATE(request.getParameter("TEMPLATE") == null? "" : request.getParameter("TEMPLATE"));
		wsRequest.setRVA000(request.getParameter("rva000") == null? "" : request.getParameter("rva000"));
		wsRequest.setRVA001(request.getParameter("rva001") == null? "" : request.getParameter("rva001"));
		wsRequest.setRVA002(request.getParameter("rva002") == null? "" : request.getParameter("rva002"));
		wsRequest.setRVA003(request.getParameter("rva003") == null? "" : request.getParameter("rva003"));
		wsRequest.setRVA008(request.getParameter("rva008") == null? "" : request.getParameter("rva008"));
		wsRequest.setRVA009(request.getParameter("rva009") == null? "" : request.getParameter("rva009"));
		wsRequest.setRVA010(request.getParameter("rva010") == null? "" : request.getParameter("rva010"));
		wsRequest.setRVA011(request.getParameter("rva011") == null? "" : request.getParameter("rva011"));
		wsRequest.setRVA012(request.getParameter("rva012") == null? "" : request.getParameter("rva012"));
		wsRequest.setRVA013(request.getParameter("rva013") == null? "" : request.getParameter("rva013"));
		wsRequest.setRVA014(request.getParameter("rva014") == null? "" : request.getParameter("rva014"));
		wsRequest.setRVA015(request.getParameter("rva015") == null? "" : request.getParameter("rva015"));
		wsRequest.setRVA016(request.getParameter("rva016") == null? "" : request.getParameter("rva016"));
		wsRequest.setRVA017(request.getParameter("rva017") == null? "" : request.getParameter("rva017"));
		wsRequest.setRVA018(request.getParameter("rva018") == null? "" : request.getParameter("rva018"));
		wsRequest.setRVA019(request.getParameter("rva019") == null? "" : request.getParameter("rva019"));
		wsRequest.setRVA020(request.getParameter("rva020") == null? "" : request.getParameter("rva020"));
		wsRequest.setRVA021(request.getParameter("rva021") == null? "" : request.getParameter("rva021"));
		wsRequest.setRVA022(request.getParameter("rva022") == null? "" : request.getParameter("rva022"));
		wsRequest.setRVA023(request.getParameter("rva023") == null? "" : request.getParameter("rva023"));
		wsRequest.setRVA024(request.getParameter("rva024") == null? "" : request.getParameter("rva024"));
		wsRequest.setRVA025(request.getParameter("rva025") == null? "" : request.getParameter("rva025"));
		wsRequest.setRVA026(request.getParameter("rva026") == null? "" : request.getParameter("rva026"));
		wsRequest.setRVA027(request.getParameter("rva027") == null? "" : request.getParameter("rva027"));
		wsRequest.setRVA028(request.getParameter("rva028") == null? "" : request.getParameter("rva028"));
		wsRequest.setRVA029(request.getParameter("rva029") == null? "" : request.getParameter("rva029"));
		wsRequest.setRVA030(request.getParameter("rva030") == null? "" : request.getParameter("rva030"));
		wsRequest.setRVA031(request.getParameter("rva031") == null? "" : request.getParameter("rva031"));
		wsRequest.setRVA032(request.getParameter("rva032") == null? "" : request.getParameter("rva032"));
		wsRequest.setRVA033(request.getParameter("rva033") == null? "" : request.getParameter("rva033"));
		wsRequest.setRVA034(request.getParameter("rva034") == null? "" : request.getParameter("rva034"));
		wsRequest.setRVA035(request.getParameter("rva035") == null? "" : request.getParameter("rva035"));
		wsRequest.setRVA036(request.getParameter("rva036") == null? "" : request.getParameter("rva036"));
		wsRequest.setRVA037(request.getParameter("rva037") == null? "" : request.getParameter("rva037"));
		wsRequest.setRVA038(request.getParameter("rva038") == null? "" : request.getParameter("rva038"));
		wsRequest.setRVA039(request.getParameter("rva039") == null? "" : request.getParameter("rva039"));
		wsRequest.setRVA040(request.getParameter("rva040") == null? "" : request.getParameter("rva040"));
		wsRequest.setRVA041(request.getParameter("rva041") == null? "" : request.getParameter("rva041"));
		wsRequest.setRVA042(request.getParameter("rva042") == null? "" : request.getParameter("rva042"));
		wsRequest.setRVA043(request.getParameter("rva043") == null? "" : request.getParameter("rva043"));
		wsRequest.setRVA044(request.getParameter("rva044") == null? "" : request.getParameter("rva044"));
		wsRequest.setRVA045(request.getParameter("rva045") == null? "" : request.getParameter("rva045"));
		wsRequest.setRVA046(request.getParameter("rva046") == null? "" : request.getParameter("rva046"));
		wsRequest.setRVA047(request.getParameter("rva047") == null? "" : request.getParameter("rva047"));
		wsRequest.setRVA048(request.getParameter("rva048") == null? "" : request.getParameter("rva048"));
		wsRequest.setRVA049(request.getParameter("rva049") == null? "" : request.getParameter("rva049"));
		wsRequest.setRVA050(request.getParameter("rva050") == null? "" : request.getParameter("rva050"));
		wsRequest.setRVA051(request.getParameter("rva051") == null? "" : request.getParameter("rva051"));
		wsRequest.setRVA052(request.getParameter("rva052") == null? "" : request.getParameter("rva052"));
		wsRequest.setRVA053(request.getParameter("rva053") == null? "" : request.getParameter("rva053"));
		wsRequest.setRVA054(request.getParameter("rva054") == null? "" : request.getParameter("rva054"));
		wsRequest.setRVA055(request.getParameter("rva055") == null? "" : request.getParameter("rva055"));
		wsRequest.setRVA056(request.getParameter("rva056") == null? "" : request.getParameter("rva056"));
		wsRequest.setRVA057(request.getParameter("rva057") == null? "" : request.getParameter("rva057"));
		wsRequest.setRVA058(request.getParameter("rva058") == null? "" : request.getParameter("rva058"));
		wsRequest.setRVA059(request.getParameter("rva059") == null? "" : request.getParameter("rva059"));
		wsRequest.setRVA060(request.getParameter("rva060") == null? "" : request.getParameter("rva060"));
		wsRequest.setRVA061(request.getParameter("rva061") == null? "" : request.getParameter("rva061"));
		wsRequest.setRVA062(request.getParameter("rva062") == null? "" : request.getParameter("rva062"));
		wsRequest.setRVA063(request.getParameter("rva063") == null? "" : request.getParameter("rva063"));
		wsRequest.setRVA064(request.getParameter("rva064") == null? "" : request.getParameter("rva064"));
		wsRequest.setRVA065(request.getParameter("rva065") == null? "" : request.getParameter("rva065"));
		wsRequest.setRVA066(request.getParameter("rva066") == null? "" : request.getParameter("rva066"));
		wsRequest.setRVA067(request.getParameter("rva067") == null? "" : request.getParameter("rva067"));
		wsRequest.setRVA068(request.getParameter("rva068") == null? "" : request.getParameter("rva068"));
		wsRequest.setRVA069(request.getParameter("rva069") == null? "" : request.getParameter("rva069"));
		wsRequest.setRVA070(request.getParameter("rva070") == null? "" : request.getParameter("rva070"));
		wsRequest.setRVA071(request.getParameter("rva071") == null? "" : request.getParameter("rva071"));
		wsRequest.setRVA072(request.getParameter("rva072") == null? "" : request.getParameter("rva072"));
		wsRequest.setRVA073(request.getParameter("rva073") == null? "" : request.getParameter("rva073"));
		wsRequest.setRVA074(request.getParameter("rva074") == null? "" : request.getParameter("rva074"));
		wsRequest.setRVA075(request.getParameter("rva075") == null? "" : request.getParameter("rva075"));
		wsRequest.setRVA078(request.getParameter("rva078") == null? "" : request.getParameter("rva078"));
		wsRequest.setRVA079(request.getParameter("rva079") == null? "" : request.getParameter("rva079"));
		wsRequest.setRVA082(request.getParameter("rva082") == null? "" : request.getParameter("rva082"));
		wsRequest.setRVA083(request.getParameter("rva083") == null? "" : request.getParameter("rva083"));
		wsRequest.setRVA084(request.getParameter("rva084") == null? "" : request.getParameter("rva084"));
		wsRequest.setRVA085(request.getParameter("rva085") == null? "" : request.getParameter("rva085"));
		wsRequest.setRVA086(request.getParameter("rva086") == null? "" : request.getParameter("rva086"));
		wsRequest.setRVA087(request.getParameter("rva087") == null? "" : request.getParameter("rva087"));
		wsRequest.setRVA088(request.getParameter("rva088") == null? "" : request.getParameter("rva088"));
		wsRequest.setRVA089(request.getParameter("rva089") == null? "" : request.getParameter("rva089"));
		wsRequest.setRVA090(request.getParameter("rva090") == null? "" : request.getParameter("rva090"));
		wsRequest.setRVA091(request.getParameter("rva091") == null? "" : request.getParameter("rva091"));
		wsRequest.setRVA092(request.getParameter("rva092") == null? "" : request.getParameter("rva092"));
		wsRequest.setRVA093(request.getParameter("rva093") == null? "" : request.getParameter("rva093"));
		wsRequest.setRVA094(request.getParameter("rva094") == null? "" : request.getParameter("rva094"));
		wsRequest.setRVA095(request.getParameter("rva095") == null? "" : request.getParameter("rva095"));
		wsRequest.setRVA096(request.getParameter("rva096") == null? "" : request.getParameter("rva096"));
		wsRequest.setRVA097(request.getParameter("rva097") == null? "" : request.getParameter("rva097"));
		wsRequest.setRVA098(request.getParameter("rva098") == null? "" : request.getParameter("rva098"));
		wsRequest.setRVA099(request.getParameter("rva099") == null? "" : request.getParameter("rva099"));
		wsRequest.setRVA100(request.getParameter("rva100") == null? "" : request.getParameter("rva100"));
		wsRequest.setRVA101(request.getParameter("rva101") == null? "" : request.getParameter("rva101"));
		wsRequest.setRVA102(request.getParameter("rva102") == null? "" : request.getParameter("rva102"));
		wsRequest.setRVA103(request.getParameter("rva103") == null? "" : request.getParameter("rva103"));
		wsRequest.setRVA104(request.getParameter("rva104") == null? "" : request.getParameter("rva104"));
		wsRequest.setRVA105(request.getParameter("rva105") == null? "" : request.getParameter("rva105"));
		wsRequest.setRVA106(request.getParameter("rva106") == null? "" : request.getParameter("rva106"));
		wsRequest.setRVA107(request.getParameter("rva107") == null? "" : request.getParameter("rva107"));
		wsRequest.setRVA108(request.getParameter("rva108") == null? "" : request.getParameter("rva108"));
		wsRequest.setRVA109(request.getParameter("rva109") == null? "" : request.getParameter("rva109"));
		wsRequest.setRVA110(request.getParameter("rva110") == null? "" : request.getParameter("rva110"));
		wsRequest.setRVA111(request.getParameter("rva111") == null? "" : request.getParameter("rva111"));
		wsRequest.setRVA112(request.getParameter("rva112") == null? "" : request.getParameter("rva112"));
		wsRequest.setRVA113(request.getParameter("rva113") == null? "" : request.getParameter("rva113"));
		wsRequest.setRVA114(request.getParameter("rva114") == null? "" : request.getParameter("rva114"));
		wsRequest.setRVA115(request.getParameter("rva115") == null? "" : request.getParameter("rva115"));
		wsRequest.setRVA116(request.getParameter("rva116") == null? "" : request.getParameter("rva116"));
		wsRequest.setRVA117(request.getParameter("rva117") == null? "" : request.getParameter("rva117"));
		wsRequest.setRVA118(request.getParameter("rva118") == null? "" : request.getParameter("rva118"));
		wsRequest.setRVA119(request.getParameter("rva119") == null? "" : request.getParameter("rva119"));
		wsRequest.setRVA120(request.getParameter("rva120") == null? "" : request.getParameter("rva120"));
		wsRequest.setRVA121(request.getParameter("rva121") == null? "" : request.getParameter("rva121"));
		
		authBean.getViaHeader().setCodServico("RA705");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA705Request", wsRequest);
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

	

	private void chamaAS400(HttpSession session, RA705Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_705 ws = new RAWebServices_705();
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		RA705Response wsResponse = ws.RA705_FecharRVA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA705Request().getViaHeader());

		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA705Request().getViaHeader());
		logger.debug("{}  [{}] Response : {}  ", uuid, CLASS_NAME, wsResponse);
		isOk = (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("ok")
				|| (wsResponse.getErrorheader().getINDERROS()).trim().equalsIgnoreCase("fc");
		logger.debug("{}  [{}] isOk: {} ", uuid, CLASS_NAME, isOk);

		session.setAttribute("RA705NextPage", false);

		// Paginação
		if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("fc")) {
			session.setAttribute("RA705NextPage", false);
		} else if (wsResponse.getErrorheader().getINDERROS().trim().equalsIgnoreCase("ok")) {
			session.setAttribute("RA705NextPage", true);
		} else {
			session.setAttribute("RA705BeginPage", false);
		}

		String errorCode = wsResponse.getErrorheader().getERRCODE().trim();

		authBean.setCobolStatus(wsResponse.getErrorheader().getINDERROS());
		authBean.setErroCode(errorCode);
		if (errorCode.equalsIgnoreCase("VI23") || errorCode.equalsIgnoreCase("VI20")
				|| errorCode.equalsIgnoreCase("VI8011")) {

			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}] msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);

		} 
		
		else if(errorCode.equalsIgnoreCase("VI9837") ){
			authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
		}
		
		
		else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA705Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}
}
