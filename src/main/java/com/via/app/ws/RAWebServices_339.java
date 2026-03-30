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

import com.via.app.ws.message.requests.RA339RequestHeader;
import com.via.app.ws.message.requests.RA339Request;
import com.via.app.ws.message.responses.RA339Response_Header;
import com.via.app.ws.message.responses.RA339Response;
import com.via.app.ws.message.responses.RA339Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA339;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_339 {

    public RAWebServices_339(){
    }

	public RA339Response RA339_PesoFaturacaoRVAUpdate(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA339Request request) {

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
        RA339 cRA339 = new RA339(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA339Response response = new RA339Response();
        RA339Output output = new RA339Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sINDICE = "";
        String sNOME = "";
        String sPESO = "";

		//FT 2018-06-18
        //Director
        cRA339.VIAL4000().setOS(os);
        cRA339.VIAL4000().setWSVERSION(wsVersion);
		cRA339.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sINDICE = request.getINDICE().trim() ;
    sNOME = request.getNOME().trim() ;
    sPESO = request.getPESO().trim() ;
        

		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA339.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sINDICE,sNOME,sPESO,
								cErrors);
			
			if (cRA339.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA339.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA339.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA339.OutputMessage().VERSAO().trim());
                output.setINDICE(cRA339.OutputMessage().INDICE().trim());
                output.setNOME(cRA339.OutputMessage().NOME().trim());
                output.setPESO(cRA339.OutputMessage().PESO().trim());

				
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
			viaHeader.setIndicativo(cRA339.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA339.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA339.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA339.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA339.VIAL4000().getSESSION());
			viaHeader.setToken(cRA339.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA339.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA339.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA339.VIAL4000().getCAPLIC()+cRA339.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA339.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA339Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA339Request(request);
		
	    return response;
    }
		
		
}

