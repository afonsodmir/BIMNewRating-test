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

import com.via.app.ws.message.requests.RA702RequestHeader;
import com.via.app.ws.message.requests.RA702Request;
import com.via.app.ws.message.responses.RA702Response_Header;
import com.via.app.ws.message.responses.RA702Response;
import com.via.app.ws.message.responses.RA702Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA702;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_702 {
    public RAWebServices_702(){
    }

	public RA702Response RA702_ConsultaRVA(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,RA702Request request) {
		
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
        RA702 cRA702 = new RA702(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA702Response response = new RA702Response();
        RA702Output output = new RA702Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sCAE = "";
        String sTEMPLATE = "";
        String sESTADO = "";

		//FT 2018-06-18
        //Director
        cRA702.VIAL4000().setOS(os);
        cRA702.VIAL4000().setWSVERSION(wsVersion);
		cRA702.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sCAE = request.getCAE().trim() ;
    sTEMPLATE = request.getTEMPLATE().trim() ;
    sESTADO = request.getESTADO().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA702.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sCAE,sTEMPLATE,sESTADO,
								cErrors);
			
			if (cRA702.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA702.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA702.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA702.OutputMessage().VERSAO().trim());
                output.setCAE(cRA702.OutputMessage().CAE().trim());
                output.setTEMPLATE(cRA702.OutputMessage().TEMPLATE().trim());
                output.setESTADO(cRA702.OutputMessage().ESTADO().trim());
                output.setRVA000(cRA702.OutputMessage().RVA000().trim());
                output.setRVA001(cRA702.OutputMessage().RVA001().trim());
                output.setRVA002(cRA702.OutputMessage().RVA002().trim());
                output.setRVA003(cRA702.OutputMessage().RVA003().trim());
                output.setRVA008(cRA702.OutputMessage().RVA008().trim());
                output.setRVA009(cRA702.OutputMessage().RVA009().trim());
                output.setRVA010(cRA702.OutputMessage().RVA010().trim());
                output.setRVA011(cRA702.OutputMessage().RVA011().trim());
                output.setRVA012(cRA702.OutputMessage().RVA012().trim());
                output.setRVA013(cRA702.OutputMessage().RVA013().trim());
                output.setRVA014(cRA702.OutputMessage().RVA014().trim());
                output.setRVA015(cRA702.OutputMessage().RVA015().trim());
                output.setRVA016(cRA702.OutputMessage().RVA016().trim());
                output.setRVA017(cRA702.OutputMessage().RVA017().trim());
                output.setRVA018(cRA702.OutputMessage().RVA018().trim());
                output.setRVA019(cRA702.OutputMessage().RVA019().trim());
                output.setRVA020(cRA702.OutputMessage().RVA020().trim());
                output.setRVA021(cRA702.OutputMessage().RVA021().trim());
                output.setRVA022(cRA702.OutputMessage().RVA022().trim());
                output.setRVA023(cRA702.OutputMessage().RVA023().trim());
                output.setRVA024(cRA702.OutputMessage().RVA024().trim());
                output.setRVA025(cRA702.OutputMessage().RVA025().trim());
                output.setRVA026(cRA702.OutputMessage().RVA026().trim());
                output.setRVA027(cRA702.OutputMessage().RVA027().trim());
                output.setRVA028(cRA702.OutputMessage().RVA028().trim());
                output.setRVA029(cRA702.OutputMessage().RVA029().trim());
                output.setRVA030(cRA702.OutputMessage().RVA030().trim());
                output.setRVA031(cRA702.OutputMessage().RVA031().trim());
                output.setRVA032(cRA702.OutputMessage().RVA032().trim());
                output.setRVA033(cRA702.OutputMessage().RVA033().trim());
                output.setRVA034(cRA702.OutputMessage().RVA034().trim());
                output.setRVA035(cRA702.OutputMessage().RVA035().trim());
                output.setRVA036(cRA702.OutputMessage().RVA036().trim());
                output.setRVA037(cRA702.OutputMessage().RVA037().trim());
                output.setRVA038(cRA702.OutputMessage().RVA038().trim());
                output.setRVA039(cRA702.OutputMessage().RVA039().trim());
                output.setRVA040(cRA702.OutputMessage().RVA040().trim());
                output.setRVA041(cRA702.OutputMessage().RVA041().trim());
                output.setRVA042(cRA702.OutputMessage().RVA042().trim());
                output.setRVA043(cRA702.OutputMessage().RVA043().trim());
                output.setRVA044(cRA702.OutputMessage().RVA044().trim());
                output.setRVA045(cRA702.OutputMessage().RVA045().trim());
                output.setRVA046(cRA702.OutputMessage().RVA046().trim());
                output.setRVA047(cRA702.OutputMessage().RVA047().trim());
                output.setRVA048(cRA702.OutputMessage().RVA048().trim());
                output.setRVA049(cRA702.OutputMessage().RVA049().trim());
                output.setRVA050(cRA702.OutputMessage().RVA050().trim());
                output.setRVA051(cRA702.OutputMessage().RVA051().trim());
                output.setRVA052(cRA702.OutputMessage().RVA052().trim());
                output.setRVA053(cRA702.OutputMessage().RVA053().trim());
                output.setRVA054(cRA702.OutputMessage().RVA054().trim());
                output.setRVA055(cRA702.OutputMessage().RVA055().trim());
                output.setRVA056(cRA702.OutputMessage().RVA056().trim());
                output.setRVA057(cRA702.OutputMessage().RVA057().trim());
                output.setRVA058(cRA702.OutputMessage().RVA058().trim());
                output.setRVA059(cRA702.OutputMessage().RVA059().trim());
                output.setRVA060(cRA702.OutputMessage().RVA060().trim());
                output.setRVA061(cRA702.OutputMessage().RVA061().trim());
                output.setRVA062(cRA702.OutputMessage().RVA062().trim());
                output.setRVA063(cRA702.OutputMessage().RVA063().trim());
                output.setRVA064(cRA702.OutputMessage().RVA064().trim());
                output.setRVA065(cRA702.OutputMessage().RVA065().trim());
                output.setRVA066(cRA702.OutputMessage().RVA066().trim());
                output.setRVA067(cRA702.OutputMessage().RVA067().trim());
                output.setRVA068(cRA702.OutputMessage().RVA068().trim());
                output.setRVA069(cRA702.OutputMessage().RVA069().trim());
                output.setRVA070(cRA702.OutputMessage().RVA070().trim());
                output.setRVA071(cRA702.OutputMessage().RVA071().trim());
                output.setRVA072(cRA702.OutputMessage().RVA072().trim());
                output.setRVA073(cRA702.OutputMessage().RVA073().trim());
                output.setRVA074(cRA702.OutputMessage().RVA074().trim());
                output.setRVA075(cRA702.OutputMessage().RVA075().trim());
                output.setRVA078(cRA702.OutputMessage().RVA078().trim());
                output.setRVA079(cRA702.OutputMessage().RVA079().trim());
                output.setRVA082(cRA702.OutputMessage().RVA082().trim());
                output.setRVA083(cRA702.OutputMessage().RVA083().trim());
                output.setRVA084(cRA702.OutputMessage().RVA084().trim());
                output.setRVA085(cRA702.OutputMessage().RVA085().trim());
                output.setRVA086(cRA702.OutputMessage().RVA086().trim());
                output.setRVA087(cRA702.OutputMessage().RVA087().trim());
                output.setRVA088(cRA702.OutputMessage().RVA088().trim());
                output.setRVA089(cRA702.OutputMessage().RVA089().trim());
                output.setRVA090(cRA702.OutputMessage().RVA090().trim());
                output.setRVA091(cRA702.OutputMessage().RVA091().trim());
                output.setRVA092(cRA702.OutputMessage().RVA092().trim());
                output.setRVA093(cRA702.OutputMessage().RVA093().trim());
                output.setRVA094(cRA702.OutputMessage().RVA094().trim());
                output.setRVA095(cRA702.OutputMessage().RVA095().trim());
                output.setRVA096(cRA702.OutputMessage().RVA096().trim());
                output.setRVA097(cRA702.OutputMessage().RVA097().trim());
                output.setRVA098(cRA702.OutputMessage().RVA098().trim());
                output.setRVA099(cRA702.OutputMessage().RVA099().trim());
                output.setRVA100(cRA702.OutputMessage().RVA100().trim());
                output.setRVA101(cRA702.OutputMessage().RVA101().trim());
                output.setRVA102(cRA702.OutputMessage().RVA102().trim());
                output.setRVA103(cRA702.OutputMessage().RVA103().trim());
                output.setRVA104(cRA702.OutputMessage().RVA104().trim());
                output.setRVA105(cRA702.OutputMessage().RVA105().trim());
                output.setRVA106(cRA702.OutputMessage().RVA106().trim());
                output.setRVA107(cRA702.OutputMessage().RVA107().trim());
                output.setRVA108(cRA702.OutputMessage().RVA108().trim());
                output.setRVA109(cRA702.OutputMessage().RVA109().trim());
                output.setRVA110(cRA702.OutputMessage().RVA110().trim());
                output.setRVA111(cRA702.OutputMessage().RVA111().trim());
                output.setRVA112(cRA702.OutputMessage().RVA112().trim());
                output.setRVA113(cRA702.OutputMessage().RVA113().trim());
                output.setRVA114(cRA702.OutputMessage().RVA114().trim());
                output.setRVA115(cRA702.OutputMessage().RVA115().trim());
                output.setRVA116(cRA702.OutputMessage().RVA116().trim());
                output.setRVA117(cRA702.OutputMessage().RVA117().trim());
                output.setRVA118(cRA702.OutputMessage().RVA118().trim());
                output.setRVA119(cRA702.OutputMessage().RVA119().trim());
                output.setRVA120(cRA702.OutputMessage().RVA120().trim());
                output.setRVA121(cRA702.OutputMessage().RVA121().trim());

				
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
			viaHeader.setIndicativo(cRA702.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA702.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA702.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA702.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA702.VIAL4000().getSESSION());
			viaHeader.setToken(cRA702.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA702.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA702.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA702.VIAL4000().getCAPLIC()+cRA702.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA702.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA702Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA702Request(request);
		
	    return response;
    }
		
		
}

