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

import com.via.app.ws.message.requests.RA569RequestHeader;
import com.via.app.ws.message.responses.RA569Response;
import com.via.app.ws.message.responses.RA569Output;
import com.via.app.ws.message.responses.RA569Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA569;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_569 {
    public RAWebServices_569(){
    }

	public RA569Response RA569_ListaComentExerc(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion , RA569RequestHeader request) {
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
        RA569 cRA569 = new RA569(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA569Response response = new RA569Response();
        RA569Output output = new RA569Output();
		List<RA569Occurs> listOccurs = new ArrayList<RA569Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDCOMENT_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA569.VIAL4000().setOS(os);
        cRA569.VIAL4000().setWSVERSION(wsVersion);
		cRA569.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDCOMENT_PAG = request.getIDCOMENT_PAG().trim() ;

		
        if (!hasError) {
			
			cRA569.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO,sIDCOMENT_PAG,
						cErrors);
			
			if (cRA569.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA569.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA569.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA569.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA569.OutputMessage().VERSAO().trim());
                output.setIDCOMENT_PAG(cRA569.OutputMessage().IDCOMENT_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA569.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA569Occurs occursItem = new RA569Occurs();
			
                    occursItem.setIDCOMENT(cRA569.OutputMessage().Get_D_IDCOMENT(iCount).trim());
                    occursItem.setINDANEXO(cRA569.OutputMessage().Get_D_INDANEXO(iCount).trim());
                    occursItem.setORIGCOMENT(cRA569.OutputMessage().Get_D_ORIGCOMENT(iCount).trim());
                    occursItem.setCOMENTARIO(cRA569.OutputMessage().Get_D_COMENTARIO(iCount).trim());
                    occursItem.setXNUC(cRA569.OutputMessage().Get_D_XNUC(iCount).trim());
                    occursItem.setDATAHORA(cRA569.OutputMessage().Get_D_DATAHORA(iCount).trim());
                    occursItem.setCOMCOMP_RD(cRA569.OutputMessage().Get_D_COMCOMP_RD(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDCOMENT_PAG(cRA569.OutputMessage().Get_D_IDCOMENT(cRA569.VIAL4000().getOCORRENCIAS()));
				response.setRA569RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA569.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA569.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA569.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA569.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA569.VIAL4000().getSESSION());
			viaHeader.setToken(cRA569.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA569.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA569.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA569.VIAL4000().getCAPLIC()+cRA569.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA569.VIAL4000().getERRMSG());
			
        }
		
        response.setRA569ListOccurs(listOccurs);
		response.setRA569Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA569RequestHeader(request);
		
		return response;
	    
	
    }
}


