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

import com.via.app.ws.message.responses.RA819Response;
import com.via.app.ws.message.responses.RA819Output;
import com.via.app.ws.message.responses.RA819Occurs;
import com.via.app.ws.message.requests.RA819RequestHeader;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA819;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_819 {

    public RAWebServices_819(){
    }
	public RA819Response RA819_DetalheDadosCliente(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA819RequestHeader request) {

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
        RA819 cRA819 = new RA819(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA819Response response = new RA819Response();
        RA819Output output = new RA819Output();
		List<RA819Occurs> listOccurs = new ArrayList<RA819Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sVERSAO = "";
        String sATRIBUTOS = "";
        String sDTULTALT = "";
        String sNCAMPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA819.VIAL4000().setOS(os);
        cRA819.VIAL4000().setWSVERSION(wsVersion);
		cRA819.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sATRIBUTOS = request.getATRIBUTOS().trim() ;
    sDTULTALT = request.getDTULTALT().trim() ;
    sNCAMPO_PAG = request.getNCAMPO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA819.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sVERSAO,sATRIBUTOS,sDTULTALT,sNCAMPO_PAG,
						cErrors);
			
			if (cRA819.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA819.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA819.OutputMessage().CIF().trim());
                output.setVERSAO(cRA819.OutputMessage().VERSAO().trim());
                output.setATRIBUTOS(cRA819.OutputMessage().ATRIBUTOS().trim());
                output.setDTULTALT(cRA819.OutputMessage().DTULTALT().trim());
                output.setNCAMPO_PAG(cRA819.OutputMessage().NCAMPO_PAG().trim());
                output.setIREDIRECT(cRA819.OutputMessage().IREDIRECT().trim());
                output.setCREDIRECT(cRA819.OutputMessage().CREDIRECT().trim());
                output.setCHVREDIR01(cRA819.OutputMessage().CHVREDIR01().trim());
                output.setCHVREDIR02(cRA819.OutputMessage().CHVREDIR02().trim());
                output.setCHVREDIR03(cRA819.OutputMessage().CHVREDIR03().trim());
                output.setCHVREDIR04(cRA819.OutputMessage().CHVREDIR04().trim());
                output.setCHVREDIR05(cRA819.OutputMessage().CHVREDIR05().trim());
                output.setCHVREDIR06(cRA819.OutputMessage().CHVREDIR06().trim());
			
				for (int iCount = 1; iCount <= cRA819.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA819Occurs occursItem = new RA819Occurs();
			
                    occursItem.setNCAMPO(cRA819.OutputMessage().Get_D_NCAMPO(iCount).trim());
                    occursItem.setATRIBUTO(cRA819.OutputMessage().Get_D_ATRIBUTO(iCount).trim());
                    occursItem.setVALORANT(cRA819.OutputMessage().Get_D_VALORANT(iCount).trim());
                    occursItem.setVALORACT(cRA819.OutputMessage().Get_D_VALORACT(iCount).trim());
                    occursItem.setINDALTMOD(cRA819.OutputMessage().Get_D_INDALTMOD(iCount).trim());
                    occursItem.setINDCALCGR(cRA819.OutputMessage().Get_D_INDCALCGR(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setNCAMPO_PAG(cRA819.OutputMessage().Get_D_NCAMPO(cRA819.VIAL4000().getOCORRENCIAS()));
				response.setRA819RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA819.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA819.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA819.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA819.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA819.VIAL4000().getSESSION());
			viaHeader.setToken(cRA819.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA819.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA819.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA819.VIAL4000().getCAPLIC()+cRA819.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA819.VIAL4000().getERRMSG());
			
        }
		
        response.setRA819ListOccurs(listOccurs);
		response.setRA819Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA819RequestHeader(request);
		
		return response;
	    
	
    }
}


