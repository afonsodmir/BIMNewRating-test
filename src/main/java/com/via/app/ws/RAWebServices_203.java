package com.via.app.ws;


import java.util.ArrayList;

import java.util.List;



import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import via.webservice.header.ErrorHeader;


import centraldirector.RA203;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;


import com.via.app.ws.message.requests.*;
import com.via.app.ws.message.responses.*;

public class RAWebServices_203 {
    public RAWebServices_203(){
   }//public RA119Response RA119_Alertas(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,  RA119RequestHeader request) {
	public RA203Response RA203_ConsultaRecursos(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA203Request request) {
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
        RA203 cRA203 = new RA203(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA203Response response = new RA203Response();
        RA203Output output = new RA203Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sIDGR = "";

		//FT 2018-06-18
        //Director
        cRA203.VIAL4000().setOS(os);
        cRA203.VIAL4000().setWSVERSION(wsVersion);
		cRA203.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA203.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sIDGR,
								cErrors);
			
			if (cRA203.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA203.OutputMessage().CIF().trim());
                output.setIDGR(cRA203.OutputMessage().IDGR().trim());
                output.setVOLUMEDEP(cRA203.OutputMessage().VOLUMEDEP().trim());
                output.setVALORTOTDP(cRA203.OutputMessage().VALORTOTDP().trim());
                output.setSALDOMEDM(cRA203.OutputMessage().SALDOMEDM().trim());
                output.setSALDOMEDT(cRA203.OutputMessage().SALDOMEDT().trim());
                output.setSALDOMEDS(cRA203.OutputMessage().SALDOMEDS().trim());

				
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
			viaHeader.setIndicativo(cRA203.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA203.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA203.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA203.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA203.VIAL4000().getSESSION());
			viaHeader.setToken(cRA203.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA203.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA203.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA203.VIAL4000().getCAPLIC()+cRA203.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA203.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA203Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA203Request(request);
		
	    return response;
    }
		
		
}

