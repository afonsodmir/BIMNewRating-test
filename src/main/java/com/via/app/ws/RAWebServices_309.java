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

import com.via.app.ws.message.requests.RA309RequestHeader;
import com.via.app.ws.message.responses.RA309Response;
import com.via.app.ws.message.responses.RA309Output;
import com.via.app.ws.message.responses.RA309Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA309;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_309 {
    public RAWebServices_309(){
    }

	public RA309Response RA309_DistribCapitalRVA(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA309RequestHeader request) {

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
        RA309 cRA309 = new RA309(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA309Response response = new RA309Response();
        RA309Output output = new RA309Output();
		List<RA309Occurs> listOccurs = new ArrayList<RA309Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
  
        //FT 2018-06-18
        //Director
        cRA309.VIAL4000().setOS(os);
        cRA309.VIAL4000().setWSVERSION(wsVersion);
		cRA309.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;


		
        if (!hasError) {
			
			cRA309.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO,
						cErrors);
			
			if (cRA309.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA309.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA309.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA309.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA309.OutputMessage().VERSAO().trim());
			
				for (int iCount = 1; iCount <= cRA309.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA309Occurs occursItem = new RA309Occurs();
			
                    occursItem.setINDICE(cRA309.OutputMessage().Get_D_INDICE(iCount).trim());
                    occursItem.setNOME(cRA309.OutputMessage().Get_D_NOME(iCount).trim());
                    occursItem.setCAPSOCIAL(cRA309.OutputMessage().Get_D_CAPSOCIAL(iCount).trim());
                    occursItem.setCLIENTEBIM(cRA309.OutputMessage().Get_D_CLIENTEBIM(iCount).trim());
                    occursItem.setDATA(cRA309.OutputMessage().Get_D_DATA(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
				response.setRA309RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA309.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA309.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA309.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA309.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA309.VIAL4000().getSESSION());
			viaHeader.setToken(cRA309.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA309.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA309.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA309.VIAL4000().getCAPLIC()+cRA309.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA309.VIAL4000().getERRMSG());
			
        }
		
        response.setRA309ListOccurs(listOccurs);
		response.setRA309Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA309RequestHeader(request);
		
		return response;
	    
	
    }
}


