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

import com.via.app.ws.message.requests.RA209RequestHeader;
import com.via.app.ws.message.responses.RA209Response;
import com.via.app.ws.message.responses.RA209Output;
import com.via.app.ws.message.responses.RA209Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA209;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_209 {

    public RAWebServices_209(){

    }

	public RA209Response RA209_ListaClientes(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA209RequestHeader request) {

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
        RA209 cRA209 = new RA209(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA209Response response = new RA209Response();
        RA209Output output = new RA209Output();
		List<RA209Occurs> listOccurs = new ArrayList<RA209Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sNOME = "";
        String sNUIT = "";
        String sACTIVIDADES = "";
        String sCIF_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA209.VIAL4000().setOS(os);
        cRA209.VIAL4000().setWSVERSION(wsVersion);
		cRA209.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sNOME = request.getNOME().trim() ;
    sNUIT = request.getNUIT().trim() ;
    sACTIVIDADES = request.getACTIVIDADES().trim() ;
    sCIF_PAG = request.getCIF_PAG().trim() ;

		
        if (!hasError) {
			
			cRA209.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sNOME,sNUIT,sACTIVIDADES,sCIF_PAG,
						cErrors);
			
			if (cRA209.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA209.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA209.OutputMessage().CIF().trim());
                output.setNOME(cRA209.OutputMessage().NOME().trim());
                output.setNUIT(cRA209.OutputMessage().NUIT().trim());
                output.setACTIVIDADES(cRA209.OutputMessage().ACTIVIDADES().trim());
                output.setCIF_PAG(cRA209.OutputMessage().CIF_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA209.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA209Occurs occursItem = new RA209Occurs();
			
                    occursItem.setCIF(cRA209.OutputMessage().Get_D_CIF(iCount).trim());
                    occursItem.setCIF_RD(cRA209.OutputMessage().Get_D_CIF_RD(iCount).trim());
                    occursItem.setNOME(cRA209.OutputMessage().Get_D_NOME(iCount).trim());
                    occursItem.setCLASSIFIC(cRA209.OutputMessage().Get_D_CLASSIFIC(iCount).trim());
                    occursItem.setNUIT(cRA209.OutputMessage().Get_D_NUIT(iCount).trim());
                    occursItem.setGRUPOECON(cRA209.OutputMessage().Get_D_GRUPOECON(iCount).trim());
                    occursItem.setSECTOR(cRA209.OutputMessage().Get_D_SECTOR(iCount).trim());
                    occursItem.setSEGMICBS(cRA209.OutputMessage().Get_D_SEGMICBS(iCount).trim());
                    occursItem.setSEGMRAT(cRA209.OutputMessage().Get_D_SEGMRAT(iCount).trim());
                    occursItem.setDOCSPV(cRA209.OutputMessage().Get_D_DOCSPV(iCount).trim());
                    occursItem.setDOCSPV_RD(cRA209.OutputMessage().Get_D_DOCSPV_RD(iCount).trim());
                    occursItem.setDFPA(cRA209.OutputMessage().Get_D_DFPA(iCount).trim());
                    occursItem.setDFPA_RD(cRA209.OutputMessage().Get_D_DFPA_RD(iCount).trim());
                    occursItem.setGRPA(cRA209.OutputMessage().Get_D_GRPA(iCount).trim());
                    occursItem.setGRPA_RD(cRA209.OutputMessage().Get_D_GRPA_RD(iCount).trim());
                    occursItem.setEXERCFISCAL(cRA209.OutputMessage().Get_D_EXERCFISCAL(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                request.setCIF_PAG(cRA209.OutputMessage().Get_D_CIF(cRA209.VIAL4000().getOCORRENCIAS()));
				response.setRA209RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA209.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA209.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA209.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA209.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA209.VIAL4000().getSESSION());
			viaHeader.setToken(cRA209.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA209.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA209.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA209.VIAL4000().getCAPLIC()+cRA209.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA209.VIAL4000().getERRMSG());
			
        }
		
        response.setRA209ListOccurs(listOccurs);
		response.setRA209Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA209RequestHeader(request);
		
		return response;
	    
	
    }
}


