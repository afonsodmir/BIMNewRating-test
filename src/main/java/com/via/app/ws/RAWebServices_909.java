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

import com.via.app.ws.message.requests.RA909RequestHeader;
import com.via.app.ws.message.responses.RA909Response;
import com.via.app.ws.message.responses.RA909Output;
import com.via.app.ws.message.responses.RA909Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA909;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;

public class RAWebServices_909 {



    public RAWebServices_909(){
    }


	public RA909Response RA909_ListaMapas(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA909RequestHeader request) {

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
        RA909 cRA909 = new RA909(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA909Response response = new RA909Response();
        RA909Output output = new RA909Output();
		List<RA909Occurs> listOccurs = new ArrayList<RA909Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sIDMAPA_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA909.VIAL4000().setOS(os);
        cRA909.VIAL4000().setWSVERSION(wsVersion);
		cRA909.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sIDMAPA_PAG = request.getIDMAPA_PAG().trim() ;

		
        if (!hasError) {
			
			cRA909.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sIDMAPA_PAG,
						cErrors);
			
			if (cRA909.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA909.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setIDMAPA_PAG(cRA909.OutputMessage().IDMAPA_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA909.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA909Occurs occursItem = new RA909Occurs();
			
                    occursItem.setIDMAPA(cRA909.OutputMessage().Get_D_IDMAPA(iCount).trim());
                    occursItem.setDESCMAPA(cRA909.OutputMessage().Get_D_DESCMAPA(iCount).trim());
                    occursItem.setSOLICITMAPA_RD(cRA909.OutputMessage().Get_D_SOLICITMAPA_RD(iCount).trim());
                    occursItem.setRESULTMAPA_RD(cRA909.OutputMessage().Get_D_RESULTMAPA_RD(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDMAPA_PAG(cRA909.OutputMessage().Get_D_IDMAPA(cRA909.VIAL4000().getOCORRENCIAS()));
				response.setRA909RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA909.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA909.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA909.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA909.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA909.VIAL4000().getSESSION());
			viaHeader.setToken(cRA909.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA909.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA909.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA909.VIAL4000().getCAPLIC()+cRA909.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA909.VIAL4000().getERRMSG());
			
        }
		
        response.setRA909ListOccurs(listOccurs);
		response.setRA909Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA909RequestHeader(request);
		
		return response;
	    
	
    }
}


