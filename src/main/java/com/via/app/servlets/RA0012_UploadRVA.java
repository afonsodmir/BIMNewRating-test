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
import com.via.app.ws.RAWebServices_309;
import com.via.app.ws.RAWebServices_319;
import com.via.app.ws.RAWebServices_339;
import com.via.app.ws.RAWebServices_359;
import com.via.app.ws.RAWebServices_704;
import com.via.app.ws.message.requests.RA309RequestHeader;
import com.via.app.ws.message.requests.RA319Request;
import com.via.app.ws.message.requests.RA319RequestHeader;
import com.via.app.ws.message.requests.RA339Request;
import com.via.app.ws.message.requests.RA359Request;
import com.via.app.ws.message.requests.RA509RequestHeader;
import com.via.app.ws.message.requests.RA704Request;
import com.via.app.ws.message.requests.RA704RequestHeader;
import com.via.app.ws.message.responses.RA102Response;
import com.via.app.ws.message.responses.RA109Response;
import com.via.app.ws.message.responses.RA309Response;
import com.via.app.ws.message.responses.RA319Response;
import com.via.app.ws.message.responses.RA339Response;
import com.via.app.ws.message.responses.RA359Response;
import com.via.app.ws.message.responses.RA704Response;


@WebServlet("/RA0012")
public class RA0012_UploadRVA extends HttpServlet {

	private String uuid = "";
	private static final long serialVersionUID = 1L;
	static final Logger logger = LogManager.getLogger("BIMAppV2");
	private static final String CLASS_NAME = RA0012_UploadRVA.class.getSimpleName();
	private String coreSys = "";
	private String paramsLocation = "";
	boolean isOk = false;
	private static final int MAX_MEMORY_SIZE = 1024 * 1024 * 2;
	HashMap<String, String> base;
	HashMap<String, String> distribuicaoCapital;
	HashMap<String, String> pesoFaturacao;
	HashMap<String, String> pesoFaturacaoPercentual;
	public RA0012_UploadRVA() {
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "704", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "704");
		session.setAttribute("RA109Response", wResponse);		

		//Fastpath
		if (paramStr != null && (paramStr.contains("FASTPATH=S") || paramStr.contains("FASTPATH=REDIRECT"))) {
			logger.trace("{}  [{}] FASTPATH Start", uuid, CLASS_NAME);
			RA704Request wsRequest = isValideInput(request,paramStr, true);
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
		RA102Response wsResponse = RA1020_Acessos.validaAcessos(request, "704", "");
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
		RA109Response wResponse = RA1090_ListaBotoesDaTransacao.obtemBotoes(request, "704");
		session.setAttribute("RA109Response", wResponse);
		
		//prepara o pedido e depois faz a chamada
		
		initVars(request);

		isOk = processa(request, response, session);
 		
		if (isOk){
			RA704Request wsRequest = isValideInput(request,"", false);
			guardarRVA(session,wsRequest);
		}


		if (isOk)
			DistCapitalRVAUpdate(request);

		if (isOk)
			PesoFaturaRVAUpd(request);

		if (isOk)
			PesoFaturaPercentRVAUpd(request);

			try {

				if(Boolean.FALSE.equals(isOk)){
					session.setAttribute("voltaPaginaAnterior", "S");
				}
						response.sendRedirect("./" + wsResponse.getRA102Output().getCREDIRECT() + "0?FASTPATH=REDIRECT&valor1="
			+ wsResponse.getRA102Output().getCHVREDIR01() + "&valor2="
			+ wsResponse.getRA102Output().getCHVREDIR02() + "&valor3="
			+ wsResponse.getRA102Output().getCHVREDIR03() + "&valor4="
			+ wsResponse.getRA102Output().getCHVREDIR04() + "&valor5="
			+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR05(), StandardCharsets.UTF_8) + "&valor6="
			+  URLEncoder.encode(wsResponse.getRA102Output().getCHVREDIR06(), StandardCharsets.UTF_8));

			} catch (Exception e) {
				e.printStackTrace();
			}

