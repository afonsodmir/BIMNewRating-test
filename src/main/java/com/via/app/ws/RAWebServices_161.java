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

import com.via.app.ws.message.requests.RA161RequestHeader;
import com.via.app.ws.message.requests.RA161Request;
import com.via.app.ws.message.responses.RA161Response_Header;
import com.via.app.ws.message.responses.RA161Response;
import com.via.app.ws.message.responses.RA161Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA161;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_161 {

    public RAWebServices_161(){
    }
	public RA161Response RA1610_ModificaçãoComentarioGR(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA161Request request) {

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
        RA161 cRA161 = new RA161(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA161Response response = new RA161Response();
        RA161Output output = new RA161Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sIDCOMENT = "";
        String sCOMENTARIO = "";
        String sNOME = "";

		//FT 2018-06-18
        //Director
        cRA161.VIAL4000().setOS(os);
        cRA161.VIAL4000().setWSVERSION(wsVersion);
		cRA161.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sIDCOMENT = request.getIDCOMENT().trim() ;
    sCOMENTARIO = request.getCOMENTARIO().trim() ;
    sNOME = request.getNOME().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA161.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sIDGR,sIDCOMENT,sCOMENTARIO,sNOME,
								cErrors);
			
			if (cRA161.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA161.OutputMessage().CIF().trim());
                output.setIDGR(cRA161.OutputMessage().IDGR().trim());
                output.setIDCOMENT(cRA161.OutputMessage().IDCOMENT().trim());
                output.setCOMENTARIO(cRA161.OutputMessage().COMENTARIO().trim());
                output.setNOME(cRA161.OutputMessage().NOME().trim());
                output.setNPRODIGITA(cRA161.OutputMessage().NPRODIGITA().trim());
                output.setNOMESERVIDOR(cRA161.OutputMessage().NOMESERVIDOR().trim());

				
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
			viaHeader.setIndicativo(cRA161.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA161.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA161.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA161.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA161.VIAL4000().getSESSION());
			viaHeader.setToken(cRA161.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA161.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA161.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA161.VIAL4000().getCAPLIC()+cRA161.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA161.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA161Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA161Request(request);
		
	    return response;
    }

	public RA161Response RA161_ModificaçãoComentarioGR(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA161Request request) {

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
        RA161 cRA161 = new RA161(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA161Response response = new RA161Response();
        RA161Output output = new RA161Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sIDCOMENT = "";
        String sCOMENTARIO = "";
        String sNOME = "";

		//FT 2018-06-18
        //Director
        cRA161.VIAL4000().setOS(os);
        cRA161.VIAL4000().setWSVERSION(wsVersion);
		cRA161.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sIDCOMENT = request.getIDCOMENT().trim() ;
    sCOMENTARIO = request.getCOMENTARIO().trim() ;
    sNOME = request.getNOME().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA161.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sIDGR,sIDCOMENT,sCOMENTARIO,sNOME,
								cErrors);
			
			if (cRA161.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA161.OutputMessage().CIF().trim());
                output.setIDGR(cRA161.OutputMessage().IDGR().trim());
                output.setIDCOMENT(cRA161.OutputMessage().IDCOMENT().trim());
                output.setCOMENTARIO(cRA161.OutputMessage().COMENTARIO().trim());
                output.setNOME(cRA161.OutputMessage().NOME().trim());
                output.setNPRODIGITA(cRA161.OutputMessage().NPRODIGITA().trim());
                output.setNOMESERVIDOR(cRA161.OutputMessage().NOMESERVIDOR().trim());

				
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
			viaHeader.setIndicativo(cRA161.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA161.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA161.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA161.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA161.VIAL4000().getSESSION());
			viaHeader.setToken(cRA161.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA161.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA161.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA161.VIAL4000().getCAPLIC()+cRA161.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA161.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA161Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA161Request(request);
		
	    return response;
    }
		
		
}

