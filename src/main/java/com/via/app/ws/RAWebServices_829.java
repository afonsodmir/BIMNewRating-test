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

import com.via.app.ws.message.requests.RA829RequestHeader;
import com.via.app.ws.message.responses.RA829Response;
import com.via.app.ws.message.responses.RA829Output;
import com.via.app.ws.message.responses.RA829Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA829;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_829 {
    public RAWebServices_829(){
    }
	public RA829Response RA829_DetalheIDDest(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA829RequestHeader request) {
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
        RA829 cRA829 = new RA829(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA829Response response = new RA829Response();
        RA829Output output = new RA829Output();
		List<RA829Occurs> listOccurs = new ArrayList<RA829Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDDEST = "";
        String sATRIBUTOS = "";
        String sDTULTALT = "";
        String sNCAMPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA829.VIAL4000().setOS(os);
        cRA829.VIAL4000().setWSVERSION(wsVersion);
		cRA829.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDDEST = request.getIDDEST().trim() ;
    sATRIBUTOS = request.getATRIBUTOS().trim() ;
    sDTULTALT = request.getDTULTALT().trim() ;
    sNCAMPO_PAG = request.getNCAMPO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA829.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDDEST,sATRIBUTOS,sDTULTALT,sNCAMPO_PAG,
						cErrors);
			
			if (cRA829.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA829.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA829.OutputMessage().CIF().trim());
                output.setIDDEST(cRA829.OutputMessage().IDDEST().trim());
                output.setATRIBUTOS(cRA829.OutputMessage().ATRIBUTOS().trim());
                output.setDTULTALT(cRA829.OutputMessage().DTULTALT().trim());
                output.setNCAMPO_PAG(cRA829.OutputMessage().NCAMPO_PAG().trim());
                output.setDTEXTANT(cRA829.OutputMessage().DTEXTANT().trim());
                output.setDTEXTACT(cRA829.OutputMessage().DTEXTACT().trim());
                output.setIREDIRECT(cRA829.OutputMessage().IREDIRECT().trim());
                output.setCREDIRECT(cRA829.OutputMessage().CREDIRECT().trim());
                output.setCHVREDIR01(cRA829.OutputMessage().CHVREDIR01().trim());
                output.setCHVREDIR02(cRA829.OutputMessage().CHVREDIR02().trim());
                output.setCHVREDIR03(cRA829.OutputMessage().CHVREDIR03().trim());
                output.setCHVREDIR04(cRA829.OutputMessage().CHVREDIR04().trim());
                output.setCHVREDIR05(cRA829.OutputMessage().CHVREDIR05().trim());
                output.setCHVREDIR06(cRA829.OutputMessage().CHVREDIR06().trim());
			
				for (int iCount = 1; iCount <= cRA829.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA829Occurs occursItem = new RA829Occurs();
			
                    occursItem.setNCAMPO(cRA829.OutputMessage().Get_D_NCAMPO(iCount).trim());
                    occursItem.setATRIBUTO(cRA829.OutputMessage().Get_D_ATRIBUTO(iCount).trim());
                    occursItem.setVALORANT(cRA829.OutputMessage().Get_D_VALORANT(iCount).trim());
                    occursItem.setVALORACT(cRA829.OutputMessage().Get_D_VALORACT(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setNCAMPO_PAG(cRA829.OutputMessage().Get_D_NCAMPO(cRA829.VIAL4000().getOCORRENCIAS()));
				response.setRA829RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA829.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA829.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA829.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA829.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA829.VIAL4000().getSESSION());
			viaHeader.setToken(cRA829.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA829.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA829.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA829.VIAL4000().getCAPLIC()+cRA829.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA829.VIAL4000().getERRMSG());
			
        }
		
        response.setRA829ListOccurs(listOccurs);
		response.setRA829Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA829RequestHeader(request);
		
		return response;
	    
	
    }
}


