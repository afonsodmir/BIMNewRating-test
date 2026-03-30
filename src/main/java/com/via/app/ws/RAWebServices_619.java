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

import com.via.app.ws.message.requests.RA619RequestHeader;
import com.via.app.ws.message.responses.RA619Response;
import com.via.app.ws.message.responses.RA619Output;
import com.via.app.ws.message.responses.RA619Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA619;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_619 {
    public RAWebServices_619(){
    }

	public RA619Response RA619_ListaHistDFDef(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA619RequestHeader request) {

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
        RA619 cRA619 = new RA619(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA619Response response = new RA619Response();
        RA619Output output = new RA619Output();
		List<RA619Occurs> listOccurs = new ArrayList<RA619Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA619.VIAL4000().setOS(os);
        cRA619.VIAL4000().setWSVERSION(wsVersion);
		cRA619.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO_PAG = request.getVERSAO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA619.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO_PAG,
						cErrors);
			
			if (cRA619.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA619.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA619.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA619.OutputMessage().EXERCICIO().trim());
                output.setVERSAO_PAG(cRA619.OutputMessage().VERSAO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA619.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA619Occurs occursItem = new RA619Occurs();
			
                    occursItem.setVERSAO(cRA619.OutputMessage().Get_D_VERSAO(iCount).trim());
                    occursItem.setVERSAO_RD(cRA619.OutputMessage().Get_D_VERSAO_RD(iCount).trim());
                    occursItem.setTEMPLATE(cRA619.OutputMessage().Get_D_TEMPLATE(iCount).trim());
                    occursItem.setESTADO(cRA619.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setXNUCCRI(cRA619.OutputMessage().Get_D_XNUCCRI(iCount).trim());
                    occursItem.setDTULTALT(cRA619.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDTAPROV(cRA619.OutputMessage().Get_D_DTAPROV(iCount).trim());
                    occursItem.setXNUCAPROV(cRA619.OutputMessage().Get_D_XNUCAPROV(iCount).trim());
                    occursItem.setDTVALID(cRA619.OutputMessage().Get_D_DTVALID(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setVERSAO_PAG(cRA619.OutputMessage().Get_D_VERSAO(cRA619.VIAL4000().getOCORRENCIAS()));
				response.setRA619RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA619.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA619.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA619.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA619.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA619.VIAL4000().getSESSION());
			viaHeader.setToken(cRA619.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA619.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA619.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA619.VIAL4000().getCAPLIC()+cRA619.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA619.VIAL4000().getERRMSG());
			
        }
		
        response.setRA619ListOccurs(listOccurs);
		response.setRA619Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA619RequestHeader(request);
		
		return response;
	    
	
    }
}


