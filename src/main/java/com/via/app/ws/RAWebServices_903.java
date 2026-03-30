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

import com.via.app.ws.message.requests.RA903RequestHeader;
import com.via.app.ws.message.requests.RA903Request;
import com.via.app.ws.message.responses.RA903Response_Header;
import com.via.app.ws.message.responses.RA903Response;
import com.via.app.ws.message.responses.RA903Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA903;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;







public class RAWebServices_903 {

   


    public RAWebServices_903(){
    }

	public RA903Response RA903_DownloadMapa(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA903Request request) {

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
        RA903 cRA903 = new RA903(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA903Response response = new RA903Response();
        RA903Output output = new RA903Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sIDPEDIDO = "";
        String sCUSERID = "";

		//FT 2018-06-18
        //Director
        cRA903.VIAL4000().setOS(os);
        cRA903.VIAL4000().setWSVERSION(wsVersion);
		cRA903.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sIDPEDIDO = request.getIDPEDIDO().trim() ;
    sCUSERID = request.getCUSERID().trim() ;

		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA903.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sIDPEDIDO,sCUSERID,
								cErrors);
			
			if (cRA903.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setIDPEDIDO(cRA903.OutputMessage().IDPEDIDO().trim());
                output.setCUSERID(cRA903.OutputMessage().CUSERID().trim());

				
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
			viaHeader.setIndicativo(cRA903.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA903.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA903.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA903.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA903.VIAL4000().getSESSION());
			viaHeader.setToken(cRA903.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA903.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA903.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA903.VIAL4000().getCAPLIC()+cRA903.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA903.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA903Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA903Request(request);
		
	    return response;
    }
		
		
}