		logger.trace("{}  [{}]  doPost End", uuid, CLASS_NAME);
	}

	private void cleanValues(HttpServletRequest request) {
		HttpSession session = request.getSession(false);
		session.removeAttribute("RA704Request");
		session.removeAttribute("RA704Response");
		Sessao authBean = (Sessao) session.getAttribute("Login");
		authBean.setMsgErro("");
		session.setAttribute("Login",authBean);
	}

		private boolean processa(HttpServletRequest request, HttpServletResponse response, HttpSession session) throws IOException {
			Sessao authBean = (Sessao) session.getAttribute("Login");
		
			Object fileObject = request.getAttribute("fileRva");
			logger.info("{}  [{}] {} File upload Object ", uuid, CLASS_NAME,fileObject);
			if (fileObject == null) {
				// no file
				logger.info("{}  [{}]  no file  ", uuid, CLASS_NAME);
				return false;
			} else if (fileObject instanceof FileUploadException) {
				// File upload is failed
				logger.info("{}  [{}] File upload is failed ", uuid, CLASS_NAME);
				return false;
			}


		
		try {
			FileItem item = (FileItem) fileObject;
			logger.debug("{} [{}]  item: " + item.getContentType());

			InputStream inputStream = item.getInputStream();
			XSSFWorkbook wb = new XSSFWorkbook(inputStream);
			XSSFSheet sheet = wb.getSheetAt(0);
			DataFormatter formatter = new DataFormatter();
			FormulaEvaluator evaluator = wb.getCreationHelper().createFormulaEvaluator();

			if (!formatter.formatCellValue(sheet.getRow(0).getCell(0)).equalsIgnoreCase("Template_RVA")) {
				wb.close();
				throw new Exception("Erro de template");
			}

			base = new HashMap<>();
			distribuicaoCapital = new HashMap<>();
			pesoFaturacao = new HashMap<>();
			pesoFaturacaoPercentual = new HashMap<>();

			for (Row row : sheet) {
				String iCampo = formatter.formatCellValue(row.getCell(2), evaluator);
				String valor1 = formatter.formatCellValue(row.getCell(3), evaluator);
				String valor2 = formatter.formatCellValue(row.getCell(4), evaluator);
				String valor3 = formatter.formatCellValue(row.getCell(5), evaluator);
				String valor4 = formatter.formatCellValue(row.getCell(6), evaluator);

				if (iCampo.isEmpty() || iCampo.equalsIgnoreCase("IDCAMPO")) {

					// Do nothing

				} else if (iCampo.equalsIgnoreCase("407/408/409/410")) {

					distribuicaoCapital.put("407", distribuicaoCapital.getOrDefault("407", "") + valor1 + ";");
					distribuicaoCapital.put("408", distribuicaoCapital.getOrDefault("408", "") + valor2 + ";");
					distribuicaoCapital.put("409", distribuicaoCapital.getOrDefault("409", "") + valor3 + ";");
					distribuicaoCapital.put("410", distribuicaoCapital.getOrDefault("410", "") + valor4 + ";");

				} else if (iCampo.equalsIgnoreCase("465/466")) {

					pesoFaturacao.put("465", pesoFaturacao.getOrDefault("465", "") + valor1 + ";");
					pesoFaturacao.put("466", pesoFaturacao.getOrDefault("466", "") + valor2 + ";");

				} else if (iCampo.equalsIgnoreCase("469/470")) {

					pesoFaturacaoPercentual.put("469", pesoFaturacaoPercentual.getOrDefault("469", "") + valor1 + ";");
					pesoFaturacaoPercentual.put("470", pesoFaturacaoPercentual.getOrDefault("470", "") + valor2 + ";");

				} else {

					base.put(iCampo, valor1);

				}
			}

			wb.close();

		} catch (Exception e) {
			logger.error("{} [{}]  " + e.getMessage());
			e.printStackTrace();
			//authBean.setMsgErro("Template RVA inv�lido");
			return false;
		}

		return true;
	}


	private RA704Request isValideInput(HttpServletRequest request,String paramStr, boolean fastPath) {
		// Formata campos para o copy
		isOk = true;
		RA704Request wsRequest = new RA704Request();
		HttpSession session = request.getSession(false);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		wsRequest.setCIF((String)session.getAttribute("cli-cif"));
		wsRequest.setVERSAO(request.getParameter("VERSAO") == null? "" : request.getParameter("VERSAO"));
		wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") == null? "" : request.getParameter("EXERCICIO"));
		wsRequest.setCAE(request.getParameter("CAE") == null? "" : new String(request.getParameter("CAE").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));
		wsRequest.setESTADO(request.getParameter("ESTADO") == null? "" : new String(request.getParameter("ESTADO").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));
		wsRequest.setTEMPLATE(request.getParameter("TEMPLATE") == null? "" : new String(request.getParameter("TEMPLATE").getBytes(StandardCharsets.ISO_8859_1), StandardCharsets.UTF_8));
	//wsRequest.set(session.getAttribute("sIDAVALIACAO").toString());
		wsRequest.setRVA000(base.containsKey("RVA000") ? base.get("RVA000") : "");
		wsRequest.setRVA001(base.containsKey("RVA001") ? base.get("RVA001") : "");
		wsRequest.setRVA002(base.containsKey("RVA002") ? base.get("RVA002") : "");
		wsRequest.setRVA003(base.containsKey("RVA003") ? base.get("RVA003") : "");
		wsRequest.setRVA008(base.containsKey("RVA008") ? base.get("RVA008") : "");
		wsRequest.setRVA009(base.containsKey("RVA009") ? base.get("RVA009") : "");
		wsRequest.setRVA010(base.containsKey("RVA010") ? base.get("RVA010") : "");
		wsRequest.setRVA011(base.containsKey("RVA011") ? base.get("RVA011") : "");
		wsRequest.setRVA012(base.containsKey("RVA012") ? base.get("RVA012") : "");
		wsRequest.setRVA013(base.containsKey("RVA013") ? base.get("RVA013") : "");
		wsRequest.setRVA014(base.containsKey("RVA014") ? base.get("RVA014") : "");
		wsRequest.setRVA015(base.containsKey("RVA015") ? base.get("RVA015") : "");
		wsRequest.setRVA016(base.containsKey("RVA016") ? base.get("RVA016") : "");
		wsRequest.setRVA017(base.containsKey("RVA017") ? base.get("RVA017") : "");
		wsRequest.setRVA018(base.containsKey("RVA018") ? base.get("RVA018") : "");
		wsRequest.setRVA019(base.containsKey("RVA019") ? base.get("RVA019") : "");
		wsRequest.setRVA020(base.containsKey("RVA020") ? base.get("RVA020") : "");
		wsRequest.setRVA021(base.containsKey("RVA021") ? base.get("RVA021") : "");
		wsRequest.setRVA022(base.containsKey("RVA022") ? base.get("RVA022") : "");
		wsRequest.setRVA023(base.containsKey("RVA023") ? base.get("RVA023") : "");
		wsRequest.setRVA024(base.containsKey("RVA024") ? base.get("RVA024") : "");
		wsRequest.setRVA025(base.containsKey("RVA025") ? base.get("RVA025") : "");
		wsRequest.setRVA026(base.containsKey("RVA026") ? base.get("RVA026") : "");
		wsRequest.setRVA027(base.containsKey("RVA027") ? base.get("RVA027") : "");
		wsRequest.setRVA028(base.containsKey("RVA028") ? base.get("RVA028") : "");
		wsRequest.setRVA029(base.containsKey("RVA029") ? base.get("RVA029") : "");
		wsRequest.setRVA030(base.containsKey("RVA030") ? base.get("RVA030") : "");
		wsRequest.setRVA031(base.containsKey("RVA031") ? base.get("RVA031") : "");
		wsRequest.setRVA032(base.containsKey("RVA032") ? base.get("RVA032") : "");
		wsRequest.setRVA033(base.containsKey("RVA033") ? base.get("RVA033") : "");
		wsRequest.setRVA034(base.containsKey("RVA034") ? base.get("RVA034") : "");
		wsRequest.setRVA035(base.containsKey("RVA035") ? base.get("RVA035") : "");
		wsRequest.setRVA036(base.containsKey("RVA036") ? base.get("RVA036") : "");
		wsRequest.setRVA037(base.containsKey("RVA037") ? base.get("RVA037") : "");
		wsRequest.setRVA038(base.containsKey("RVA038") ? base.get("RVA038") : "");
		wsRequest.setRVA039(base.containsKey("RVA039") ? base.get("RVA039") : "");
		wsRequest.setRVA040(base.containsKey("RVA040") ? base.get("RVA040") : "");
		wsRequest.setRVA041(base.containsKey("RVA041") ? base.get("RVA041") : "");
		wsRequest.setRVA042(base.containsKey("RVA042") ? base.get("RVA042") : "");
		wsRequest.setRVA043(base.containsKey("RVA043") ? base.get("RVA043") : "");
		wsRequest.setRVA044(base.containsKey("RVA044") ? base.get("RVA044") : "");
		wsRequest.setRVA045(base.containsKey("RVA045") ? base.get("RVA045") : "");
		wsRequest.setRVA046(base.containsKey("RVA046") ? base.get("RVA046") : "");
		wsRequest.setRVA047(base.containsKey("RVA047") ? base.get("RVA047") : "");
		wsRequest.setRVA048(base.containsKey("RVA048") ? base.get("RVA048") : "");
		wsRequest.setRVA049(base.containsKey("RVA049") ? base.get("RVA049") : "");
		wsRequest.setRVA050(base.containsKey("RVA050") ? base.get("RVA050") : "");
		wsRequest.setRVA051(base.containsKey("RVA051") ? base.get("RVA051") : "");
		wsRequest.setRVA052(base.containsKey("RVA052") ? base.get("RVA052") : "");
		wsRequest.setRVA053(base.containsKey("RVA053") ? base.get("RVA053") : "");
		wsRequest.setRVA054(base.containsKey("RVA054") ? base.get("RVA054") : "");
		wsRequest.setRVA055(base.containsKey("RVA055") ? base.get("RVA055") : "");
		wsRequest.setRVA056(base.containsKey("RVA056") ? base.get("RVA056") : "");
		wsRequest.setRVA057(base.containsKey("RVA057") ? base.get("RVA057") : "");
		wsRequest.setRVA058(base.containsKey("RVA058") ? base.get("RVA058") : "");
		wsRequest.setRVA059(base.containsKey("RVA059") ? base.get("RVA059") : "");
		wsRequest.setRVA060(base.containsKey("RVA060") ? base.get("RVA060") : "");
		wsRequest.setRVA061(base.containsKey("RVA061") ? base.get("RVA061") : "");
		wsRequest.setRVA062(base.containsKey("RVA062") ? base.get("RVA062") : "");
		wsRequest.setRVA063(base.containsKey("RVA063") ? base.get("RVA063") : "");
		wsRequest.setRVA064(base.containsKey("RVA064") ? base.get("RVA064") : "");
		wsRequest.setRVA065(base.containsKey("RVA065") ? base.get("RVA065") : "");
		wsRequest.setRVA066(base.containsKey("RVA066") ? base.get("RVA066") : "");
		wsRequest.setRVA067(base.containsKey("RVA067") ? base.get("RVA067") : "");
		wsRequest.setRVA068(base.containsKey("RVA068") ? base.get("RVA068") : "");
		wsRequest.setRVA069(base.containsKey("RVA069") ? base.get("RVA069") : "");
		wsRequest.setRVA070(base.containsKey("RVA070") ? base.get("RVA070") : "");
		wsRequest.setRVA071(base.containsKey("RVA071") ? base.get("RVA071") : "");
		wsRequest.setRVA072(base.containsKey("RVA072") ? base.get("RVA072") : "");
		wsRequest.setRVA073(base.containsKey("RVA073") ? base.get("RVA073") : "");
		wsRequest.setRVA074(base.containsKey("RVA074") ? base.get("RVA074") : "");
		wsRequest.setRVA075(base.containsKey("RVA075") ? base.get("RVA075") : "");
		wsRequest.setRVA078(base.containsKey("RVA078") ? base.get("RVA078") : "");
		wsRequest.setRVA079(base.containsKey("RVA079") ? base.get("RVA079") : "");
		wsRequest.setRVA082(base.containsKey("RVA082") ? base.get("RVA082") : "");
		wsRequest.setRVA083(base.containsKey("RVA083") ? base.get("RVA083") : "");
		wsRequest.setRVA084(base.containsKey("RVA084") ? base.get("RVA084") : "");
		wsRequest.setRVA085(base.containsKey("RVA085") ? base.get("RVA085") : "");
		wsRequest.setRVA086(base.containsKey("RVA086") ? base.get("RVA086") : "");
		wsRequest.setRVA087(base.containsKey("RVA087") ? base.get("RVA087") : "");
		wsRequest.setRVA088(base.containsKey("RVA088") ? base.get("RVA088") : "");
		wsRequest.setRVA089(base.containsKey("RVA089") ? base.get("RVA089") : "");
		wsRequest.setRVA090(base.containsKey("RVA090") ? base.get("RVA090") : "");
		wsRequest.setRVA091(base.containsKey("RVA091") ? base.get("RVA091") : "");
		wsRequest.setRVA092(base.containsKey("RVA092") ? base.get("RVA092") : "");
		wsRequest.setRVA093(base.containsKey("RVA093") ? base.get("RVA093") : "");
		wsRequest.setRVA094(base.containsKey("RVA094") ? base.get("RVA094") : "");
		wsRequest.setRVA095(base.containsKey("RVA095") ? base.get("RVA095") : "");
		wsRequest.setRVA096(base.containsKey("RVA096") ? base.get("RVA096") : "");
		wsRequest.setRVA097(base.containsKey("RVA097") ? base.get("RVA097") : "");
		wsRequest.setRVA098(base.containsKey("RVA098") ? base.get("RVA098") : "");
		wsRequest.setRVA099(base.containsKey("RVA099") ? base.get("RVA099") : "");

		// Esclarecer como formatar os campos que faltam aqui...

		wsRequest.setRVA104(base.containsKey("RVA104") ? base.get("RVA104") : "");
		wsRequest.setRVA105(base.containsKey("RVA105") ? base.get("RVA105") : "");
		wsRequest.setRVA106(base.containsKey("RVA106") ? base.get("RVA106") : "");
		wsRequest.setRVA107(base.containsKey("RVA107") ? base.get("RVA107") : "");
		wsRequest.setRVA108(base.containsKey("RVA108") ? base.get("RVA108") : "");
		wsRequest.setRVA109(base.containsKey("RVA109") ? base.get("RVA109") : "");
		wsRequest.setRVA110(base.containsKey("RVA110") ? base.get("RVA110") : "");
		wsRequest.setRVA111(base.containsKey("RVA111") ? base.get("RVA111") : "");
		wsRequest.setRVA112(base.containsKey("RVA112") ? base.get("RVA112") : "");
		wsRequest.setRVA113(base.containsKey("RVA113") ? base.get("RVA113") : "");
		wsRequest.setRVA114(base.containsKey("RVA114") ? base.get("RVA114") : "");
		wsRequest.setRVA115(base.containsKey("RVA115") ? base.get("RVA115") : "");
		wsRequest.setRVA116(base.containsKey("RVA116") ? base.get("RVA116") : "");
		wsRequest.setRVA117(base.containsKey("RVA117") ? base.get("RVA117") : "");
		wsRequest.setRVA118(base.containsKey("RVA118") ? base.get("RVA118") : "");
		wsRequest.setRVA119(base.containsKey("RVA119") ? base.get("RVA119") : "");
		wsRequest.setRVA120(base.containsKey("RVA120") ? base.get("RVA120") : "");
		wsRequest.setRVA121(base.containsKey("RVA121") ? base.get("RVA121") : "");

		authBean.getViaHeader().setCodServico("RA704");
		authBean.setUuid(uuid);

		// Formata Header
		wsRequest.setViaHeader(authBean.getViaHeader());

		session.setAttribute("RA704Request", wsRequest);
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

	
	public  RA339Response PesoFaturaRVAUpd(HttpServletRequest request) {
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
		RA339Request wsRequest = new RA339Request();
		wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
		wsRequest.setVERSAO(request.getParameter("VERSAO") == null? "" : request.getParameter("VERSAO"));
		wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") == null? "" : request.getParameter("EXERCICIO"));
		wsRequest.setINDICE("000;001;002;003;");
		wsRequest.setNOME(pesoFaturacao.containsKey("465") ? pesoFaturacao.get("465") : "");
		wsRequest.setPESO(pesoFaturacao.containsKey("466") ? pesoFaturacao.get("466") : "");

		authBean.getViaHeader().setCodServico("RA339");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_339 ws = new RAWebServices_339();
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		RA339Response wsResponse = ws.RA339_PesoFaturacaoRVAUpdate(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA339Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA339Request().getViaHeader());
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
	
	public  RA319Response DistCapitalRVAUpdate(HttpServletRequest request) {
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
		RA319Request wsRequest = new RA319Request();
		wsRequest.setCIF(request.getSession().getAttribute("cli-cif").toString());
		wsRequest.setVERSAO(request.getParameter("VERSAO") == null? "" : request.getParameter("VERSAO"));
		wsRequest.setEXERCICIO(request.getParameter("EXERCICIO") == null? "" : request.getParameter("EXERCICIO"));
		wsRequest.setINDICE("000;001;002;003;");
		wsRequest.setNOME(distribuicaoCapital.containsKey("407") ? distribuicaoCapital.get("407") : "");
		wsRequest.setCAPSOCIAL(distribuicaoCapital.containsKey("408") ? distribuicaoCapital.get("408") : "");
		wsRequest.setCLIENTEBIM(distribuicaoCapital.containsKey("409") ? distribuicaoCapital.get("409") : "");
		wsRequest.setDATA(distribuicaoCapital.containsKey("410") ? distribuicaoCapital.get("410") : "");

		authBean.getViaHeader().setCodServico("RA319");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_319 ws = new RAWebServices_319();
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		RA319Response wsResponse = ws.RA319_DistribCapitalRVAUpdate(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA319Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader:  {} ", uuid, CLASS_NAME, wsResponse.getRA319Request().getViaHeader());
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


	
	public  RA359Response PesoFaturaPercentRVAUpd(HttpServletRequest request) {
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
		wsRequest.setINDICE("000;001;002;003;");
		wsRequest.setNOME(pesoFaturacaoPercentual.containsKey("469") ? pesoFaturacaoPercentual.get("469") : "");
		wsRequest.setPESO(pesoFaturacaoPercentual.containsKey("470") ? pesoFaturacaoPercentual.get("470") : "");

		authBean.getViaHeader().setCodServico("RA359");
		wsRequest.setViaHeader(authBean.getViaHeader());
		RAWebServices_359 ws = new RAWebServices_359();
		logger.debug("{}  [{}]  Request : {}  ", uuid, CLASS_NAME, wsRequest);
		RA359Response wsResponse = ws.RA359_PesoFaturacaoPercentRVAUpdate(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA359Request().getViaHeader());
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

	private void guardarRVA(HttpSession session, RA704Request wsRequest) {
		logger.trace("{}  [{}] chamaAS400 Start", uuid, CLASS_NAME);
		Sessao authBean = (Sessao) session.getAttribute("Login");
		RAWebServices_704 ws = new RAWebServices_704();
		logger.debug("{}  [{}] Request :  {}  ", uuid, CLASS_NAME, wsRequest);
		RA704Response wsResponse = ws.RA704_GravarRVA(coreSys,
				paramsLocation, uuid, ServiceCodes.WS_VERSION, wsRequest);
		authBean.setViaHeader(wsResponse.getRA704Request().getViaHeader());
		logger.debug("{}  [{}] VIAHeader: {}  ", uuid, CLASS_NAME, wsResponse.getRA704Request().getViaHeader());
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
			session.setAttribute("RA704Response", wsResponse);
		}

		session.setAttribute("Login", authBean);

		

		logger.trace("{}  [{}]chamaAS400 End", uuid, CLASS_NAME);
	}

}
