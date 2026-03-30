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

import com.via.app.ws.message.responses.*;

import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;
import com.via.app.ws.message.requests.*;
import com.via.app.ws.message.responses.*;
import centraldirector.RA112;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;

public class RAWebServices_112 {
    public RAWebServices_112(){
    }
	public RA112Response RA112_GuardarDIGITA(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA112Request request) {
		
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
        RA112 cRA112 = new RA112(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA112Response response = new RA112Response();
        RA112Output output = new RA112Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sANO = "";
        String sMES = "";
        String sVERSAO = "";
        String sIDCOMENT = "";
        String sCPROCESSO = "";
        String sGFICHEIRO = "";

		//FT 2018-06-18
        //Director
        cRA112.VIAL4000().setOS(os);
        cRA112.VIAL4000().setWSVERSION(wsVersion);
		cRA112.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sANO = request.getANO().trim() ;
    sMES = request.getMES().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDCOMENT = request.getIDCOMENT().trim() ;
    sCPROCESSO = request.getCPROCESSO().trim() ;
    sGFICHEIRO = request.getGFICHEIRO().trim() ;
        
    
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA112.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CRIACAO,sToken, false, 
sCIF,sIDGR,sANO,sMES,sVERSAO,sIDCOMENT,sCPROCESSO,sGFICHEIRO,
								cErrors);
			
			if (cRA112.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA112.OutputMessage().CIF().trim());
                output.setIDGR(cRA112.OutputMessage().IDGR().trim());
                output.setANO(cRA112.OutputMessage().ANO().trim());
                output.setMES(cRA112.OutputMessage().MES().trim());
                output.setVERSAO(cRA112.OutputMessage().VERSAO().trim());																		 
                output.setIDCOMENT(cRA112.OutputMessage().IDCOMENT().trim());
                output.setCPROCESSO(cRA112.OutputMessage().CPROCESSO().trim());
                output.setGFICHEIRO(cRA112.OutputMessage().GFICHEIRO().trim());

				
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
			viaHeader.setIndicativo(cRA112.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA112.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA112.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA112.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA112.VIAL4000().getSESSION());
			viaHeader.setToken(cRA112.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA112.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA112.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA112.VIAL4000().getCAPLIC()+cRA112.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA112.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA112Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA112Request(request);
		
	    return response;
    }
		
		
}

