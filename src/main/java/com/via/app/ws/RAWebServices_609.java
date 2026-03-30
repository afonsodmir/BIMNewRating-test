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

import com.via.app.ws.message.requests.RA609RequestHeader;
import com.via.app.ws.message.responses.RA609Response;
import com.via.app.ws.message.responses.RA609Output;
import com.via.app.ws.message.responses.RA609Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA609;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_609 {

    public RAWebServices_609(){

    }


	public RA609Response RA609_ListaDFs(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA609RequestHeader request) {
		
		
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
        RA609 cRA609 = new RA609(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA609Response response = new RA609Response();
        RA609Output output = new RA609Output();
		List<RA609Occurs> listOccurs = new ArrayList<RA609Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA609.VIAL4000().setOS(os);
        cRA609.VIAL4000().setWSVERSION(wsVersion);
		cRA609.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO_PAG = request.getEXERCICIO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA609.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO_PAG,
						cErrors);
			
			if (cRA609.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA609.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA609.OutputMessage().CIF().trim());
                output.setEXERCICIO_PAG(cRA609.OutputMessage().EXERCICIO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA609.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA609Occurs occursItem = new RA609Occurs();
			
                    occursItem.setEXERCICIO(cRA609.OutputMessage().Get_D_EXERCICIO(iCount).trim());
                    occursItem.setEXERCICIO_RD(cRA609.OutputMessage().Get_D_EXERCICIO_RD(iCount).trim());
                    occursItem.setDOCUMEXERC(cRA609.OutputMessage().Get_D_DOCUMEXERC(iCount).trim());
                    occursItem.setDOCUMVERSAO(cRA609.OutputMessage().Get_D_DOCUMVERSAO(iCount).trim());
                    occursItem.setDOCUM_RD(cRA609.OutputMessage().Get_D_DOCUM_RD(iCount).trim());
                    occursItem.setVERSAOVIG(cRA609.OutputMessage().Get_D_VERSAOVIG(iCount).trim());
                    occursItem.setVERSAOVIG_RD(cRA609.OutputMessage().Get_D_VERSAOVIG_RD(iCount).trim());
                    occursItem.setVERSAOCUR(cRA609.OutputMessage().Get_D_VERSAOCUR(iCount).trim());
                    occursItem.setVERSAOCUR_RD(cRA609.OutputMessage().Get_D_VERSAOCUR_RD(iCount).trim());
                    occursItem.setTEMPLATE(cRA609.OutputMessage().Get_D_TEMPLATE(iCount).trim());
                    occursItem.setESTADO(cRA609.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setXNUC(cRA609.OutputMessage().Get_D_XNUC(iCount).trim());
                    occursItem.setDTULTALT(cRA609.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDTAPROV(cRA609.OutputMessage().Get_D_DTAPROV(iCount).trim());
                    occursItem.setDTVALID(cRA609.OutputMessage().Get_D_DTVALID(iCount).trim());
                    occursItem.setXNUCAPROV(cRA609.OutputMessage().Get_D_XNUCAPROV(iCount).trim());
                    occursItem.setCRIACAODF(cRA609.OutputMessage().Get_D_CRIACAODF(iCount).trim());
                    occursItem.setCRIACAODF_RD(cRA609.OutputMessage().Get_D_CRIACAODF_RD(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setEXERCICIO_PAG(cRA609.OutputMessage().Get_D_EXERCICIO(cRA609.VIAL4000().getOCORRENCIAS()));
				response.setRA609RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA609.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA609.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA609.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA609.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA609.VIAL4000().getSESSION());
			viaHeader.setToken(cRA609.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA609.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA609.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA609.VIAL4000().getCAPLIC()+cRA609.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA609.VIAL4000().getERRMSG());
			
        }
		
        response.setRA609ListOccurs(listOccurs);
		response.setRA609Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA609RequestHeader(request);
		
		return response;
	    
	
    }
}


