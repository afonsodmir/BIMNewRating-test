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

import com.via.app.ws.message.requests.RA529RequestHeader;
import com.via.app.ws.message.responses.RA529Response;
import com.via.app.ws.message.responses.RA529Output;
import com.via.app.ws.message.responses.RA529Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA529;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;

public class RAWebServices_529 {

    public RAWebServices_529(){
    }


	public RA529Response RA529_ListaDocsBalcao(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA529RequestHeader request) {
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
        RA529 cRA529 = new RA529(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA529Response response = new RA529Response();
        RA529Output output = new RA529Output();
		List<RA529Occurs> listOccurs = new ArrayList<RA529Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDCOMENT_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA529.VIAL4000().setOS(os);
        cRA529.VIAL4000().setWSVERSION(wsVersion);
		cRA529.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDCOMENT_PAG = request.getIDCOMENT_PAG().trim() ;

		
        if (!hasError) {
			
			cRA529.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO,sIDCOMENT_PAG,
						cErrors);
			
			if (cRA529.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA529.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA529.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA529.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA529.OutputMessage().VERSAO().trim());
                output.setIDCOMENT_PAG(cRA529.OutputMessage().IDCOMENT_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA529.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA529Occurs occursItem = new RA529Occurs();
			
                    occursItem.setIDCOMENT(cRA529.OutputMessage().Get_D_IDCOMENT(iCount).trim());
                    occursItem.setNOME_ORIGINAL(cRA529.OutputMessage().Get_D_NOME_ORIGINAL(iCount).trim());
                    occursItem.setNOME_SERVIDOR(cRA529.OutputMessage().Get_D_NOME_SERVIDOR(iCount).trim());
                    occursItem.setNOME_DIGITA(cRA529.OutputMessage().Get_D_NOME_DIGITA(iCount).trim());
                    occursItem.setUSER_BALCAO(cRA529.OutputMessage().Get_D_USER_BALCAO(iCount).trim());
                    occursItem.setCPROCESSO(cRA529.OutputMessage().Get_D_CPROCESSO(iCount).trim());
                    occursItem.setHTIMEST(cRA529.OutputMessage().Get_D_HTIMEST(iCount).trim());
                    occursItem.setIDTIPODOC(cRA529.OutputMessage().Get_D_IDTIPODOC(iCount).trim());
                    occursItem.setGTIPODOC(cRA529.OutputMessage().Get_D_GTIPODOC(iCount).trim());
                    occursItem.setINDOBRIG(cRA529.OutputMessage().Get_D_INDOBRIG(iCount).trim());
                    occursItem.setIBOTUPLOAD(cRA529.OutputMessage().Get_D_IBOTUPLOAD(iCount).trim());
                    occursItem.setIBOTUPLOAD_RD(cRA529.OutputMessage().Get_D_IBOTUPLOAD_RD(iCount).trim());
                    occursItem.setIBOTADICIONAR(cRA529.OutputMessage().Get_D_IBOTADICIONAR(iCount).trim());
                    occursItem.setIBOTADICIONAR_RD(cRA529.OutputMessage().Get_D_IBOTADICIONAR_RD(iCount).trim());
                    occursItem.setIBOTELIMINAR(cRA529.OutputMessage().Get_D_IBOTELIMINAR(iCount).trim());
                    occursItem.setIBOTELIMINAR_RD(cRA529.OutputMessage().Get_D_IBOTELIMINAR_RD(iCount).trim());
                    occursItem.setDESCESTADO(cRA529.OutputMessage().Get_D_DESCESTADO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDCOMENT_PAG(cRA529.OutputMessage().Get_D_IDCOMENT(cRA529.VIAL4000().getOCORRENCIAS()));
                   request.setIDCOMENT_PAG(cRA529.OutputMessage().Get_D_CPROCESSO(cRA529.VIAL4000().getOCORRENCIAS()));
				response.setRA529RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA529.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA529.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA529.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA529.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA529.VIAL4000().getSESSION());
			viaHeader.setToken(cRA529.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA529.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA529.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA529.VIAL4000().getCAPLIC()+cRA529.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA529.VIAL4000().getERRMSG());
			
        }
		
        response.setRA529ListOccurs(listOccurs);
		response.setRA529Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA529RequestHeader(request);
		
		return response;
	    
	
    }
}


