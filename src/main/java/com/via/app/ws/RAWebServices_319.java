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

import com.via.app.ws.message.requests.RA319RequestHeader;
import com.via.app.ws.message.requests.RA319Request;
import com.via.app.ws.message.responses.RA319Response_Header;
import com.via.app.ws.message.responses.RA319Response;
import com.via.app.ws.message.responses.RA319Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA319;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_319 {


    public RAWebServices_319(){

    }

	public RA319Response RA319_DistribCapitalRVAUpdate(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA319Request request) {
		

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
        RA319 cRA319 = new RA319(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA319Response response = new RA319Response();
        RA319Output output = new RA319Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sINDICE = "";
        String sNOME = "";
        String sCAPSOCIAL = "";
        String sCLIENTEBIM = "";
        String sDATA = "";

		//FT 2018-06-18
        //Director
        cRA319.VIAL4000().setOS(os);
        cRA319.VIAL4000().setWSVERSION(wsVersion);
		cRA319.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sINDICE = request.getINDICE().trim() ;
    sNOME = request.getNOME().trim() ;
    sCAPSOCIAL = request.getCAPSOCIAL().trim() ;
    sCLIENTEBIM = request.getCLIENTEBIM().trim() ;
    sDATA = request.getDATA().trim() ;
        

		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA319.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sINDICE,sNOME,sCAPSOCIAL,sCLIENTEBIM,sDATA,
								cErrors);
			
			if (cRA319.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA319.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA319.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA319.OutputMessage().VERSAO().trim());
                output.setINDICE(cRA319.OutputMessage().INDICE().trim());
                output.setNOME(cRA319.OutputMessage().NOME().trim());
                output.setCAPSOCIAL(cRA319.OutputMessage().CAPSOCIAL().trim());
                output.setCLIENTEBIM(cRA319.OutputMessage().CLIENTEBIM().trim());
                output.setDATA(cRA319.OutputMessage().DATA().trim());

				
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
			viaHeader.setIndicativo(cRA319.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA319.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA319.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA319.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA319.VIAL4000().getSESSION());
			viaHeader.setToken(cRA319.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA319.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA319.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA319.VIAL4000().getCAPLIC()+cRA319.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA319.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA319Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA319Request(request);
		
	    return response;
    }
		
		
}

