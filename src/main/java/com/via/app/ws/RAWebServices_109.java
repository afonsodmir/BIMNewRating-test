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

import com.via.app.ws.message.requests.*;
import com.via.app.ws.message.responses.*;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA109;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_109 {
    public RAWebServices_109(){
    }
	public RA109Response RA109_ListaBotoes(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,  RA109RequestHeader request) {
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
        RA109 cRA109 = new RA109(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA109Response response = new RA109Response();
        RA109Output output = new RA109Output();
		List<RA109Occurs> listOccurs = new ArrayList<RA109Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCAPLIC = "";
        String sCOPCAO = "";
        String sXNUC = "";
        String sCHAVE1 = "";
        String sCHAVE2 = "";
        String sCHAVE3 = "";
        String sCHAVE4 = "";
        String sCHAVE5 = "";
  
        //FT 2018-06-18
        //Director
        cRA109.VIAL4000().setOS(os);
        cRA109.VIAL4000().setWSVERSION(wsVersion);
		cRA109.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCAPLIC = request.getCAPLIC().trim() ;
    sCOPCAO = request.getCOPCAO().trim() ;
    sXNUC = request.getXNUC().trim() ;
    sCHAVE1 = request.getCHAVE1().trim() ;
    sCHAVE2 = request.getCHAVE2().trim() ;
    sCHAVE3 = request.getCHAVE3().trim() ;
    sCHAVE4 = request.getCHAVE4().trim() ;
    sCHAVE5 = request.getCHAVE5().trim() ;

		
        if (!hasError) {
			
			cRA109.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCAPLIC,sCOPCAO,sXNUC,sCHAVE1,sCHAVE2,sCHAVE3,sCHAVE4,sCHAVE5,
						cErrors);
			
			if (cRA109.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA109.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCAPLIC(cRA109.OutputMessage().CAPLIC().trim());
                output.setCOPCAO(cRA109.OutputMessage().COPCAO().trim());
                output.setXNUC(cRA109.OutputMessage().XNUC().trim());
                output.setCHAVE1(cRA109.OutputMessage().CHAVE1().trim());
                output.setCHAVE2(cRA109.OutputMessage().CHAVE2().trim());
                output.setCHAVE3(cRA109.OutputMessage().CHAVE3().trim());
                output.setCHAVE4(cRA109.OutputMessage().CHAVE4().trim());
                output.setCHAVE5(cRA109.OutputMessage().CHAVE5().trim());
			
				for (int iCount = 1; iCount <= cRA109.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA109Occurs occursItem = new RA109Occurs();
			
                    occursItem.setCBOTAO(cRA109.OutputMessage().Get_D_CBOTAO(iCount).trim());
                    occursItem.setESTADO(cRA109.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setCREDIRECT(cRA109.OutputMessage().Get_D_CREDIRECT(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
				response.setRA109RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA109.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA109.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA109.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA109.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA109.VIAL4000().getSESSION());
			viaHeader.setToken(cRA109.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA109.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA109.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA109.VIAL4000().getCAPLIC()+cRA109.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA109.VIAL4000().getERRMSG());
			
        }
		
        response.setRA109ListOccurs(listOccurs);
		response.setRA109Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA109RequestHeader(request);
		
		return response;
	    
	
    }
}

