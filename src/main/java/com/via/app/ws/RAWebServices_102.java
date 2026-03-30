package com.via.app.ws;

import java.util.ArrayList;
import java.util.List;

import com.via.app.ws.message.requests.RA102Request;
import com.via.app.ws.message.responses.RA102Output;
import com.via.app.ws.message.responses.RA102Response;

import centraldirector.RA102;
import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.arq.Status;
import via.rest.arq.viaHeader;
import via.webservice.header.ErrorHeader;

public class RAWebServices_102 {
		public RAWebServices_102(){
    }
	public RA102Response RA102_ValidaAcesso(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA102Request request) {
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
        RA102 cRA102 = new RA102(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA102Response response = new RA102Response();
        RA102Output output = new RA102Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sXNUC = "";
        String sCAPLIC = "";
        String sCOPCAO = "";
		String sCSUBOPCAO = "";
		//FT 2018-06-18
        //Director
        cRA102.VIAL4000().setOS(os);
        cRA102.VIAL4000().setWSVERSION(wsVersion);
		cRA102.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sXNUC = request.getXNUC().trim() ;
    sCAPLIC = request.getCAPLIC().trim() ;
    sCOPCAO = request.getCOPCAO().trim() ;
    sCSUBOPCAO = request.getCSUBOPCAO().trim();    
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA102.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sXNUC,sCAPLIC,sCOPCAO,sCSUBOPCAO,
								cErrors);
			
			if (cRA102.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setXNUC(cRA102.OutputMessage().XNUC().trim());
                output.setCAPLIC(cRA102.OutputMessage().CAPLIC().trim());
                output.setCOPCAO(cRA102.OutputMessage().COPCAO().trim());
                output.setCSUBOPCAO(cRA102.OutputMessage().CSUBOPCAO().trim());
                output.setIACESSO(cRA102.OutputMessage().IACESSO().trim());
                output.setCREDIRECT(cRA102.OutputMessage().CREDIRECT().trim());
                output.setCHVREDIR01(cRA102.OutputMessage().CHVREDIR01().trim());
                output.setCHVREDIR02(cRA102.OutputMessage().CHVREDIR02().trim());
                output.setCHVREDIR03(cRA102.OutputMessage().CHVREDIR03().trim());
                output.setCHVREDIR04(cRA102.OutputMessage().CHVREDIR04().trim());
                output.setCHVREDIR05(cRA102.OutputMessage().CHVREDIR05().trim());
                output.setCHVREDIR06(cRA102.OutputMessage().CHVREDIR06().trim());																 

				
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
			viaHeader.setIndicativo(cRA102.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA102.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA102.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA102.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA102.VIAL4000().getSESSION());
			viaHeader.setToken(cRA102.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA102.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA102.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA102.VIAL4000().getCAPLIC()+cRA102.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA102.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA102Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA102Request(request);
		
	    return response;
    }
		
		
}

