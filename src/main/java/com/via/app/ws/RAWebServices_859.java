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

import com.via.app.ws.message.requests.RA859RequestHeader;
import com.via.app.ws.message.responses.RA859Response;
import com.via.app.ws.message.responses.RA859Output;
import com.via.app.ws.message.responses.RA859Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA859;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_859 {
    public RAWebServices_859(){
    }

	public RA859Response RA859_ListaHistDFProv(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA859RequestHeader request) {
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
        RA859 cRA859 = new RA859(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA859Response response = new RA859Response();
        RA859Output output = new RA859Output();
		List<RA859Occurs> listOccurs = new ArrayList<RA859Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA859.VIAL4000().setOS(os);
        cRA859.VIAL4000().setWSVERSION(wsVersion);
		cRA859.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO_PAG = request.getVERSAO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA859.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO_PAG,
						cErrors);
			
			if (cRA859.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA859.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA859.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA859.OutputMessage().EXERCICIO().trim());
                output.setVERSAO_PAG(cRA859.OutputMessage().VERSAO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA859.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA859Occurs occursItem = new RA859Occurs();
			
                    occursItem.setVERSAO(cRA859.OutputMessage().Get_D_VERSAO(iCount).trim());
                    occursItem.setVERSAO_RD(cRA859.OutputMessage().Get_D_VERSAO_RD(iCount).trim());
                    occursItem.setTEMPLATE(cRA859.OutputMessage().Get_D_TEMPLATE(iCount).trim());
                    occursItem.setESTADO(cRA859.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setXNUCCRI(cRA859.OutputMessage().Get_D_XNUCCRI(iCount).trim());
                    occursItem.setDTULTALT(cRA859.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDTAPROV(cRA859.OutputMessage().Get_D_DTAPROV(iCount).trim());
                    occursItem.setXNUCAPROV(cRA859.OutputMessage().Get_D_XNUCAPROV(iCount).trim());
                    occursItem.setDTVALID(cRA859.OutputMessage().Get_D_DTVALID(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setVERSAO_PAG(cRA859.OutputMessage().Get_D_VERSAO(cRA859.VIAL4000().getOCORRENCIAS()));
				response.setRA859RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA859.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA859.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA859.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA859.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA859.VIAL4000().getSESSION());
			viaHeader.setToken(cRA859.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA859.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA859.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA859.VIAL4000().getCAPLIC()+cRA859.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA859.VIAL4000().getERRMSG());
			
        }
		
        response.setRA859ListOccurs(listOccurs);
		response.setRA859Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA859RequestHeader(request);
		
		return response;
	    
	
    }
}


