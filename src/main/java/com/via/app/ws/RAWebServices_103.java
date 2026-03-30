package com.via.app.ws;

import java.util.ArrayList;
import java.util.List;

import com.via.app.ws.message.requests.RA103Request;
import com.via.app.ws.message.responses.RA103Output;
import com.via.app.ws.message.responses.RA103Response;

import centraldirector.RA103;
import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.arq.Status;
import via.rest.arq.viaHeader;
import via.webservice.header.ErrorHeader;
public class RAWebServices_103 {
	public RAWebServices_103(){
    }
	public RA103Response RA103_BotaoRedirect(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,  RA103Request request) {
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
        RA103 cRA103 = new RA103(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA103Response response = new RA103Response();
        RA103Output output = new RA103Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCAPLIC = "";
        String sCOPCAO = "";
        String sITIPOBOTAO = "";

		//FT 2018-06-18
        //Director
        cRA103.VIAL4000().setOS(os);
        cRA103.VIAL4000().setWSVERSION(wsVersion);
		cRA103.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCAPLIC = request.getCAPLIC().trim() ;
    sCOPCAO = request.getCOPCAO().trim() ;
    sITIPOBOTAO = request.getITIPOBOTAO().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA103.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCAPLIC,sCOPCAO,sITIPOBOTAO,
								cErrors);
			
			if (cRA103.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCAPLIC(cRA103.OutputMessage().CAPLIC().trim());
                output.setCOPCAO(cRA103.OutputMessage().COPCAO().trim());
                output.setITIPOBOTAO(cRA103.OutputMessage().ITIPOBOTAO().trim());
                output.setCREDIRECT(cRA103.OutputMessage().CREDIRECT().trim());
                output.setCHVREDIR01(cRA103.OutputMessage().CHVREDIR01().trim());
                output.setCHVREDIR02(cRA103.OutputMessage().CHVREDIR02().trim());
                output.setCHVREDIR03(cRA103.OutputMessage().CHVREDIR03().trim());
                output.setCHVREDIR04(cRA103.OutputMessage().CHVREDIR04().trim());
                output.setCHVREDIR05(cRA103.OutputMessage().CHVREDIR05().trim());
                output.setCHVREDIR06(cRA103.OutputMessage().CHVREDIR06().trim());
                output.setCHVREDIR07(cRA103.OutputMessage().CHVREDIR07().trim());
                output.setCHVREDIR08(cRA103.OutputMessage().CHVREDIR08().trim());
                output.setCHVREDIR09(cRA103.OutputMessage().CHVREDIR09().trim());
                output.setCHVREDIR10(cRA103.OutputMessage().CHVREDIR10().trim());

				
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
			viaHeader.setIndicativo(cRA103.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA103.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA103.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA103.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA103.VIAL4000().getSESSION());
			viaHeader.setToken(cRA103.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA103.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA103.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA103.VIAL4000().getCAPLIC()+cRA103.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA103.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA103Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA103Request(request);
		
	    return response;
    }
		
		
}

