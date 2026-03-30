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

import com.via.app.ws.message.requests.RA579RequestHeader;
import com.via.app.ws.message.responses.RA579Response;
import com.via.app.ws.message.responses.RA579Output;
import com.via.app.ws.message.responses.RA579Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA579;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_579 {

    public RAWebServices_579(){
    }
	public RA579Response RA579_ListaExercPend(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA579RequestHeader request) {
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
        RA579 cRA579 = new RA579(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA579Response response = new RA579Response();
        RA579Output output = new RA579Output();
		List<RA579Occurs> listOccurs = new ArrayList<RA579Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA579.VIAL4000().setOS(os);
        cRA579.VIAL4000().setWSVERSION(wsVersion);
		cRA579.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO_PAG = request.getEXERCICIO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA579.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO_PAG,
						cErrors);
			
			if (cRA579.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA579.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA579.OutputMessage().CIF().trim());
                output.setEXERCICIO_PAG(cRA579.OutputMessage().EXERCICIO_PAG().trim());

			
				for (int iCount = 1; iCount <= cRA579.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA579Occurs occursItem = new RA579Occurs();
			
                    occursItem.setEXERCICIO(cRA579.OutputMessage().Get_D_EXERCICIO(iCount).trim());
                    occursItem.setVERSAO(cRA579.OutputMessage().Get_D_VERSAO(iCount).trim());
                    occursItem.setVERSAO_RD(cRA579.OutputMessage().Get_D_VERSAO_RD(iCount).trim());																								   
                    occursItem.setDTCRIACAO(cRA579.OutputMessage().Get_D_DTCRIACAO(iCount).trim());
                    occursItem.setDTULTALT(cRA579.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDESCESTADO(cRA579.OutputMessage().Get_D_DESCESTADO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setEXERCICIO_PAG(cRA579.OutputMessage().Get_D_EXERCICIO(cRA579.VIAL4000().getOCORRENCIAS()));
				response.setRA579RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA579.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA579.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA579.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA579.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA579.VIAL4000().getSESSION());
			viaHeader.setToken(cRA579.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA579.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA579.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA579.VIAL4000().getCAPLIC()+cRA579.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA579.VIAL4000().getERRMSG());
			
        }
		
        response.setRA579ListOccurs(listOccurs);
		response.setRA579Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA579RequestHeader(request);
		
		return response;
	    
	
    }
}


