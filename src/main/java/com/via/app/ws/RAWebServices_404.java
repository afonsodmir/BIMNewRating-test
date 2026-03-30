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

import com.via.app.ws.message.requests.RA404RequestHeader;
import com.via.app.ws.message.requests.RA404Request;
import com.via.app.ws.message.responses.RA404Response_Header;
import com.via.app.ws.message.responses.RA404Response;
import com.via.app.ws.message.responses.RA404Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA404;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;







public class RAWebServices_404 {

    
	

    public RAWebServices_404(){
    }

	public RA404Response RA404_AprovaçãoGR(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA404Request request) {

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
        RA404 cRA404 = new RA404(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA404Response response = new RA404Response();
        RA404Output output = new RA404Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sSEQ = "";
        String sSEGMENTO = "";
        String sCAE = "";
        String sSECTOR = "";
        String sGRREVISTO = "";

		//FT 2018-06-18
        //Director
        cRA404.VIAL4000().setOS(os);
        cRA404.VIAL4000().setWSVERSION(wsVersion);
		cRA404.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sSEQ = request.getSEQ().trim() ;
    sSEGMENTO = request.getSEGMENTO().trim() ;
    sCAE = request.getCAE().trim() ;
    sSECTOR = request.getSECTOR().trim() ;
    sGRREVISTO = request.getGRREVISTO().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA404.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sIDGR,sSEQ,sSEGMENTO,sCAE,sSECTOR,sGRREVISTO,
								cErrors);
			
			if (cRA404.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA404.OutputMessage().CIF().trim());
                output.setIDGR(cRA404.OutputMessage().IDGR().trim());
                output.setSEQ(cRA404.OutputMessage().SEQ().trim());
                output.setSEGMENTO(cRA404.OutputMessage().SEGMENTO().trim());
                output.setCAE(cRA404.OutputMessage().CAE().trim());
                output.setSECTOR(cRA404.OutputMessage().SECTOR().trim());
                output.setGRREVISTO(cRA404.OutputMessage().GRREVISTO().trim());

				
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
			viaHeader.setIndicativo(cRA404.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA404.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA404.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA404.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA404.VIAL4000().getSESSION());
			viaHeader.setToken(cRA404.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA404.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA404.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA404.VIAL4000().getCAPLIC()+cRA404.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA404.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA404Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA404Request(request);
		
	    return response;
    }
		
		
}

