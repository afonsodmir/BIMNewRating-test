package com.via.app.ws;


import java.util.ArrayList;

import java.util.List;


import com.via.app.ws.message.requests.RA233Request;
import com.via.app.ws.message.responses.RA233Output;
import com.via.app.ws.message.responses.RA233Response;

import via.rest.arq.Status;
import via.rest.arq.viaHeader;



import via.webservice.header.ErrorHeader;

import centraldirector.RA233;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;




public class RAWebServices_233 {
    public RAWebServices_233(){
    }
	
	public RA233Response RA2330_AssignarAnalista(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA233Request request) {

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
        RA233 cRA233 = new RA233(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA233Response response = new RA233Response();
        RA233Output output = new RA233Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sXNUC = "";

		//FT 2018-06-18
        //Director
        cRA233.VIAL4000().setOS(os);
        cRA233.VIAL4000().setWSVERSION(wsVersion);
		cRA233.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sXNUC = request.getXNUC().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA233.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sXNUC,
								cErrors);
			
			if (cRA233.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA233.OutputMessage().CIF().trim());
                output.setXNUC(cRA233.OutputMessage().XNUC().trim());

				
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
			viaHeader.setIndicativo(cRA233.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA233.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA233.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA233.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA233.VIAL4000().getSESSION());
			viaHeader.setToken(cRA233.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA233.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA233.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA233.VIAL4000().getCAPLIC()+cRA233.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA233.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA233Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA233Request(request);
		
		return response;
    }

	public RA233Response RA233_AssignarAnalista(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA233Request request) {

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
        RA233 cRA233 = new RA233(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA233Response response = new RA233Response();
        RA233Output output = new RA233Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sXNUC = "";

		//FT 2018-06-18
        //Director
        cRA233.VIAL4000().setOS(os);
        cRA233.VIAL4000().setWSVERSION(wsVersion);
		cRA233.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sXNUC = request.getXNUC().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA233.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.MODIFICACAO,sToken, false, 
sCIF,sXNUC,
								cErrors);
			
			if (cRA233.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA233.OutputMessage().CIF().trim());
                output.setXNUC(cRA233.OutputMessage().XNUC().trim());

				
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
			viaHeader.setIndicativo(cRA233.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA233.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA233.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA233.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA233.VIAL4000().getSESSION());
			viaHeader.setToken(cRA233.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA233.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA233.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA233.VIAL4000().getCAPLIC()+cRA233.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA233.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA233Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA233Request(request);
		
		return response;
    }
		
		
}

