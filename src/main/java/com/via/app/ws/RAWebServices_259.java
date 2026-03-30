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

import com.via.app.ws.message.requests.RA259RequestHeader;
import com.via.app.ws.message.responses.RA259Response;
import com.via.app.ws.message.responses.RA259Output;
import com.via.app.ws.message.responses.RA259Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA259;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_259 {
    public RAWebServices_259(){
    }

	public RA259Response RA259_ListaExercPend(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,RA259RequestHeader request) {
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
        RA259 cRA259 = new RA259(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA259Response response = new RA259Response();
        RA259Output output = new RA259Output();
		List<RA259Occurs> listOccurs = new ArrayList<RA259Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sCPESQUISA = "";
        String sIDGR_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA259.VIAL4000().setOS(os);
        cRA259.VIAL4000().setWSVERSION(wsVersion);
		cRA259.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sCPESQUISA = request.getCPESQUISA().trim() ;
    sIDGR_PAG = request.getIDGR_PAG().trim() ;

		
        if (!hasError) {
			
			cRA259.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sCPESQUISA,sIDGR_PAG,
						cErrors);
			
			if (cRA259.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA259.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA259.OutputMessage().CIF().trim());
                output.setCPESQUISA(cRA259.OutputMessage().CPESQUISA().trim());
                output.setIDGR_PAG(cRA259.OutputMessage().IDGR_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA259.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA259Occurs occursItem = new RA259Occurs();
			
                    occursItem.setIDGR(cRA259.OutputMessage().Get_D_IDGR(iCount).trim());
                    occursItem.setDTULTCALCULO(cRA259.OutputMessage().Get_D_DTULTCALCULO(iCount).trim());
                    occursItem.setMODELO(cRA259.OutputMessage().Get_D_MODELO(iCount).trim());
                    occursItem.setEXERCICIO(cRA259.OutputMessage().Get_D_EXERCICIO(iCount).trim());
                    occursItem.setVERSAO(cRA259.OutputMessage().Get_D_VERSAO(iCount).trim());
                    occursItem.setPD(cRA259.OutputMessage().Get_D_PD(iCount).trim());
                    occursItem.setGR(cRA259.OutputMessage().Get_D_GR(iCount).trim());
                    occursItem.setGR_RD(cRA259.OutputMessage().Get_D_GR_RD(iCount).trim());
                    occursItem.setINDAPL(cRA259.OutputMessage().Get_D_INDAPL(iCount).trim());
                    occursItem.setINDAPL_RD(cRA259.OutputMessage().Get_D_INDAPL_RD(iCount).trim());
                    occursItem.setINDREJ(cRA259.OutputMessage().Get_D_INDREJ(iCount).trim());
                    occursItem.setINDREJ_RD(cRA259.OutputMessage().Get_D_INDREJ_RD(iCount).trim());
                    occursItem.setGRREVISTO(cRA259.OutputMessage().Get_D_GRREVISTO(iCount).trim());
                    occursItem.setGRFINAL(cRA259.OutputMessage().Get_D_GRFINAL(iCount).trim());
                    occursItem.setRP(cRA259.OutputMessage().Get_D_RP(iCount).trim());																					 
                    occursItem.setDESTADO(cRA259.OutputMessage().Get_D_DESTADO(iCount).trim());
                    occursItem.setNIVELSERV(cRA259.OutputMessage().Get_D_NIVELSERV(iCount).trim());
                    occursItem.setDTLIMITE(cRA259.OutputMessage().Get_D_DTLIMITE(iCount).trim());
                    occursItem.setVALIDADE(cRA259.OutputMessage().Get_D_VALIDADE(iCount).trim());
                    occursItem.setINDCALCDF(cRA259.OutputMessage().Get_D_INDCALCDF(iCount).trim());
                    occursItem.setINDCALCDEST(cRA259.OutputMessage().Get_D_INDCALCDEST(iCount).trim());
                    occursItem.setINDCALCDCLI(cRA259.OutputMessage().Get_D_INDCALCDCLI(iCount).trim());
                    occursItem.setINDCALCSIMUL(cRA259.OutputMessage().Get_D_INDCALCSIMUL(iCount).trim());
                    occursItem.setINDCALCOB(cRA259.OutputMessage().Get_D_INDCALCOB(iCount).trim());										   
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDGR_PAG(cRA259.OutputMessage().Get_D_IDGR(cRA259.VIAL4000().getOCORRENCIAS()));
				response.setRA259RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA259.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA259.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA259.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA259.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA259.VIAL4000().getSESSION());
			viaHeader.setToken(cRA259.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA259.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA259.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA259.VIAL4000().getCAPLIC()+cRA259.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA259.VIAL4000().getERRMSG());
			
        }
		
        response.setRA259ListOccurs(listOccurs);
		response.setRA259Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA259RequestHeader(request);
		
		return response;
	    
	
    }
}


