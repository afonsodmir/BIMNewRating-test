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

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import com.via.app.ws.message.requests.RA833RequestHeader;
import com.via.app.ws.message.requests.RA833Request;
import com.via.app.ws.message.responses.RA833Response_Header;
import com.via.app.ws.message.responses.RA833Response;
import com.via.app.ws.message.responses.RA832Response;
import com.via.app.ws.message.responses.RA833Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA833;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_833 {


    public RAWebServices_833(){
    }
	public RA833Response RA833_RemoverGR(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA833Request request) {
		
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
        RA833 cRA833 = new RA833(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA833Response response = new RA833Response();
        RA833Output output = new RA833Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";

		//FT 2018-06-18
        //Director
        cRA833.VIAL4000().setOS(os);
        cRA833.VIAL4000().setWSVERSION(wsVersion);
		cRA833.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA833.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sIDGR,
								cErrors);
			
			if (cRA833.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA833.OutputMessage().CIF().trim());
                output.setIDGR(cRA833.OutputMessage().IDGR().trim());

				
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
			viaHeader.setIndicativo(cRA833.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA833.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA833.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA833.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA833.VIAL4000().getSESSION());
			viaHeader.setToken(cRA833.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA833.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA833.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA833.VIAL4000().getCAPLIC()+cRA833.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA833.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA833Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA833Request(request);
		
	    return response;
    }
		
		
}

