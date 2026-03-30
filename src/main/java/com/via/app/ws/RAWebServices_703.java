package com.via.app.ws;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;
import javax.ws.rs.core.Response;



import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import com.via.app.ws.message.requests.RA703RequestHeader;
import com.via.app.ws.message.requests.RA703Request;
import com.via.app.ws.message.responses.RA703Response_Header;
import com.via.app.ws.message.responses.RA703Response;
import com.via.app.ws.message.responses.RA703Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA703;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_703 {

    public RAWebServices_703(){
    }

	public RA703Response RA703_ValidarRVA(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,RA703Request request) {
		boolean hasError = false;
		ErrorHeader errorHeader = new ErrorHeader();
		

		// Parametros do header
		String sNrCliente = request.getViaHeader().getNrCliente();
		String sLogin = request.getViaHeader().getLogin();
		String sOrigem = request.getViaHeader().getOrigem();
		String sCpais = "";
		String sSessao = request.getViaHeader().getSessao();
		String sCidioma = request.getViaHeader().getCodigoPais();
		String sCIndicativo = request.getViaHeader().getIndicativo();
		String sCcanal = request.getViaHeader().getCanal();
		String dDoperacao = request.getViaHeader().getData();
		String hHoperacao = request.getViaHeader().getHora();
		String sCodServico = request.getViaHeader().getCodServico();
		String sNomeCliente = request.getViaHeader().getNomeCliente();
		String sCTipoAplic = request.getViaHeader().getTipoAplicacao();
		String sToken = request.getViaHeader().getToken();
		//FT 2018-06-18
		String os = request.getViaHeader().getDevices();
		String appVersion = request.getViaHeader().getAppVersion();
		//END FT
		
        ErrorItem errorItem;
        RA703 cRA703 = new RA703(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA703Response response = new RA703Response();
        RA703Output output = new RA703Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sCAE = "";
        String sTEMPLATE = "";
        String sESTADO = "";
        String sRVA000 = "";
        String sRVA001 = "";
        String sRVA002 = "";
        String sRVA003 = "";
        String sRVA008 = "";
        String sRVA009 = "";
        String sRVA010 = "";
        String sRVA011 = "";
        String sRVA012 = "";
        String sRVA013 = "";
        String sRVA014 = "";
        String sRVA015 = "";
        String sRVA016 = "";
        String sRVA017 = "";
        String sRVA018 = "";
        String sRVA019 = "";
        String sRVA020 = "";
        String sRVA021 = "";
        String sRVA022 = "";
        String sRVA023 = "";
        String sRVA024 = "";
        String sRVA025 = "";
        String sRVA026 = "";
        String sRVA027 = "";
        String sRVA028 = "";
        String sRVA029 = "";
        String sRVA030 = "";
        String sRVA031 = "";
        String sRVA032 = "";
        String sRVA033 = "";
        String sRVA034 = "";
        String sRVA035 = "";
        String sRVA036 = "";
        String sRVA037 = "";
        String sRVA038 = "";
        String sRVA039 = "";
        String sRVA040 = "";
        String sRVA041 = "";
        String sRVA042 = "";
        String sRVA043 = "";
        String sRVA044 = "";
        String sRVA045 = "";
        String sRVA046 = "";
        String sRVA047 = "";
        String sRVA048 = "";
        String sRVA049 = "";
        String sRVA050 = "";
        String sRVA051 = "";
        String sRVA052 = "";
        String sRVA053 = "";
        String sRVA054 = "";
        String sRVA055 = "";
        String sRVA056 = "";
        String sRVA057 = "";
        String sRVA058 = "";
        String sRVA059 = "";
        String sRVA060 = "";
        String sRVA061 = "";
        String sRVA062 = "";
        String sRVA063 = "";
        String sRVA064 = "";
        String sRVA065 = "";
        String sRVA066 = "";
        String sRVA067 = "";
        String sRVA068 = "";
        String sRVA069 = "";
        String sRVA070 = "";
        String sRVA071 = "";
        String sRVA072 = "";
        String sRVA073 = "";
        String sRVA074 = "";
        String sRVA075 = "";
        String sRVA078 = "";
        String sRVA079 = "";
        String sRVA082 = "";
        String sRVA083 = "";
        String sRVA084 = "";
        String sRVA085 = "";
        String sRVA086 = "";
        String sRVA087 = "";
        String sRVA088 = "";
        String sRVA089 = "";
        String sRVA090 = "";
        String sRVA091 = "";
        String sRVA092 = "";
        String sRVA093 = "";
        String sRVA094 = "";
        String sRVA095 = "";
        String sRVA096 = "";
        String sRVA097 = "";
        String sRVA098 = "";
        String sRVA099 = "";
        String sRVA100 = "";
        String sRVA101 = "";
        String sRVA102 = "";
        String sRVA103 = "";
        String sRVA104 = "";
        String sRVA105 = "";
        String sRVA106 = "";
        String sRVA107 = "";
        String sRVA108 = "";
        String sRVA109 = "";
        String sRVA110 = "";
        String sRVA111 = "";
        String sRVA112 = "";
        String sRVA113 = "";
        String sRVA114 = "";
        String sRVA115 = "";
        String sRVA116 = "";
        String sRVA117 = "";
        String sRVA118 = "";
        String sRVA119 = "";
        String sRVA120 = "";
        String sRVA121 = "";

		//FT 2018-06-18
        //Director
        cRA703.VIAL4000().setOS(os);
        cRA703.VIAL4000().setWSVERSION(wsVersion);
		cRA703.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sCAE = request.getCAE().trim() ;
    sTEMPLATE = request.getTEMPLATE().trim() ;
    sESTADO = request.getESTADO().trim() ;
    sRVA000 = request.getRVA000().trim() ;
    sRVA001 = request.getRVA001().trim() ;
    sRVA002 = request.getRVA002().trim() ;
    sRVA003 = request.getRVA003().trim() ;
    sRVA008 = request.getRVA008().trim() ;
    sRVA009 = request.getRVA009().trim() ;
    sRVA010 = request.getRVA010().trim() ;
    sRVA011 = request.getRVA011().trim() ;
    sRVA012 = request.getRVA012().trim() ;
    sRVA013 = request.getRVA013().trim() ;
    sRVA014 = request.getRVA014().trim() ;
    sRVA015 = request.getRVA015().trim() ;
    sRVA016 = request.getRVA016().trim() ;
    sRVA017 = request.getRVA017().trim() ;
    sRVA018 = request.getRVA018().trim() ;
    sRVA019 = request.getRVA019().trim() ;
    sRVA020 = request.getRVA020().trim() ;
    sRVA021 = request.getRVA021().trim() ;
    sRVA022 = request.getRVA022().trim() ;
    sRVA023 = request.getRVA023().trim() ;
    sRVA024 = request.getRVA024().trim() ;
    sRVA025 = request.getRVA025().trim() ;
    sRVA026 = request.getRVA026().trim() ;
    sRVA027 = request.getRVA027().trim() ;
    sRVA028 = request.getRVA028().trim() ;
    sRVA029 = request.getRVA029().trim() ;
    sRVA030 = request.getRVA030().trim() ;
    sRVA031 = request.getRVA031().trim() ;
    sRVA032 = request.getRVA032().trim() ;
    sRVA033 = request.getRVA033().trim() ;
    sRVA034 = request.getRVA034().trim() ;
    sRVA035 = request.getRVA035().trim() ;
    sRVA036 = request.getRVA036().trim() ;
    sRVA037 = request.getRVA037().trim() ;
    sRVA038 = request.getRVA038().trim() ;
    sRVA039 = request.getRVA039().trim() ;
    sRVA040 = request.getRVA040().trim() ;
    sRVA041 = request.getRVA041().trim() ;
    sRVA042 = request.getRVA042().trim() ;
    sRVA043 = request.getRVA043().trim() ;
    sRVA044 = request.getRVA044().trim() ;
    sRVA045 = request.getRVA045().trim() ;
    sRVA046 = request.getRVA046().trim() ;
    sRVA047 = request.getRVA047().trim() ;
    sRVA048 = request.getRVA048().trim() ;
    sRVA049 = request.getRVA049().trim() ;
    sRVA050 = request.getRVA050().trim() ;
    sRVA051 = request.getRVA051().trim() ;
    sRVA052 = request.getRVA052().trim() ;
    sRVA053 = request.getRVA053().trim() ;
    sRVA054 = request.getRVA054().trim() ;
    sRVA055 = request.getRVA055().trim() ;
    sRVA056 = request.getRVA056().trim() ;
    sRVA057 = request.getRVA057().trim() ;
    sRVA058 = request.getRVA058().trim() ;
    sRVA059 = request.getRVA059().trim() ;
    sRVA060 = request.getRVA060().trim() ;
    sRVA061 = request.getRVA061().trim() ;
    sRVA062 = request.getRVA062().trim() ;
    sRVA063 = request.getRVA063().trim() ;
    sRVA064 = request.getRVA064().trim() ;
    sRVA065 = request.getRVA065().trim() ;
    sRVA066 = request.getRVA066().trim() ;
    sRVA067 = request.getRVA067().trim() ;
    sRVA068 = request.getRVA068().trim() ;
    sRVA069 = request.getRVA069().trim() ;
    sRVA070 = request.getRVA070().trim() ;
    sRVA071 = request.getRVA071().trim() ;
    sRVA072 = request.getRVA072().trim() ;
    sRVA073 = request.getRVA073().trim() ;
    sRVA074 = request.getRVA074().trim() ;
    sRVA075 = request.getRVA075().trim() ;
    sRVA078 = request.getRVA078().trim() ;
    sRVA079 = request.getRVA079().trim() ;
    sRVA082 = request.getRVA082().trim() ;
    sRVA083 = request.getRVA083().trim() ;
    sRVA084 = request.getRVA084().trim() ;
    sRVA085 = request.getRVA085().trim() ;
    sRVA086 = request.getRVA086().trim() ;
    sRVA087 = request.getRVA087().trim() ;
    sRVA088 = request.getRVA088().trim() ;
    sRVA089 = request.getRVA089().trim() ;
    sRVA090 = request.getRVA090().trim() ;
    sRVA091 = request.getRVA091().trim() ;
    sRVA092 = request.getRVA092().trim() ;
    sRVA093 = request.getRVA093().trim() ;
    sRVA094 = request.getRVA094().trim() ;
    sRVA095 = request.getRVA095().trim() ;
    sRVA096 = request.getRVA096().trim() ;
    sRVA097 = request.getRVA097().trim() ;
    sRVA098 = request.getRVA098().trim() ;
    sRVA099 = request.getRVA099().trim() ;
    sRVA100 = request.getRVA100().trim() ;
    sRVA101 = request.getRVA101().trim() ;
    sRVA102 = request.getRVA102().trim() ;
    sRVA103 = request.getRVA103().trim() ;
    sRVA104 = request.getRVA104().trim() ;
    sRVA105 = request.getRVA105().trim() ;
    sRVA106 = request.getRVA106().trim() ;
    sRVA107 = request.getRVA107().trim() ;
    sRVA108 = request.getRVA108().trim() ;
    sRVA109 = request.getRVA109().trim() ;
    sRVA110 = request.getRVA110().trim() ;
    sRVA111 = request.getRVA111().trim() ;
    sRVA112 = request.getRVA112().trim() ;
    sRVA113 = request.getRVA113().trim() ;
    sRVA114 = request.getRVA114().trim() ;
    sRVA115 = request.getRVA115().trim() ;
    sRVA116 = request.getRVA116().trim() ;
    sRVA117 = request.getRVA117().trim() ;
    sRVA118 = request.getRVA118().trim() ;
    sRVA119 = request.getRVA119().trim() ;
    sRVA120 = request.getRVA120().trim() ;
    sRVA121 = request.getRVA121().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA703.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sCAE,sTEMPLATE,sESTADO,sRVA000,sRVA001,sRVA002,sRVA003,sRVA008,sRVA009,sRVA010,sRVA011,sRVA012,sRVA013,sRVA014,sRVA015,sRVA016,sRVA017,sRVA018,sRVA019,sRVA020,sRVA021,sRVA022,sRVA023,sRVA024,sRVA025,sRVA026,sRVA027,sRVA028,sRVA029,sRVA030,sRVA031,sRVA032,sRVA033,sRVA034,sRVA035,sRVA036,sRVA037,sRVA038,sRVA039,sRVA040,sRVA041,sRVA042,sRVA043,sRVA044,sRVA045,sRVA046,sRVA047,sRVA048,sRVA049,sRVA050,sRVA051,sRVA052,sRVA053,sRVA054,sRVA055,sRVA056,sRVA057,sRVA058,sRVA059,sRVA060,sRVA061,sRVA062,sRVA063,sRVA064,sRVA065,sRVA066,sRVA067,sRVA068,sRVA069,sRVA070,sRVA071,sRVA072,sRVA073,sRVA074,sRVA075,sRVA078,sRVA079,sRVA082,sRVA083,sRVA084,sRVA085,sRVA086,sRVA087,sRVA088,sRVA089,sRVA090,sRVA091,sRVA092,sRVA093,sRVA094,sRVA095,sRVA096,sRVA097,sRVA098,sRVA099,sRVA100,sRVA101,sRVA102,sRVA103,sRVA104,sRVA105,sRVA106,sRVA107,sRVA108,sRVA109,sRVA110,sRVA111,sRVA112,sRVA113,sRVA114,sRVA115,sRVA116,sRVA117,sRVA118,sRVA119,sRVA120,sRVA121,
								cErrors);
			
			if (cRA703.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA703.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA703.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA703.OutputMessage().VERSAO().trim());
                output.setCAE(cRA703.OutputMessage().CAE().trim());
                output.setTEMPLATE(cRA703.OutputMessage().TEMPLATE().trim());
                output.setESTADO(cRA703.OutputMessage().ESTADO().trim());
                output.setRVA000(cRA703.OutputMessage().RVA000().trim());
                output.setRVA001(cRA703.OutputMessage().RVA001().trim());
                output.setRVA002(cRA703.OutputMessage().RVA002().trim());
                output.setRVA003(cRA703.OutputMessage().RVA003().trim());
                output.setRVA008(cRA703.OutputMessage().RVA008().trim());
                output.setRVA009(cRA703.OutputMessage().RVA009().trim());
                output.setRVA010(cRA703.OutputMessage().RVA010().trim());
                output.setRVA011(cRA703.OutputMessage().RVA011().trim());
                output.setRVA012(cRA703.OutputMessage().RVA012().trim());
                output.setRVA013(cRA703.OutputMessage().RVA013().trim());
                output.setRVA014(cRA703.OutputMessage().RVA014().trim());
                output.setRVA015(cRA703.OutputMessage().RVA015().trim());
                output.setRVA016(cRA703.OutputMessage().RVA016().trim());
                output.setRVA017(cRA703.OutputMessage().RVA017().trim());
                output.setRVA018(cRA703.OutputMessage().RVA018().trim());
                output.setRVA019(cRA703.OutputMessage().RVA019().trim());
                output.setRVA020(cRA703.OutputMessage().RVA020().trim());
                output.setRVA021(cRA703.OutputMessage().RVA021().trim());
                output.setRVA022(cRA703.OutputMessage().RVA022().trim());
                output.setRVA023(cRA703.OutputMessage().RVA023().trim());
                output.setRVA024(cRA703.OutputMessage().RVA024().trim());
                output.setRVA025(cRA703.OutputMessage().RVA025().trim());
                output.setRVA026(cRA703.OutputMessage().RVA026().trim());
                output.setRVA027(cRA703.OutputMessage().RVA027().trim());
                output.setRVA028(cRA703.OutputMessage().RVA028().trim());
                output.setRVA029(cRA703.OutputMessage().RVA029().trim());
                output.setRVA030(cRA703.OutputMessage().RVA030().trim());
                output.setRVA031(cRA703.OutputMessage().RVA031().trim());
                output.setRVA032(cRA703.OutputMessage().RVA032().trim());
                output.setRVA033(cRA703.OutputMessage().RVA033().trim());
                output.setRVA034(cRA703.OutputMessage().RVA034().trim());
                output.setRVA035(cRA703.OutputMessage().RVA035().trim());
                output.setRVA036(cRA703.OutputMessage().RVA036().trim());
                output.setRVA037(cRA703.OutputMessage().RVA037().trim());
                output.setRVA038(cRA703.OutputMessage().RVA038().trim());
                output.setRVA039(cRA703.OutputMessage().RVA039().trim());
                output.setRVA040(cRA703.OutputMessage().RVA040().trim());
                output.setRVA041(cRA703.OutputMessage().RVA041().trim());
                output.setRVA042(cRA703.OutputMessage().RVA042().trim());
                output.setRVA043(cRA703.OutputMessage().RVA043().trim());
                output.setRVA044(cRA703.OutputMessage().RVA044().trim());
                output.setRVA045(cRA703.OutputMessage().RVA045().trim());
                output.setRVA046(cRA703.OutputMessage().RVA046().trim());
                output.setRVA047(cRA703.OutputMessage().RVA047().trim());
                output.setRVA048(cRA703.OutputMessage().RVA048().trim());
                output.setRVA049(cRA703.OutputMessage().RVA049().trim());
                output.setRVA050(cRA703.OutputMessage().RVA050().trim());
                output.setRVA051(cRA703.OutputMessage().RVA051().trim());
                output.setRVA052(cRA703.OutputMessage().RVA052().trim());
                output.setRVA053(cRA703.OutputMessage().RVA053().trim());
                output.setRVA054(cRA703.OutputMessage().RVA054().trim());
                output.setRVA055(cRA703.OutputMessage().RVA055().trim());
                output.setRVA056(cRA703.OutputMessage().RVA056().trim());
                output.setRVA057(cRA703.OutputMessage().RVA057().trim());
                output.setRVA058(cRA703.OutputMessage().RVA058().trim());
                output.setRVA059(cRA703.OutputMessage().RVA059().trim());
                output.setRVA060(cRA703.OutputMessage().RVA060().trim());
                output.setRVA061(cRA703.OutputMessage().RVA061().trim());
                output.setRVA062(cRA703.OutputMessage().RVA062().trim());
                output.setRVA063(cRA703.OutputMessage().RVA063().trim());
                output.setRVA064(cRA703.OutputMessage().RVA064().trim());
                output.setRVA065(cRA703.OutputMessage().RVA065().trim());
                output.setRVA066(cRA703.OutputMessage().RVA066().trim());
                output.setRVA067(cRA703.OutputMessage().RVA067().trim());
                output.setRVA068(cRA703.OutputMessage().RVA068().trim());
                output.setRVA069(cRA703.OutputMessage().RVA069().trim());
                output.setRVA070(cRA703.OutputMessage().RVA070().trim());
                output.setRVA071(cRA703.OutputMessage().RVA071().trim());
                output.setRVA072(cRA703.OutputMessage().RVA072().trim());
                output.setRVA073(cRA703.OutputMessage().RVA073().trim());
                output.setRVA074(cRA703.OutputMessage().RVA074().trim());
                output.setRVA075(cRA703.OutputMessage().RVA075().trim());
                output.setRVA078(cRA703.OutputMessage().RVA078().trim());
                output.setRVA079(cRA703.OutputMessage().RVA079().trim());
                output.setRVA082(cRA703.OutputMessage().RVA082().trim());
                output.setRVA083(cRA703.OutputMessage().RVA083().trim());
                output.setRVA084(cRA703.OutputMessage().RVA084().trim());
                output.setRVA085(cRA703.OutputMessage().RVA085().trim());
                output.setRVA086(cRA703.OutputMessage().RVA086().trim());
                output.setRVA087(cRA703.OutputMessage().RVA087().trim());
                output.setRVA088(cRA703.OutputMessage().RVA088().trim());
                output.setRVA089(cRA703.OutputMessage().RVA089().trim());
                output.setRVA090(cRA703.OutputMessage().RVA090().trim());
                output.setRVA091(cRA703.OutputMessage().RVA091().trim());
                output.setRVA092(cRA703.OutputMessage().RVA092().trim());
                output.setRVA093(cRA703.OutputMessage().RVA093().trim());
                output.setRVA094(cRA703.OutputMessage().RVA094().trim());
                output.setRVA095(cRA703.OutputMessage().RVA095().trim());
                output.setRVA096(cRA703.OutputMessage().RVA096().trim());
                output.setRVA097(cRA703.OutputMessage().RVA097().trim());
                output.setRVA098(cRA703.OutputMessage().RVA098().trim());
                output.setRVA099(cRA703.OutputMessage().RVA099().trim());
                output.setRVA100(cRA703.OutputMessage().RVA100().trim());
                output.setRVA101(cRA703.OutputMessage().RVA101().trim());
                output.setRVA102(cRA703.OutputMessage().RVA102().trim());
                output.setRVA103(cRA703.OutputMessage().RVA103().trim());
                output.setRVA104(cRA703.OutputMessage().RVA104().trim());
                output.setRVA105(cRA703.OutputMessage().RVA105().trim());
                output.setRVA106(cRA703.OutputMessage().RVA106().trim());
                output.setRVA107(cRA703.OutputMessage().RVA107().trim());
                output.setRVA108(cRA703.OutputMessage().RVA108().trim());
                output.setRVA109(cRA703.OutputMessage().RVA109().trim());
                output.setRVA110(cRA703.OutputMessage().RVA110().trim());
                output.setRVA111(cRA703.OutputMessage().RVA111().trim());
                output.setRVA112(cRA703.OutputMessage().RVA112().trim());
                output.setRVA113(cRA703.OutputMessage().RVA113().trim());
                output.setRVA114(cRA703.OutputMessage().RVA114().trim());
                output.setRVA115(cRA703.OutputMessage().RVA115().trim());
                output.setRVA116(cRA703.OutputMessage().RVA116().trim());
                output.setRVA117(cRA703.OutputMessage().RVA117().trim());
                output.setRVA118(cRA703.OutputMessage().RVA118().trim());
                output.setRVA119(cRA703.OutputMessage().RVA119().trim());
                output.setRVA120(cRA703.OutputMessage().RVA120().trim());
                output.setRVA121(cRA703.OutputMessage().RVA121().trim());

				
				if(!cErrors.isEmpty()){
						 for (int i = 0; i < cErrors.size(); i++) {
						    errorItem = (ErrorItem)cErrors.get(i);
						    if (errorItem.HasError()) {
								// Tratar Error
								hasError = true;
								
								if (!errorItem.FieldName().equals("ARCHITECTURE")){
									Status status = new Status();
									status.setErrorField(errorItem.FieldName());
									status.setErrorCode(errorItem.Application() + String.valueOf(errorItem.ErrorCode()));
									status.setErrorMsg(errorItem.AuxiliaryInformation1());
									listStatus.add(status);
								}
							}
						}
					}
					
				
			}else{
					hasError=true;
				
					if(!cErrors.isEmpty()){
						 for (int i = 0; i < cErrors.size(); i++) {
						    errorItem = (ErrorItem)cErrors.get(i);
						    if (errorItem.HasError()) {
								// Tratar Error
								if (!errorItem.FieldName().equals("ARCHITECTURE")){
									Status status = new Status();
									status.setErrorField(errorItem.FieldName());
									status.setErrorCode(errorItem.Application() + String.valueOf(errorItem.ErrorCode()));
									status.setErrorMsg(errorItem.AuxiliaryInformation1());
									listStatus.add(status);
								}
							}
						}
					}
			}
		
			viaHeader viaHeader = request.getViaHeader();
			viaHeader.setIndicativo(cRA703.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA703.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA703.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA703.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA703.VIAL4000().getSESSION());
			viaHeader.setToken(cRA703.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA703.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA703.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA703.VIAL4000().getCAPLIC()+cRA703.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA703.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA703Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA703Request(request);
		
	    return response;
    }
		
		
}

