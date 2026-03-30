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

import com.via.app.ws.message.requests.RA359RequestHeader;
import com.via.app.ws.message.requests.RA359Request;
import com.via.app.ws.message.responses.RA359Response_Header;
import com.via.app.ws.message.responses.RA359Response;
import com.via.app.ws.message.responses.RA359Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA359;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_359 {
    public RAWebServices_359(){
    }


	public RA359Response RA359_PesoFaturacaoPercentRVAUpdate(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA359Request request) {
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
        RA359 cRA359 = new RA359(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA359Response response = new RA359Response();
        RA359Output output = new RA359Output();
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
        cRA359.VIAL4000().setOS(os);
        cRA359.VIAL4000().setWSVERSION(wsVersion);
		cRA359.VIAL4000().setAPPVERSION(appVersion);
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
		cRA359.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sINDICE,sNOME,sPESO,
								cErrors);
			
			if (cRA359.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA359.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA359.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA359.OutputMessage().VERSAO().trim());
                output.setINDICE(cRA359.OutputMessage().INDICE().trim());
                output.setNOME(cRA359.OutputMessage().NOME().trim());
                output.setPESO(cRA359.OutputMessage().PESO().trim());

				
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
			viaHeader.setIndicativo(cRA359.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA359.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA359.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA359.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA359.VIAL4000().getSESSION());
			viaHeader.setToken(cRA359.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA359.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA359.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA359.VIAL4000().getCAPLIC()+cRA359.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA359.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA359Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA359Request(request);
		
	    return response;
    }
		
		
}

