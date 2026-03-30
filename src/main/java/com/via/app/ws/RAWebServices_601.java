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

import com.via.app.ws.message.requests.RA601RequestHeader;
import com.via.app.ws.message.requests.RA601Request;
import com.via.app.ws.message.responses.RA601Response_Header;
import com.via.app.ws.message.responses.RA601Response;
import com.via.app.ws.message.responses.RA601Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA601;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_601 {
    public RAWebServices_601(){
    }

	public RA601Response RA6010_InsertBAL(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA601Request request) {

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
        RA601 cRA601 = new RA601(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA601Response response = new RA601Response();
        RA601Output output = new RA601Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDTEMPLATE = "";
        String sINDPOPUP = "";

		//FT 2018-06-18
        //Director
        cRA601.VIAL4000().setOS(os);
        cRA601.VIAL4000().setWSVERSION(wsVersion);
		cRA601.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDTEMPLATE = request.getIDTEMPLATE().trim() ;
    sINDPOPUP = request.getINDPOPUP().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA601.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sIDTEMPLATE,sINDPOPUP,
								cErrors);
			
			if (cRA601.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA601.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA601.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA601.OutputMessage().VERSAO().trim());
                output.setIDTEMPLATE(cRA601.OutputMessage().IDTEMPLATE().trim());
                output.setINDPOPUP(cRA601.OutputMessage().INDPOPUP().trim());

				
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
			viaHeader.setIndicativo(cRA601.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA601.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA601.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA601.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA601.VIAL4000().getSESSION());
			viaHeader.setToken(cRA601.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA601.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA601.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA601.VIAL4000().getCAPLIC()+cRA601.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA601.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA601Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA601Request(request);
		
	    return response;
    }
		

	public RA601Response RA601_InsertBAL(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA601Request request) {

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
        RA601 cRA601 = new RA601(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA601Response response = new RA601Response();
        RA601Output output = new RA601Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDTEMPLATE = "";
        String sINDPOPUP = "";

		//FT 2018-06-18
        //Director
        cRA601.VIAL4000().setOS(os);
        cRA601.VIAL4000().setWSVERSION(wsVersion);
		cRA601.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDTEMPLATE = request.getIDTEMPLATE().trim() ;
    sINDPOPUP = request.getINDPOPUP().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA601.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CRIACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sIDTEMPLATE,sINDPOPUP,
								cErrors);
			
			if (cRA601.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA601.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA601.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA601.OutputMessage().VERSAO().trim());
                output.setIDTEMPLATE(cRA601.OutputMessage().IDTEMPLATE().trim());
                output.setINDPOPUP(cRA601.OutputMessage().INDPOPUP().trim());

				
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
			viaHeader.setIndicativo(cRA601.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA601.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA601.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA601.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA601.VIAL4000().getSESSION());
			viaHeader.setToken(cRA601.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA601.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA601.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA601.VIAL4000().getCAPLIC()+cRA601.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA601.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA601Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA601Request(request);
		
	    return response;
    }
		
		
}

