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

import com.via.app.ws.message.requests.RA551RequestHeader;
import com.via.app.ws.message.requests.RA551Request;
import com.via.app.ws.message.responses.RA551Response_Header;
import com.via.app.ws.message.responses.RA551Response;
import com.via.app.ws.message.responses.RA551Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA551;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_551 {
    public RAWebServices_551(){
    }

	public RA551Response RA551_UploadDocPreaval(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA551Request request) {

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
        RA551 cRA551 = new RA551(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA551Response response = new RA551Response();
        RA551Output output = new RA551Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDTIPODOC = "";
        String sNOME = "";
        String sIDCOMENT = "";

		//FT 2018-06-18
        //Director
        cRA551.VIAL4000().setOS(os);
        cRA551.VIAL4000().setWSVERSION(wsVersion);
		cRA551.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDTIPODOC = request.getIDTIPODOC().trim() ;
    sNOME = request.getNOME().trim() ;
    sIDCOMENT = request.getIDCOMENT().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA551.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sIDTIPODOC,sNOME,sIDCOMENT,
								cErrors);
			
			if (cRA551.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA551.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA551.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA551.OutputMessage().VERSAO().trim());
                output.setIDTIPODOC(cRA551.OutputMessage().IDTIPODOC().trim());
                output.setNOME(cRA551.OutputMessage().NOME().trim());
                output.setIDCOMENT(cRA551.OutputMessage().IDCOMENT().trim());
                output.setNOMESERVIDOR(cRA551.OutputMessage().NOMESERVIDOR().trim());

				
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
			viaHeader.setIndicativo(cRA551.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA551.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA551.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA551.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA551.VIAL4000().getSESSION());
			viaHeader.setToken(cRA551.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA551.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA551.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA551.VIAL4000().getCAPLIC()+cRA551.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA551.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA551Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA551Request(request);
		
	    return response;
    }
		
		
}

