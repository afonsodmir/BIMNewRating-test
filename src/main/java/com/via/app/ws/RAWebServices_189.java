package com.via.app.ws;

import java.util.ArrayList;
import java.util.List;



import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import com.via.app.ws.message.requests.*;
import com.via.app.ws.message.responses.*;

import via.webservice.header.ErrorHeader;


import centraldirector.RA189;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;



public class RAWebServices_189 {
    public RAWebServices_189(){
    }
	public RA189Response RA189_ListBoxs(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA189RequestHeader request) {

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
        RA189 cRA189 = new RA189(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA189Response response = new RA189Response();
        RA189Output output = new RA189Output();
		List<RA189Occurs> listOccurs = new ArrayList<RA189Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCODTABLE = "";
        String sCAMPOF = "";
        String sCAMPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA189.VIAL4000().setOS(os);
        cRA189.VIAL4000().setWSVERSION(wsVersion);
		cRA189.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCODTABLE = request.getCODTABLE().trim() ;
    sCAMPOF = request.getCAMPOF().trim() ;
    sCAMPO_PAG = request.getCAMPO_PAG().trim() ;
		
        if (!hasError) {
			
			cRA189.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCODTABLE,sCAMPOF,sCAMPO_PAG,
						cErrors);
			
			if (cRA189.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA189.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCODTABLE(cRA189.OutputMessage().CODTABLE().trim());
                output.setCAMPOF(cRA189.OutputMessage().CAMPOF().trim());																		 
                output.setCAMPO_PAG(cRA189.OutputMessage().CAMPO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA189.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA189Occurs occursItem = new RA189Occurs();
			
                    occursItem.setCAMPO(cRA189.OutputMessage().Get_D_CAMPO(iCount).trim());
                    occursItem.setDESCRITIVO(cRA189.OutputMessage().Get_D_DESCRITIVO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setCAMPO_PAG(cRA189.OutputMessage().Get_D_CAMPO(cRA189.VIAL4000().getOCORRENCIAS()));
				response.setRA189RequestHeader(request);
			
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

			} else {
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
			viaHeader.setIndicativo(cRA189.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA189.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA189.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA189.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA189.VIAL4000().getSESSION());
			viaHeader.setToken(cRA189.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA189.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA189.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA189.VIAL4000().getCAPLIC()+cRA189.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA189.VIAL4000().getERRMSG());
			
        }
		
        response.setRA189ListOccurs(listOccurs);
		response.setRA189Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA189RequestHeader(request);
		
		return response;
	    
	
    }
}


