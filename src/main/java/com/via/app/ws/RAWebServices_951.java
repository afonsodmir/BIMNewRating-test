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

import com.via.app.ws.message.requests.RA951RequestHeader;
import com.via.app.ws.message.responses.RA951Response;
import com.via.app.ws.message.responses.RA951Output;
import com.via.app.ws.message.responses.RA951Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA951;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;






public class RAWebServices_951 {

   


    public RAWebServices_951(){

    }

	public RA951Response RA951_AuditoriaDetalhe(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA951RequestHeader request) {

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
        RA951 cRA951 = new RA951(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA951Response response = new RA951Response();
        RA951Output output = new RA951Output();
		List<RA951Occurs> listOccurs = new ArrayList<RA951Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDAUDIT = "";
        String sIDGR = "";
        String sEXERCICIO = "";
        String sVERSAORVA = "";
        String sVERSAODF = "";
        String sXNUC = "";
        String sCHAVEELECT = "";
        String sNCAMPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA951.VIAL4000().setOS(os);
        cRA951.VIAL4000().setWSVERSION(wsVersion);
		cRA951.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDAUDIT = request.getIDAUDIT().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAORVA = request.getVERSAORVA().trim() ;
    sVERSAODF = request.getVERSAODF().trim() ;
    sXNUC = request.getXNUC().trim() ;
    sCHAVEELECT = request.getCHAVEELECT().trim() ;
    sNCAMPO_PAG = request.getNCAMPO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA951.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDAUDIT,sIDGR,sEXERCICIO,sVERSAORVA,sVERSAODF,sXNUC,sCHAVEELECT,sNCAMPO_PAG,
						cErrors);
			
			if (cRA951.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA951.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA951.OutputMessage().CIF().trim());
                output.setIDAUDIT(cRA951.OutputMessage().IDAUDIT().trim());
                output.setIDGR(cRA951.OutputMessage().IDGR().trim());
                output.setEXERCICIO(cRA951.OutputMessage().EXERCICIO().trim());
                output.setVERSAORVA(cRA951.OutputMessage().VERSAORVA().trim());
                output.setVERSAODF(cRA951.OutputMessage().VERSAODF().trim());
                output.setXNUC(cRA951.OutputMessage().XNUC().trim());
                output.setCHAVEELECT(cRA951.OutputMessage().CHAVEELECT().trim());
                output.setNCAMPO_PAG(cRA951.OutputMessage().NCAMPO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA951.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA951Occurs occursItem = new RA951Occurs();
			
                    occursItem.setNCAMPO(cRA951.OutputMessage().Get_D_NCAMPO(iCount).trim());
                    occursItem.setATRIBUTO(cRA951.OutputMessage().Get_D_ATRIBUTO(iCount).trim());
                    occursItem.setVALORANT(cRA951.OutputMessage().Get_D_VALORANT(iCount).trim());
                    occursItem.setVALORACT(cRA951.OutputMessage().Get_D_VALORACT(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setNCAMPO_PAG(cRA951.OutputMessage().Get_D_NCAMPO(cRA951.VIAL4000().getOCORRENCIAS()));
				response.setRA951RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA951.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA951.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA951.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA951.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA951.VIAL4000().getSESSION());
			viaHeader.setToken(cRA951.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA951.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA951.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA951.VIAL4000().getCAPLIC()+cRA951.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA951.VIAL4000().getERRMSG());
			
        }
		
        response.setRA951ListOccurs(listOccurs);
		response.setRA951Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA951RequestHeader(request);
		
		return response;
	    
	
    }
}


