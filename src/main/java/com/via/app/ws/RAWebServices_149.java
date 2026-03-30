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

import centraldirector.RA149;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_149 {
    public RAWebServices_149(){
    }

	public RA149Response RA149_CentralRisco(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,  RA149RequestHeader request) {
		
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
        RA149 cRA149 = new RA149(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA149Response response = new RA149Response();
        RA149Output output = new RA149Output();
		List<RA149Occurs> listOccurs = new ArrayList<RA149Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sTIPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA149.VIAL4000().setOS(os);
        cRA149.VIAL4000().setWSVERSION(wsVersion);
		cRA149.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sTIPO_PAG = request.getTIPO_PAG().trim() ;
		
        if (!hasError) {
			
			cRA149.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDGR,sTIPO_PAG,
						cErrors);
			
			if (cRA149.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA149.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA149.OutputMessage().CIF().trim());
                output.setIDGR(cRA149.OutputMessage().IDGR().trim());
                output.setTIPO_PAG(cRA149.OutputMessage().TIPO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA149.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA149Occurs occursItem = new RA149Occurs();
			
                    occursItem.setTIPO(cRA149.OutputMessage().Get_D_TIPO(iCount).trim());
                    occursItem.setTIPODESC(cRA149.OutputMessage().Get_D_TIPODESC(iCount).trim());
                    occursItem.setVALOROIC(cRA149.OutputMessage().Get_D_VALOROIC(iCount).trim());
                    occursItem.setVALORBIM(cRA149.OutputMessage().Get_D_VALORBIM(iCount).trim());
                    occursItem.setNCENTRISCO(cRA149.OutputMessage().Get_D_NCENTRISCO(iCount).trim());
                    occursItem.setQUOTA(cRA149.OutputMessage().Get_D_QUOTA(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setTIPO_PAG(cRA149.OutputMessage().Get_D_TIPO(cRA149.VIAL4000().getOCORRENCIAS()));
				response.setRA149RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA149.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA149.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA149.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA149.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA149.VIAL4000().getSESSION());
			viaHeader.setToken(cRA149.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA149.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA149.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA149.VIAL4000().getCAPLIC()+cRA149.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA149.VIAL4000().getERRMSG());
			
        }
		
        response.setRA149ListOccurs(listOccurs);
		response.setRA149Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA149RequestHeader(request);
		
		return response;
	    
	
    }
}


