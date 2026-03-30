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

import centraldirector.RA139;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;

public class RAWebServices_139 {
    public RAWebServices_139(){
	 }
	public RA139Response RA139_Responsabilidades(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA139RequestHeader request) {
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
        RA139 cRA139 = new RA139(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA139Response response = new RA139Response();
        RA139Output output = new RA139Output();
		List<RA139Occurs> listOccurs = new ArrayList<RA139Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sIDOPERACOES_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA139.VIAL4000().setOS(os);
        cRA139.VIAL4000().setWSVERSION(wsVersion);
		cRA139.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sIDOPERACOES_PAG = request.getIDOPERACOES_PAG().trim() ;

		
        if (!hasError) {
			
			cRA139.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDGR,sIDOPERACOES_PAG,
						cErrors);
			
			if (cRA139.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA139.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA139.OutputMessage().CIF().trim());
                output.setIDGR(cRA139.OutputMessage().IDGR().trim());
                output.setIDOPERACOES_PAG(cRA139.OutputMessage().IDOPERACOES_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA139.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA139Occurs occursItem = new RA139Occurs();
			
                    occursItem.setIDOPERACOES(cRA139.OutputMessage().Get_D_IDOPERACOES(iCount).trim());
                    occursItem.setPRODUTO(cRA139.OutputMessage().Get_D_PRODUTO(iCount).trim());
                    occursItem.setDESCPROD(cRA139.OutputMessage().Get_D_DESCPROD(iCount).trim());
                    occursItem.setOPERACAO(cRA139.OutputMessage().Get_D_OPERACAO(iCount).trim());
                    occursItem.setMOEDA(cRA139.OutputMessage().Get_D_MOEDA(iCount).trim());
                    occursItem.setVALORINICIAL(cRA139.OutputMessage().Get_D_VALORINICIAL(iCount).trim());
                    occursItem.setDATAINICIO(cRA139.OutputMessage().Get_D_DATAINICIO(iCount).trim());
                    occursItem.setDATAFIM(cRA139.OutputMessage().Get_D_DATAFIM(iCount).trim());
                    occursItem.setSALDO(cRA139.OutputMessage().Get_D_SALDO(iCount).trim());
                    occursItem.setTAXA(cRA139.OutputMessage().Get_D_TAXA(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDOPERACOES_PAG(cRA139.OutputMessage().Get_D_IDOPERACOES(cRA139.VIAL4000().getOCORRENCIAS()));
				response.setRA139RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA139.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA139.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA139.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA139.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA139.VIAL4000().getSESSION());
			viaHeader.setToken(cRA139.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA139.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA139.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA139.VIAL4000().getCAPLIC()+cRA139.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA139.VIAL4000().getERRMSG());
			
        }
		
        response.setRA139ListOccurs(listOccurs);
		response.setRA139Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA139RequestHeader(request);
		
		return response;
	    
	
    }
}


