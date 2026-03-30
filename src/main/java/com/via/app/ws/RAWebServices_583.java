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

import com.via.app.ws.message.requests.RA583RequestHeader;
import com.via.app.ws.message.requests.RA583Request;
import com.via.app.ws.message.responses.RA583Response_Header;
import com.via.app.ws.message.responses.RA583Response;
import com.via.app.ws.message.responses.RA583Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA583;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_583 {
    public RAWebServices_583(){
    }
	public RA583Response RA583_DevolBalcao(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA583Request request) {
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
        RA583 cRA583 = new RA583(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA583Response response = new RA583Response();
        RA583Output output = new RA583Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDMOTIVODEV = "";

		//FT 2018-06-18
        //Director
        cRA583.VIAL4000().setOS(os);
        cRA583.VIAL4000().setWSVERSION(wsVersion);
		cRA583.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDMOTIVODEV = request.getIDMOTIVODEV().trim() ;
        

		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA583.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sIDMOTIVODEV,
								cErrors);
			
			if (cRA583.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA583.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA583.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA583.OutputMessage().VERSAO().trim());
                output.setIDMOTIVODEV(cRA583.OutputMessage().IDMOTIVODEV().trim());

				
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
			viaHeader.setIndicativo(cRA583.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA583.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA583.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA583.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA583.VIAL4000().getSESSION());
			viaHeader.setToken(cRA583.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA583.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA583.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA583.VIAL4000().getCAPLIC()+cRA583.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA583.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA583Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA583Request(request);
		
	    return response;
    }
		
		
}

