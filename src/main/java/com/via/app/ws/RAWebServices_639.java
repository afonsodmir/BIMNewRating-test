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

import com.via.app.ws.message.requests.RA639RequestHeader;
import com.via.app.ws.message.responses.RA639Response;
import com.via.app.ws.message.responses.RA639Output;
import com.via.app.ws.message.responses.RA639Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA639;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_639 {


    public RAWebServices_639(){
    }

	public RA639Response RA639_ListaCheckPoints(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA639RequestHeader request) {
	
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
        RA639 cRA639 = new RA639(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA639Response response = new RA639Response();
        RA639Output output = new RA639Output();
		List<RA639Occurs> listOccurs = new ArrayList<RA639Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDCHECKPOINT_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA639.VIAL4000().setOS(os);
        cRA639.VIAL4000().setWSVERSION(wsVersion);
		cRA639.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDCHECKPOINT_PAG = request.getIDCHECKPOINT_PAG().trim() ;

		
        if (!hasError) {
			
			cRA639.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO,sIDCHECKPOINT_PAG,
						cErrors);
			
			if (cRA639.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA639.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA639.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA639.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA639.OutputMessage().VERSAO().trim());
                output.setIDCHECKPOINT_PAG(cRA639.OutputMessage().IDCHECKPOINT_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA639.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA639Occurs occursItem = new RA639Occurs();
			
                    occursItem.setIDCHECKPOINT(cRA639.OutputMessage().Get_D_IDCHECKPOINT(iCount).trim());
                    occursItem.setCHECKPOINT(cRA639.OutputMessage().Get_D_CHECKPOINT(iCount).trim());
                    occursItem.setVALIDADO(cRA639.OutputMessage().Get_D_VALIDADO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDCHECKPOINT_PAG(cRA639.OutputMessage().Get_D_IDCHECKPOINT(cRA639.VIAL4000().getOCORRENCIAS()));
				response.setRA639RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA639.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA639.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA639.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA639.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA639.VIAL4000().getSESSION());
			viaHeader.setToken(cRA639.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA639.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA639.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA639.VIAL4000().getCAPLIC()+cRA639.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA639.VIAL4000().getERRMSG());
			
        }
		
        response.setRA639ListOccurs(listOccurs);
		response.setRA639Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA639RequestHeader(request);
		
		return response;
	    
	
    }
}


