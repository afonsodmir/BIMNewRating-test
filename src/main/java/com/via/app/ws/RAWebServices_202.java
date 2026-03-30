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

import com.via.app.ws.message.requests.RA202RequestHeader;
import com.via.app.ws.message.responses.RA202Response;
import com.via.app.ws.message.responses.RA202Output;
import com.via.app.ws.message.responses.RA202Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA202;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_202 {
    public RAWebServices_202(){
    }
	public RA202Response RA202_DetalheGRCli(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA202RequestHeader request) {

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
        RA202 cRA202 = new RA202(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA202Response response = new RA202Response();
        RA202Output output = new RA202Output();
		List<RA202Occurs> listOccurs = new ArrayList<RA202Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sNCAMPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA202.VIAL4000().setOS(os);
        cRA202.VIAL4000().setWSVERSION(wsVersion);
		cRA202.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sNCAMPO_PAG = request.getNCAMPO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA202.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDGR,sNCAMPO_PAG,
						cErrors);
			
			if (cRA202.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA202.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA202.OutputMessage().CIF().trim());
                output.setIDGR(cRA202.OutputMessage().IDGR().trim());
                output.setNCAMPO_PAG(cRA202.OutputMessage().NCAMPO_PAG().trim());
                output.setAPROVTAC(cRA202.OutputMessage().APROVTAC().trim());
                output.setXNUCAPROV(cRA202.OutputMessage().XNUCAPROV().trim());
                output.setDTAPROV  (cRA202.OutputMessage().DTAPROV  ().trim());
                output.setNDIASAPROV(cRA202.OutputMessage().NDIASAPROV().trim());
			
				for (int iCount = 1; iCount <= cRA202.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA202Occurs occursItem = new RA202Occurs();
			
                    occursItem.setNCAMPO(cRA202.OutputMessage().Get_D_NCAMPO(iCount).trim());
                    occursItem.setATRIBUTO(cRA202.OutputMessage().Get_D_ATRIBUTO(iCount).trim());
                    occursItem.setVALOR(cRA202.OutputMessage().Get_D_VALOR(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setNCAMPO_PAG(cRA202.OutputMessage().Get_D_NCAMPO(cRA202.VIAL4000().getOCORRENCIAS()));
				response.setRA202RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA202.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA202.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA202.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA202.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA202.VIAL4000().getSESSION());
			viaHeader.setToken(cRA202.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA202.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA202.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA202.VIAL4000().getCAPLIC()+cRA202.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA202.VIAL4000().getERRMSG());
			
        }
		
        response.setRA202ListOccurs(listOccurs);
		response.setRA202Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA202RequestHeader(request);
		
		return response;
	    
	
    }
}


