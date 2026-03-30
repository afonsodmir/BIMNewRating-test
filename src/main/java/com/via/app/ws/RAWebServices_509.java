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

import com.via.app.ws.message.requests.RA509RequestHeader;
import com.via.app.ws.message.responses.RA509Response;
import com.via.app.ws.message.responses.RA509Output;
import com.via.app.ws.message.responses.RA509Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA509;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_509 {
    public RAWebServices_509(){
    }
	public RA509Response RA509_ListaExercPend(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA509RequestHeader request) {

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
        RA509 cRA509 = new RA509(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA509Response response = new RA509Response();
        RA509Output output = new RA509Output();
		List<RA509Occurs> listOccurs = new ArrayList<RA509Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sNOME = "";						  
        String sEXERCICIO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA509.VIAL4000().setOS(os);
        cRA509.VIAL4000().setWSVERSION(wsVersion);
		cRA509.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sNOME = request.getNOME().trim() ;									  
    sEXERCICIO_PAG = request.getEXERCICIO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA509.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sNOME,sEXERCICIO_PAG,
						cErrors);
			
			if (cRA509.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA509.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA509.OutputMessage().CIF().trim());
                output.setNOME(cRA509.OutputMessage().NOME().trim());																	 
                output.setEXERCICIO_PAG(cRA509.OutputMessage().EXERCICIO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA509.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA509Occurs occursItem = new RA509Occurs();
			
                    occursItem.setEXERCICIO(cRA509.OutputMessage().Get_D_EXERCICIO(iCount).trim());
					occursItem.setEXERCICIO_RD(cRA509.OutputMessage().Get_D_EXERCICIO_RD(iCount).trim());																					 
                    occursItem.setVERSAOVIG(cRA509.OutputMessage().Get_D_VERSAOVIG(iCount).trim());
                    occursItem.setVERSAOVIG_RD(cRA509.OutputMessage().Get_D_VERSAOVIG_RD(iCount).trim());
                    occursItem.setVERSAOCUR(cRA509.OutputMessage().Get_D_VERSAOCUR(iCount).trim());
                    occursItem.setVERSAOCUR_RD(cRA509.OutputMessage().Get_D_VERSAOCUR_RD(iCount).trim());
                    occursItem.setDTCRIACAO(cRA509.OutputMessage().Get_D_DTCRIACAO(iCount).trim());
                    occursItem.setDTULTALT(cRA509.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDESCESTADO(cRA509.OutputMessage().Get_D_DESCESTADO(iCount).trim());
                    listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setEXERCICIO_PAG(cRA509.OutputMessage().Get_D_EXERCICIO(cRA509.VIAL4000().getOCORRENCIAS()));
				response.setRA509RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA509.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA509.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA509.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA509.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA509.VIAL4000().getSESSION());
			viaHeader.setToken(cRA509.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA509.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA509.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA509.VIAL4000().getCAPLIC()+cRA509.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA509.VIAL4000().getERRMSG());
			
        }
		
        response.setRA509ListOccurs(listOccurs);
		response.setRA509Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA509RequestHeader(request);
		
		return response;
	    
	
    }
}


