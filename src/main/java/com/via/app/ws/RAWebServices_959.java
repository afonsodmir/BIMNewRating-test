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

import com.via.app.ws.message.requests.RA959RequestHeader;
import com.via.app.ws.message.responses.RA959Response;
import com.via.app.ws.message.responses.RA959Output;
import com.via.app.ws.message.responses.RA959Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA959;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;






public class RAWebServices_959 {

   


    public RAWebServices_959(){

    }

	public RA959Response RA959_AuditTrail(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA959RequestHeader request) {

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
        RA959 cRA959 = new RA959(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA959Response response = new RA959Response();
        RA959Output output = new RA959Output();
		List<RA959Occurs> listOccurs = new ArrayList<RA959Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sXNUC = "";
        String sGrupoAccoes = "";
        String sTipoAccoes = "";
        String sDTACCAOMIN = "";
        String sDTACCAOMAX = "";
        String sIDAUDIT_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA959.VIAL4000().setOS(os);
        cRA959.VIAL4000().setWSVERSION(wsVersion);
		cRA959.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sXNUC = request.getXNUC().trim() ;
    sGrupoAccoes = request.getGrupoAccoes().trim() ;
    sTipoAccoes = request.getTipoAccoes().trim() ;
    sDTACCAOMIN = request.getDTACCAOMIN().trim() ;
    sDTACCAOMAX = request.getDTACCAOMAX().trim() ;
    sIDAUDIT_PAG = request.getIDAUDIT_PAG().trim() ;

		
        if (!hasError) {
			
			cRA959.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sXNUC,sGrupoAccoes,sTipoAccoes,sDTACCAOMIN,sDTACCAOMAX,sIDAUDIT_PAG,
						cErrors);
			
			if (cRA959.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA959.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA959.OutputMessage().CIF().trim());
                output.setXNUC(cRA959.OutputMessage().XNUC().trim());
                output.setGrupoAccoes(cRA959.OutputMessage().GrupoAccoes().trim());
                output.setTipoAccoes(cRA959.OutputMessage().TipoAccoes().trim());
                output.setDTACCAOMIN(cRA959.OutputMessage().DTACCAOMIN().trim());
                output.setDTACCAOMAX(cRA959.OutputMessage().DTACCAOMAX().trim());
                output.setIDAUDIT_PAG(cRA959.OutputMessage().IDAUDIT_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA959.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA959Occurs occursItem = new RA959Occurs();
			
                    occursItem.setIDAUDIT(cRA959.OutputMessage().Get_D_IDAUDIT(iCount).trim());
                    occursItem.setCIF(cRA959.OutputMessage().Get_D_CIF(iCount).trim());
                    occursItem.setEXERCICIO(cRA959.OutputMessage().Get_D_EXERCICIO(iCount).trim());
                    occursItem.setVERSAORVA(cRA959.OutputMessage().Get_D_VERSAORVA(iCount).trim());
                    occursItem.setVERSAODF(cRA959.OutputMessage().Get_D_VERSAODF(iCount).trim());
                    occursItem.setIDGR(cRA959.OutputMessage().Get_D_IDGR(iCount).trim());
                    occursItem.setDTHORA(cRA959.OutputMessage().Get_D_DTHORA(iCount).trim());
                    occursItem.setDTHORA_RD(cRA959.OutputMessage().Get_D_DTHORA_RD(iCount).trim());
                    occursItem.setXNUC(cRA959.OutputMessage().Get_D_XNUC(iCount).trim());
                    occursItem.setACCAO(cRA959.OutputMessage().Get_D_ACCAO(iCount).trim());
                    occursItem.setCHAVEELECT(cRA959.OutputMessage().Get_D_CHAVEELECT(iCount).trim());																									 
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDAUDIT_PAG(cRA959.OutputMessage().Get_D_IDAUDIT(cRA959.VIAL4000().getOCORRENCIAS()));
				response.setRA959RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA959.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA959.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA959.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA959.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA959.VIAL4000().getSESSION());
			viaHeader.setToken(cRA959.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA959.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA959.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA959.VIAL4000().getCAPLIC()+cRA959.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA959.VIAL4000().getERRMSG());
			
        }
		
        response.setRA959ListOccurs(listOccurs);
		response.setRA959Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA959RequestHeader(request);
		
		return response;
	    
	
    }
}


