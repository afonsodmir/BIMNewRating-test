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

import com.via.app.ws.message.requests.RA839RequestHeader;
import com.via.app.ws.message.responses.RA839Response;
import com.via.app.ws.message.responses.RA839Output;
import com.via.app.ws.message.responses.RA839Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA839;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_839 {
    public RAWebServices_839(){
    }

	public RA839Response RA839_ListaSimulacoes(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA839RequestHeader request) {
		
	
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
        RA839 cRA839 = new RA839(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA839Response response = new RA839Response();
        RA839Output output = new RA839Output();
		List<RA839Occurs> listOccurs = new ArrayList<RA839Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sDTALTMIN = "";
        String sDTALTMAX = "";
        String sIDGR_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA839.VIAL4000().setOS(os);
        cRA839.VIAL4000().setWSVERSION(wsVersion);
		cRA839.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sDTALTMIN = request.getDTALTMIN().trim() ;
    sDTALTMAX = request.getDTALTMAX().trim() ;
    sIDGR_PAG = request.getIDGR_PAG().trim() ;

		
        if (!hasError) {
			
			cRA839.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sDTALTMIN,sDTALTMAX,sIDGR_PAG,
						cErrors);
			
			if (cRA839.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA839.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA839.OutputMessage().CIF().trim());
                output.setDTALTMIN(cRA839.OutputMessage().DTALTMIN().trim());
                output.setDTALTMAX(cRA839.OutputMessage().DTALTMAX().trim());
                output.setIDGR_PAG(cRA839.OutputMessage().IDGR_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA839.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA839Occurs occursItem = new RA839Occurs();
			
                    occursItem.setEXERCICIO(cRA839.OutputMessage().Get_D_EXERCICIO(iCount).trim());
                    occursItem.setVERSAO(cRA839.OutputMessage().Get_D_VERSAO(iCount).trim());
                    occursItem.setMODELO(cRA839.OutputMessage().Get_D_MODELO(iCount).trim());
                    occursItem.setIDGR(cRA839.OutputMessage().Get_D_IDGR(iCount).trim());
                    occursItem.setGR(cRA839.OutputMessage().Get_D_GR(iCount).trim());
                    occursItem.setGR_RD(cRA839.OutputMessage().Get_D_GR_RD(iCount).trim());
                    occursItem.setPD(cRA839.OutputMessage().Get_D_PD(iCount).trim());
                    occursItem.setXNUCSIM(cRA839.OutputMessage().Get_D_XNUCSIM(iCount).trim());
                    occursItem.setDTSIMULACAO(cRA839.OutputMessage().Get_D_DTSIMULACAO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDGR_PAG(cRA839.OutputMessage().Get_D_IDGR(cRA839.VIAL4000().getOCORRENCIAS()));
				response.setRA839RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA839.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA839.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA839.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA839.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA839.VIAL4000().getSESSION());
			viaHeader.setToken(cRA839.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA839.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA839.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA839.VIAL4000().getCAPLIC()+cRA839.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA839.VIAL4000().getERRMSG());
			
        }
		
        response.setRA839ListOccurs(listOccurs);
		response.setRA839Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA839RequestHeader(request);
		
		return response;
	    
	
    }
}


