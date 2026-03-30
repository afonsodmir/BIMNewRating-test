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

import com.via.app.ws.message.requests.RA902RequestHeader;
import com.via.app.ws.message.requests.RA902Request;
import com.via.app.ws.message.responses.RA902Response_Header;
import com.via.app.ws.message.responses.RA902Response;
import com.via.app.ws.message.responses.RA902Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA902;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;







public class RAWebServices_902 {

   


    public RAWebServices_902(){
    }

	public RA902Response RA902_SolicitarMapaII(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA902Request request) {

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
        RA902 cRA902 = new RA902(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA902Response response = new RA902Response();
        RA902Output output = new RA902Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sXNUC = "";
        String sGRPACCOES = "";
        String sDATA = "";

		//FT 2018-06-18
        //Director
        cRA902.VIAL4000().setOS(os);
        cRA902.VIAL4000().setWSVERSION(wsVersion);
		cRA902.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sXNUC = request.getXNUC().trim() ;
    sGRPACCOES = request.getGRPACCOES().trim() ;
    sDATA = request.getDATA().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA902.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sXNUC,sGRPACCOES,sDATA,
								cErrors);
			
			if (cRA902.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA902.OutputMessage().CIF().trim());
                output.setXNUC(cRA902.OutputMessage().XNUC().trim());
                output.setGRPACCOES(cRA902.OutputMessage().GRPACCOES().trim());
                output.setDATA(cRA902.OutputMessage().DATA().trim());

				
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
			viaHeader.setIndicativo(cRA902.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA902.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA902.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA902.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA902.VIAL4000().getSESSION());
			viaHeader.setToken(cRA902.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA902.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA902.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA902.VIAL4000().getCAPLIC()+cRA902.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA902.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA902Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA902Request(request);
		
	    return response;
    }
		
		
}

