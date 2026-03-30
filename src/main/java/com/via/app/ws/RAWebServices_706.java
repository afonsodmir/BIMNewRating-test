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

import com.via.app.ws.message.requests.RA706RequestHeader;
import com.via.app.ws.message.requests.RA706Request;
import com.via.app.ws.message.responses.RA706Response_Header;
import com.via.app.ws.message.responses.RA706Response;
import com.via.app.ws.message.responses.RA706Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA706;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_706 {
    public RAWebServices_706(){
    }

	public RA706Response RA706_ConsultaRVAFechado(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA706Request request) {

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
        RA706 cRA706 = new RA706(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA706Response response = new RA706Response();
        RA706Output output = new RA706Output();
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
        cRA706.VIAL4000().setOS(os);
        cRA706.VIAL4000().setWSVERSION(wsVersion);
		cRA706.VIAL4000().setAPPVERSION(appVersion);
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
		cRA706.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sCAE,sTEMPLATE,sESTADO,
								cErrors);
			
			if (cRA706.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA706.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA706.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA706.OutputMessage().VERSAO().trim());
                output.setCAE(cRA706.OutputMessage().CAE().trim());
                output.setTEMPLATE(cRA706.OutputMessage().TEMPLATE().trim());
                output.setESTADO(cRA706.OutputMessage().ESTADO().trim());
                output.setRVA000(cRA706.OutputMessage().RVA000().trim());
                output.setRVA001(cRA706.OutputMessage().RVA001().trim());
                output.setRVA002(cRA706.OutputMessage().RVA002().trim());
                output.setRVA003(cRA706.OutputMessage().RVA003().trim());
                output.setRVA008(cRA706.OutputMessage().RVA008().trim());
                output.setRVA009(cRA706.OutputMessage().RVA009().trim());
                output.setRVA010(cRA706.OutputMessage().RVA010().trim());
                output.setRVA011(cRA706.OutputMessage().RVA011().trim());
                output.setRVA012(cRA706.OutputMessage().RVA012().trim());
                output.setRVA013(cRA706.OutputMessage().RVA013().trim());
                output.setRVA014(cRA706.OutputMessage().RVA014().trim());
                output.setRVA015(cRA706.OutputMessage().RVA015().trim());
                output.setRVA016(cRA706.OutputMessage().RVA016().trim());
                output.setRVA017(cRA706.OutputMessage().RVA017().trim());
                output.setRVA018(cRA706.OutputMessage().RVA018().trim());
                output.setRVA019(cRA706.OutputMessage().RVA019().trim());
                output.setRVA020(cRA706.OutputMessage().RVA020().trim());
                output.setRVA021(cRA706.OutputMessage().RVA021().trim());
                output.setRVA022(cRA706.OutputMessage().RVA022().trim());
                output.setRVA023(cRA706.OutputMessage().RVA023().trim());
                output.setRVA024(cRA706.OutputMessage().RVA024().trim());
                output.setRVA025(cRA706.OutputMessage().RVA025().trim());
                output.setRVA026(cRA706.OutputMessage().RVA026().trim());
                output.setRVA027(cRA706.OutputMessage().RVA027().trim());
                output.setRVA028(cRA706.OutputMessage().RVA028().trim());
                output.setRVA029(cRA706.OutputMessage().RVA029().trim());
                output.setRVA030(cRA706.OutputMessage().RVA030().trim());
                output.setRVA031(cRA706.OutputMessage().RVA031().trim());
                output.setRVA032(cRA706.OutputMessage().RVA032().trim());
                output.setRVA033(cRA706.OutputMessage().RVA033().trim());
                output.setRVA034(cRA706.OutputMessage().RVA034().trim());
                output.setRVA035(cRA706.OutputMessage().RVA035().trim());
                output.setRVA036(cRA706.OutputMessage().RVA036().trim());
                output.setRVA037(cRA706.OutputMessage().RVA037().trim());
                output.setRVA038(cRA706.OutputMessage().RVA038().trim());
                output.setRVA039(cRA706.OutputMessage().RVA039().trim());
                output.setRVA040(cRA706.OutputMessage().RVA040().trim());
                output.setRVA041(cRA706.OutputMessage().RVA041().trim());
                output.setRVA042(cRA706.OutputMessage().RVA042().trim());
                output.setRVA043(cRA706.OutputMessage().RVA043().trim());
                output.setRVA044(cRA706.OutputMessage().RVA044().trim());
                output.setRVA045(cRA706.OutputMessage().RVA045().trim());
                output.setRVA046(cRA706.OutputMessage().RVA046().trim());
                output.setRVA047(cRA706.OutputMessage().RVA047().trim());
                output.setRVA048(cRA706.OutputMessage().RVA048().trim());
                output.setRVA049(cRA706.OutputMessage().RVA049().trim());
                output.setRVA050(cRA706.OutputMessage().RVA050().trim());
                output.setRVA051(cRA706.OutputMessage().RVA051().trim());
                output.setRVA052(cRA706.OutputMessage().RVA052().trim());
                output.setRVA053(cRA706.OutputMessage().RVA053().trim());
                output.setRVA054(cRA706.OutputMessage().RVA054().trim());
                output.setRVA055(cRA706.OutputMessage().RVA055().trim());
                output.setRVA056(cRA706.OutputMessage().RVA056().trim());
                output.setRVA057(cRA706.OutputMessage().RVA057().trim());
                output.setRVA058(cRA706.OutputMessage().RVA058().trim());
                output.setRVA059(cRA706.OutputMessage().RVA059().trim());
                output.setRVA060(cRA706.OutputMessage().RVA060().trim());
                output.setRVA061(cRA706.OutputMessage().RVA061().trim());
                output.setRVA062(cRA706.OutputMessage().RVA062().trim());
                output.setRVA063(cRA706.OutputMessage().RVA063().trim());
                output.setRVA064(cRA706.OutputMessage().RVA064().trim());
                output.setRVA065(cRA706.OutputMessage().RVA065().trim());
                output.setRVA066(cRA706.OutputMessage().RVA066().trim());
                output.setRVA067(cRA706.OutputMessage().RVA067().trim());
                output.setRVA068(cRA706.OutputMessage().RVA068().trim());
                output.setRVA069(cRA706.OutputMessage().RVA069().trim());
                output.setRVA070(cRA706.OutputMessage().RVA070().trim());
                output.setRVA071(cRA706.OutputMessage().RVA071().trim());
                output.setRVA072(cRA706.OutputMessage().RVA072().trim());
                output.setRVA073(cRA706.OutputMessage().RVA073().trim());
                output.setRVA074(cRA706.OutputMessage().RVA074().trim());
                output.setRVA075(cRA706.OutputMessage().RVA075().trim());
                output.setRVA078(cRA706.OutputMessage().RVA078().trim());
                output.setRVA079(cRA706.OutputMessage().RVA079().trim());
                output.setRVA082(cRA706.OutputMessage().RVA082().trim());
                output.setRVA083(cRA706.OutputMessage().RVA083().trim());
                output.setRVA084(cRA706.OutputMessage().RVA084().trim());
                output.setRVA085(cRA706.OutputMessage().RVA085().trim());
                output.setRVA086(cRA706.OutputMessage().RVA086().trim());
                output.setRVA087(cRA706.OutputMessage().RVA087().trim());
                output.setRVA088(cRA706.OutputMessage().RVA088().trim());
                output.setRVA089(cRA706.OutputMessage().RVA089().trim());
                output.setRVA090(cRA706.OutputMessage().RVA090().trim());
                output.setRVA091(cRA706.OutputMessage().RVA091().trim());
                output.setRVA092(cRA706.OutputMessage().RVA092().trim());
                output.setRVA093(cRA706.OutputMessage().RVA093().trim());
                output.setRVA094(cRA706.OutputMessage().RVA094().trim());
                output.setRVA095(cRA706.OutputMessage().RVA095().trim());
                output.setRVA096(cRA706.OutputMessage().RVA096().trim());
                output.setRVA097(cRA706.OutputMessage().RVA097().trim());
                output.setRVA098(cRA706.OutputMessage().RVA098().trim());
                output.setRVA099(cRA706.OutputMessage().RVA099().trim());
                output.setRVA100(cRA706.OutputMessage().RVA100().trim());
                output.setRVA101(cRA706.OutputMessage().RVA101().trim());
                output.setRVA102(cRA706.OutputMessage().RVA102().trim());
                output.setRVA103(cRA706.OutputMessage().RVA103().trim());
                output.setRVA104(cRA706.OutputMessage().RVA104().trim());
                output.setRVA105(cRA706.OutputMessage().RVA105().trim());
                output.setRVA106(cRA706.OutputMessage().RVA106().trim());
                output.setRVA107(cRA706.OutputMessage().RVA107().trim());
                output.setRVA108(cRA706.OutputMessage().RVA108().trim());
                output.setRVA109(cRA706.OutputMessage().RVA109().trim());
                output.setRVA110(cRA706.OutputMessage().RVA110().trim());
                output.setRVA111(cRA706.OutputMessage().RVA111().trim());
                output.setRVA112(cRA706.OutputMessage().RVA112().trim());
                output.setRVA113(cRA706.OutputMessage().RVA113().trim());
                output.setRVA114(cRA706.OutputMessage().RVA114().trim());
                output.setRVA115(cRA706.OutputMessage().RVA115().trim());
                output.setRVA116(cRA706.OutputMessage().RVA116().trim());
                output.setRVA117(cRA706.OutputMessage().RVA117().trim());
                output.setRVA118(cRA706.OutputMessage().RVA118().trim());
                output.setRVA119(cRA706.OutputMessage().RVA119().trim());
                output.setRVA120(cRA706.OutputMessage().RVA120().trim());
                output.setRVA121(cRA706.OutputMessage().RVA121().trim());

				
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
			viaHeader.setIndicativo(cRA706.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA706.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA706.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA706.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA706.VIAL4000().getSESSION());
			viaHeader.setToken(cRA706.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA706.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA706.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA706.VIAL4000().getCAPLIC()+cRA706.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA706.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA706Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA706Request(request);
		
	    return response;
    }
		
		
}

