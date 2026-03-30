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

import com.via.app.ws.message.requests.RA208RequestHeader;
import com.via.app.ws.message.requests.RA208Request;
import com.via.app.ws.message.responses.RA208Response_Header;
import com.via.app.ws.message.responses.RA208Response;
import com.via.app.ws.message.responses.RA208Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA208;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;







public class RAWebServices_208 {

   


    public RAWebServices_208(){
    }

	public RA208Response RA208_CaractSLAs(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA208Request request) {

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
        RA208 cRA208 = new RA208(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA208Response response = new RA208Response();
        RA208Output output = new RA208Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sTIPOEMPRESA = "";
        String sPRIORIDADE = "";
        String sEXERCICIO = "";							   

		//FT 2018-06-18
        //Director
        cRA208.VIAL4000().setOS(os);
        cRA208.VIAL4000().setWSVERSION(wsVersion);
		cRA208.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sTIPOEMPRESA = request.getTIPOEMPRESA().trim() ;
    sPRIORIDADE = request.getPRIORIDADE().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;												
        

		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA208.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sTIPOEMPRESA,sPRIORIDADE,sEXERCICIO,
								cErrors);
			
			if (cRA208.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA208.OutputMessage().CIF().trim());
                output.setTIPOEMPRESA(cRA208.OutputMessage().TIPOEMPRESA().trim());
                output.setPRIORIDADE(cRA208.OutputMessage().PRIORIDADE().trim());
                output.setEXERCICIO(cRA208.OutputMessage().EXERCICIO().trim());		 

				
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
			viaHeader.setIndicativo(cRA208.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA208.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA208.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA208.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA208.VIAL4000().getSESSION());
			viaHeader.setToken(cRA208.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA208.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA208.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA208.VIAL4000().getCAPLIC()+cRA208.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA208.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA208Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA208Request(request);
		
	    return response;
    }
		

	public RA208Response RA2080_CaractSLAs(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA208Request request) {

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
        RA208 cRA208 = new RA208(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA208Response response = new RA208Response();
        RA208Output output = new RA208Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sTIPOEMPRESA = "";
        String sPRIORIDADE = "";
        String sEXERCICIO = "";

		//FT 2018-06-18
        //Director
        cRA208.VIAL4000().setOS(os);
        cRA208.VIAL4000().setWSVERSION(wsVersion);
		cRA208.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sTIPOEMPRESA = request.getTIPOEMPRESA().trim() ;
    sPRIORIDADE = request.getPRIORIDADE().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
	
		
        if (!hasError) {
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA208.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sTIPOEMPRESA,sPRIORIDADE,sEXERCICIO,
								cErrors);			

			
			if (cRA208.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA208.OutputMessage().CIF().trim());
                output.setTIPOEMPRESA(cRA208.OutputMessage().TIPOEMPRESA().trim());
                output.setPRIORIDADE(cRA208.OutputMessage().PRIORIDADE().trim());
                output.setEXERCICIO(cRA208.OutputMessage().EXERCICIO().trim());																			   

				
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
			viaHeader.setIndicativo(cRA208.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA208.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA208.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA208.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA208.VIAL4000().getSESSION());
			viaHeader.setToken(cRA208.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA208.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA208.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA208.VIAL4000().getCAPLIC()+cRA208.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA208.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA208Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA208Request(request);
		
	    return response;
    }
		
}

