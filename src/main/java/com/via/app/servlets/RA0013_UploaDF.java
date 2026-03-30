package com.via.app.servlets;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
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
import com.via.app.ws.RAWebServices_622;
import com.via.app.ws.message.requests.RA509RequestHeader;
import com.via.app.ws.message.requests.RA622Request;
import com.via.app.ws.message.requests.RA622RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA622Response;


@WebServlet("/RA0013")
public class RA0013_UploaDF extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA0013_UploaDF.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	private static final int MAX_MEMORY_SIZE = 1024 * 1024 * 2;
	String idCampo;
	String balCol1;
	String balCol2;
	public RA0013_UploaDF() {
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "622", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "622");
		session.setAttribute("RA109Response", wResponse);		

		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			logger.trace("{}  [{}] FASTPATH Start", uuid, CLASS_NAME);
			RA622Request wsRequest = isValideInput(request,paramStr, true);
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "622", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "622");
		session.setAttribute("RA109Response", wResponse);
		
		//prepara o pedido e depois faz a chamada
		
		initVars(request);
			isOk = processa(request, response, session);
			if (isOk){
				RA622Request wsRequest = isValideInput(request,"", false);
				guardarDF(session,wsRequest );
			}

		try {

			if(Boolean.FALSE.equals(isOk)){
				session.setAttribute("voltaPaginaAnterior", "S");
			}
					response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
		+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
		+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR02(), StandardCharsets.UTF_8) + "&valor3="
		+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR03(), StandardCharsets.UTF_8) + "&valor4="
		+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="+ wsResponse.getRA102Output().getCHVREDIR05() + "&valor6="+ wsResponse.getRA102Output().getCHVREDIR06());
		} catch (Exception e) {
			e.printStackTrace();
		}

		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA622Request");
		session.removeAttribute("RA622Response");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

		private boolean processa(HttpServletRequest request, HttpServletResponse response, HttpSession session) throws IOException {
			Sessao authBean = (Sessao) session.getAttribute("Login");


			Object fileObject = request.getAttribute("fileBal");
			logger.info("{}  [{}] {} File upload Object ", uuid, CLASS_NAME,fileObject);
			if (fileObject == null) {
				// no file
				logger.info("{}  [{}]  no file  ", uuid, CLASS_NAME);
				authBean.setMsgErro("Sem ficheiro a processar");
				return false;
			} else if (fileObject instanceof FileUploadException) {
				// File upload is failed
				logger.info("{}  [{}] File upload is failed ", uuid, CLASS_NAME);
				authBean.setMsgErro("Falha no carregamento do ficheiro");
				return false;
			}


		
		try {

			FileItem item = (FileItem) fileObject;
			logger.debug(uuid + "[" + CLASS_NAME + "] item: " + item.getContentType());

			InputStream inputStream = item.getInputStream();
			XSSFWorkbook wb = new XSSFWorkbook(inputStream);
			XSSFSheet sheet = wb.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();
			FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();

			if (!formatter.formatCellValue(sheet.getRow(0).getCell(0)).equalsIgnoreCase("Template_BAL")) {
				wb.close();
				throw new Exception("Erro de template");
			}

			String form = formatter.formatCellValue(sheet.getRow(1).getCell(8), evaluator).trim();
			logger.debug(uuid + "[" + CLASS_NAME + "] form: " + form);

			idCampo = "";
			balCol1 = "";
			balCol2 = "";

			for (Row row : sheet) {
				String tipo = formatter.formatCellValue(row.getCell(1), evaluator).trim();
				String campo = formatter.formatCellValue(row.getCell(3), evaluator).trim();

				if ((tipo.isEmpty() || tipo.equalsIgnoreCase(form)) && !campo.isEmpty()) {

					idCampo = idCampo + campo + ";";
					balCol1 = balCol1 + formatter.formatCellValue(row.getCell(8), evaluator).trim() + ";";
					balCol2 = balCol2 + formatter.formatCellValue(row.getCell(10), evaluator).trim() + ";";

				}
			}

			wb.close();

		} catch (Exception e) {
			logger.error("{} [{}]  " + e.getMessage());
			e.printStackTrace();
			authBean.setMsgErro("Template DF invalido");
			return false;
		}

		return true;
	}

		
	private RA622Request isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		RA622Request wsRequest = new RA622Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		wsRequest.setEXERCICIO(request.getParameter("EXERCICIO"));
		wsRequest.setVERSAO(request.getParameter("VERSAO"));
		wsRequest.setIDCAMPO(idCampo);
		wsRequest.setBALCOL1(balCol1);
		wsRequest.setBALCOL2(balCol2);

		authBean.getViaHeader().setCodServico("RA622");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA622Request", wsRequest);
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

	private void guardarDF(HttpSession session, RA622Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_622 ws = new RAWebServices_622();
		RA622Response wsResponse = ws.RA622_GravarBAL(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA622Request().getViaHeader());
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA622Request().getViaHeader());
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

		} 
		
		else if(errorCode.equalsIgnoreCase("VI9837") ){
			authBean.setMsgErro("Ocorreu um erro a processar o seu pedido...");
		}
		else {
			String msgErro = (wsResponse.getErrorheader().getDESCERR()).trim();
			logger.debug("{}  [{}]  msgErro: {} ", uuid, CLASS_NAME, msgErro);

			authBean.setMsgErro(msgErro);
			session.setAttribute("RA622Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
