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

import com.via.app.ws.message.requests.RA163RequestHeader;
import com.via.app.ws.message.requests.RA163Request;
import com.via.app.ws.message.responses.RA163Response_Header;
import com.via.app.ws.message.responses.RA163Response;
import com.via.app.ws.message.responses.RA163Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA163;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_163 {
    public RAWebServices_163(){
    }

	public RA163Response RA163_ComentCompletoIDGR(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA163Request request) {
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
        RA163 cRA163 = new RA163(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA163Response response = new RA163Response();
        RA163Output output = new RA163Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sIDCOMENT = "";
        String sXNUC = "";
        String sORIGCOMENT = "";
        String sDATAHORA = "";
        String sCOMENTARIO = "";
        String sNPRODIGITA = "";
        String sNOMEDIGITA = "";
        String sNOME = "";
        String sINDANEXO = "";
        String sNOMESERVIDOR = "";
		
		//FT 2018-06-18
        //Director
        cRA163.VIAL4000().setOS(os);
        cRA163.VIAL4000().setWSVERSION(wsVersion);
		cRA163.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sIDCOMENT = request.getIDCOMENT().trim() ;
    sXNUC = request.getXNUC().trim() ;
    sORIGCOMENT = request.getORIGCOMENT().trim() ;
    sDATAHORA = request.getDATAHORA().trim() ;
    sCOMENTARIO = request.getCOMENTARIO().trim() ;
    sNPRODIGITA = request.getNPRODIGITA().trim() ;
    sNOMEDIGITA = request.getNOMEDIGITA().trim() ;
    sNOME = request.getNOME().trim() ;
    sINDANEXO = request.getINDANEXO().trim() ;
    sNOMESERVIDOR = request.getNOMESERVIDOR().trim() ;													  
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA163.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sIDGR,sIDCOMENT,sXNUC,sORIGCOMENT,sDATAHORA,sCOMENTARIO,sNPRODIGITA,sNOMEDIGITA,sNOME,sINDANEXO,sNOMESERVIDOR,
								cErrors);
			
			if (cRA163.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA163.OutputMessage().CIF().trim());
                output.setIDGR(cRA163.OutputMessage().IDGR().trim());
                output.setIDCOMENT(cRA163.OutputMessage().IDCOMENT().trim());
                output.setXNUC(cRA163.OutputMessage().XNUC().trim());
                output.setORIGCOMENT(cRA163.OutputMessage().ORIGCOMENT().trim());
                output.setDATAHORA(cRA163.OutputMessage().DATAHORA().trim());
                output.setCOMENTARIO(cRA163.OutputMessage().COMENTARIO().trim());
                output.setNPRODIGITA(cRA163.OutputMessage().NPRODIGITA().trim());
                output.setNOMEDIGITA(cRA163.OutputMessage().NOMEDIGITA().trim());
                output.setNOME(cRA163.OutputMessage().NOME().trim());
                output.setINDANEXO(cRA163.OutputMessage().INDANEXO().trim());
                output.setNOMESERVIDOR(cRA163.OutputMessage().NOMESERVIDOR().trim());																					 

				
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
			viaHeader.setIndicativo(cRA163.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA163.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA163.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA163.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA163.VIAL4000().getSESSION());
			viaHeader.setToken(cRA163.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA163.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA163.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA163.VIAL4000().getCAPLIC()+cRA163.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA163.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA163Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA163Request(request);
		
	    return response;
    }
		
		
}

