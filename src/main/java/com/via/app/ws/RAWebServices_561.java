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

import com.via.app.ws.message.requests.RA561RequestHeader;
import com.via.app.ws.message.requests.RA561Request;
import com.via.app.ws.message.responses.RA561Response_Header;
import com.via.app.ws.message.responses.RA561Response;
import com.via.app.ws.message.responses.RA561Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA561;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_561 {
    public RAWebServices_561(){
    }

	public RA561Response RA561_ComentCompletoIExerc(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion , RA561Request request) {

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
        RA561 cRA561 = new RA561(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA561Response response = new RA561Response();
        RA561Output output = new RA561Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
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
        cRA561.VIAL4000().setOS(os);
        cRA561.VIAL4000().setWSVERSION(wsVersion);
		cRA561.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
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
		cRA561.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,sIDCOMENT,sXNUC,sORIGCOMENT,sDATAHORA,sCOMENTARIO,sNPRODIGITA,sNOMEDIGITA,sNOME,sINDANEXO,sNOMESERVIDOR,
								cErrors);
			
			if (cRA561.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA561.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA561.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA561.OutputMessage().VERSAO().trim());
                output.setIDCOMENT(cRA561.OutputMessage().IDCOMENT().trim());
                output.setXNUC(cRA561.OutputMessage().XNUC().trim());
                output.setORIGCOMENT(cRA561.OutputMessage().ORIGCOMENT().trim());
                output.setDATAHORA(cRA561.OutputMessage().DATAHORA().trim());
                output.setCOMENTARIO(cRA561.OutputMessage().COMENTARIO().trim());
                output.setNPRODIGITA(cRA561.OutputMessage().NPRODIGITA().trim());
                output.setNOMEDIGITA(cRA561.OutputMessage().NOMEDIGITA().trim());
                output.setNOME(cRA561.OutputMessage().NOME().trim());
                output.setINDANEXO(cRA561.OutputMessage().INDANEXO().trim());
                output.setNOMESERVIDOR(cRA561.OutputMessage().NOMESERVIDOR().trim());																					 

				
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
			viaHeader.setIndicativo(cRA561.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA561.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA561.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA561.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA561.VIAL4000().getSESSION());
			viaHeader.setToken(cRA561.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA561.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA561.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA561.VIAL4000().getCAPLIC()+cRA561.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA561.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA561Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA561Request(request);
		
	    return response;
    }
		
		
}

