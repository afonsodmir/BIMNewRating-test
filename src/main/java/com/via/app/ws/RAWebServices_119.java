package com.via.app.ws;

import java.util.ArrayList;
import java.util.List;

import javax.ws.rs.Consumes;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import com.via.app.ws.message.requests.*;
import com.via.app.ws.message.responses.*;

import via.webservice.header.ErrorHeader;
import centraldirector.RA119;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;




public class RAWebServices_119 {
    public RAWebServices_119(){
    }
	public RA119Response RA119_Alertas(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion,  RA119RequestHeader request) {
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
        RA119 cRA119 = new RA119(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA119Response response = new RA119Response();
        RA119Output output = new RA119Output();
		List<RA119Occurs> listOccurs = new ArrayList<RA119Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sIDALERTA_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA119.VIAL4000().setOS(os);
        cRA119.VIAL4000().setWSVERSION(wsVersion);
		cRA119.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sIDALERTA_PAG = request.getIDALERTA_PAG().trim() ;

		
        if (!hasError) {
			
			cRA119.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDGR,sIDALERTA_PAG,
						cErrors);
			
			if (cRA119.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA119.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA119.OutputMessage().CIF().trim());
                output.setIDGR(cRA119.OutputMessage().IDGR().trim());
                output.setIDALERTA_PAG(cRA119.OutputMessage().IDALERTA_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA119.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA119Occurs occursItem = new RA119Occurs();
			
                    occursItem.setIDALERTA(cRA119.OutputMessage().Get_D_IDALERTA(iCount).trim());
                    occursItem.setDATAOCORRENCIA(cRA119.OutputMessage().Get_D_DATAOCORRENCIA(iCount).trim());
                    occursItem.setCODIGO(cRA119.OutputMessage().Get_D_CODIGO(iCount).trim());
                    occursItem.setDESCRICAO(cRA119.OutputMessage().Get_D_DESCRICAO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDALERTA_PAG(cRA119.OutputMessage().Get_D_IDALERTA(cRA119.VIAL4000().getOCORRENCIAS()));
				response.setRA119RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA119.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA119.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA119.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA119.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA119.VIAL4000().getSESSION());
			viaHeader.setToken(cRA119.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA119.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA119.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA119.VIAL4000().getCAPLIC()+cRA119.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA119.VIAL4000().getERRMSG());
			
        }
		
        response.setRA119ListOccurs(listOccurs);
		response.setRA119Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA119RequestHeader(request);
		
		return response;
	    
	
    }
}


