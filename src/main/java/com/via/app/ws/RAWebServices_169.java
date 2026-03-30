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

import com.via.app.ws.message.requests.RA169RequestHeader;
import com.via.app.ws.message.responses.RA169Response;
import com.via.app.ws.message.responses.RA169Output;
import com.via.app.ws.message.responses.RA169Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA169;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_169 {
    public RAWebServices_169(){
    }

	public RA169Response RA169_ListaComentGR(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion , RA169RequestHeader request) {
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
        RA169 cRA169 = new RA169(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA169Response response = new RA169Response();
        RA169Output output = new RA169Output();
		List<RA169Occurs> listOccurs = new ArrayList<RA169Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sIDCOMENT_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA169.VIAL4000().setOS(os);
        cRA169.VIAL4000().setWSVERSION(wsVersion);
		cRA169.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sIDCOMENT_PAG = request.getIDCOMENT_PAG().trim() ;

		
        if (!hasError) {
			
			cRA169.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDGR,sIDCOMENT_PAG,
						cErrors);
			
			if (cRA169.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA169.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA169.OutputMessage().CIF().trim());
                output.setIDGR(cRA169.OutputMessage().IDGR().trim());
                output.setIDCOMENT_PAG(cRA169.OutputMessage().IDCOMENT_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA169.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA169Occurs occursItem = new RA169Occurs();
			
                    occursItem.setIDCOMENT(cRA169.OutputMessage().Get_D_IDCOMENT(iCount).trim());
                    occursItem.setINDANEXO(cRA169.OutputMessage().Get_D_INDANEXO(iCount).trim());
                    occursItem.setORIGCOMENT(cRA169.OutputMessage().Get_D_ORIGCOMENT(iCount).trim());
                    occursItem.setCOMENTARIO(cRA169.OutputMessage().Get_D_COMENTARIO(iCount).trim());
                    occursItem.setXNUC(cRA169.OutputMessage().Get_D_XNUC(iCount).trim());
                    occursItem.setDATAHORA(cRA169.OutputMessage().Get_D_DATAHORA(iCount).trim());
                    occursItem.setCOMCOMP_RD(cRA169.OutputMessage().Get_D_COMCOMP_RD(iCount).trim());
                    occursItem.setUPDCOMENT_RD(cRA169.OutputMessage().Get_D_UPDCOMENT_RD(iCount).trim());
                    occursItem.setDELCOMENT_RD(cRA169.OutputMessage().Get_D_DELCOMENT_RD(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDCOMENT_PAG(cRA169.OutputMessage().Get_D_IDCOMENT(cRA169.VIAL4000().getOCORRENCIAS()));
				response.setRA169RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA169.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA169.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA169.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA169.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA169.VIAL4000().getSESSION());
			viaHeader.setToken(cRA169.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA169.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA169.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA169.VIAL4000().getCAPLIC()+cRA169.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA169.VIAL4000().getERRMSG());
			
        }
		
        response.setRA169ListOccurs(listOccurs);
		response.setRA169Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA169RequestHeader(request);
		
		return response;
	    
	
    }
}


