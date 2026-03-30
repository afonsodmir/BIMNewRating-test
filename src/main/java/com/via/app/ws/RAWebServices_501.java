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

import com.via.app.ws.message.requests.RA501RequestHeader;
import com.via.app.ws.message.requests.RA501Request;
import com.via.app.ws.message.responses.RA501Response_Header;
import com.via.app.ws.message.responses.RA501Response;
import com.via.app.ws.message.responses.RA501Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA501;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_501 {


    public RAWebServices_501(){

    }

	public RA501Response RA5010_CriarExercFiscal(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion	, RA501Request request) {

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
        RA501 cRA501 = new RA501(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA501Response response = new RA501Response();
        RA501Output output = new RA501Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sANO = "";
        String sMES = "";
        String sTIPOEMPRESA = "";
        String sPRIORIDADE = "";
        String sINDPOPUP = "";

		//FT 2018-06-18
        //Director
        cRA501.VIAL4000().setOS(os);
        cRA501.VIAL4000().setWSVERSION(wsVersion);
		cRA501.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sANO = request.getANO().trim() ;
    sMES = request.getMES().trim() ;
    sTIPOEMPRESA = request.getTIPOEMPRESA().trim() ;
    sPRIORIDADE = request.getPRIORIDADE().trim() ;
    sINDPOPUP = request.getINDPOPUP().trim() ;
    
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA501.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sANO,sMES,sTIPOEMPRESA,sPRIORIDADE,sINDPOPUP,
								cErrors);
			
			if (cRA501.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA501.OutputMessage().CIF().trim());
                output.setANO(cRA501.OutputMessage().ANO().trim());
                output.setMES(cRA501.OutputMessage().MES().trim());
                output.setTIPOEMPRESA(cRA501.OutputMessage().TIPOEMPRESA().trim());
                output.setPRIORIDADE(cRA501.OutputMessage().PRIORIDADE().trim());
                output.setINDPOPUP(cRA501.OutputMessage().INDPOPUP().trim());

				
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
			viaHeader.setIndicativo(cRA501.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA501.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA501.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA501.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA501.VIAL4000().getSESSION());
			viaHeader.setToken(cRA501.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA501.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA501.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA501.VIAL4000().getCAPLIC()+cRA501.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA501.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA501Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA501Request(request);
		
	    return response;
    }


	public RA501Response RA501_CriarExercFiscal(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion	, RA501Request request) {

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
        RA501 cRA501 = new RA501(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA501Response response = new RA501Response();
        RA501Output output = new RA501Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sANO = "";
        String sMES = "";
        String sTIPOEMPRESA = "";
        String sPRIORIDADE = "";
        String sINDPOPUP = "";

		//FT 2018-06-18
        //Director
        cRA501.VIAL4000().setOS(os);
        cRA501.VIAL4000().setWSVERSION(wsVersion);
		cRA501.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sANO = request.getANO().trim() ;
    sMES = request.getMES().trim() ;
    sTIPOEMPRESA = request.getTIPOEMPRESA().trim() ;
    sPRIORIDADE = request.getPRIORIDADE().trim() ;
    sINDPOPUP = request.getINDPOPUP().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA501.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CRIACAO,sToken, false, 
sCIF,sANO,sMES,sTIPOEMPRESA,sPRIORIDADE,sINDPOPUP,
								cErrors);
			
			if (cRA501.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA501.OutputMessage().CIF().trim());
                output.setANO(cRA501.OutputMessage().ANO().trim());
                output.setMES(cRA501.OutputMessage().MES().trim());
                output.setTIPOEMPRESA(cRA501.OutputMessage().TIPOEMPRESA().trim());
                output.setPRIORIDADE(cRA501.OutputMessage().PRIORIDADE().trim());
                output.setINDPOPUP(cRA501.OutputMessage().INDPOPUP().trim());

				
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
			viaHeader.setIndicativo(cRA501.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA501.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA501.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA501.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA501.VIAL4000().getSESSION());
			viaHeader.setToken(cRA501.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA501.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA501.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA501.VIAL4000().getCAPLIC()+cRA501.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA501.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA501Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA501Request(request);
		
	    return response;
    }
		
		
}

