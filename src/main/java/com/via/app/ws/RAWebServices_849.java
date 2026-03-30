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

import com.via.app.ws.message.requests.RA849RequestHeader;
import com.via.app.ws.message.responses.RA849Response;
import com.via.app.ws.message.responses.RA849Output;
import com.via.app.ws.message.responses.RA849Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA849;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_849 {
    public RAWebServices_849(){
    }
	public RA849Response RA849_ListaDFsProv(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA849RequestHeader request) {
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
        RA849 cRA849 = new RA849(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA849Response response = new RA849Response();
        RA849Output output = new RA849Output();
		List<RA849Occurs> listOccurs = new ArrayList<RA849Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA849.VIAL4000().setOS(os);
        cRA849.VIAL4000().setWSVERSION(wsVersion);
		cRA849.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO_PAG = request.getEXERCICIO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA849.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO_PAG,
						cErrors);
			
			if (cRA849.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA849.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA849.OutputMessage().CIF().trim());
                output.setEXERCICIO_PAG(cRA849.OutputMessage().EXERCICIO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA849.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA849Occurs occursItem = new RA849Occurs();
			
                    occursItem.setEXERCICIO(cRA849.OutputMessage().Get_D_EXERCICIO(iCount).trim());
                    occursItem.setEXERCICIO_RD(cRA849.OutputMessage().Get_D_EXERCICIO_RD(iCount).trim());
                    occursItem.setDOCUMEXERC(cRA849.OutputMessage().Get_D_DOCUMEXERC(iCount).trim());
                    occursItem.setDOCUMVERSAO(cRA849.OutputMessage().Get_D_DOCUMVERSAO(iCount).trim());
                    occursItem.setDOCUM_RD(cRA849.OutputMessage().Get_D_DOCUM_RD(iCount).trim());
                    occursItem.setVERSAOVIG(cRA849.OutputMessage().Get_D_VERSAOVIG(iCount).trim());
                    occursItem.setVERSAOVIG_RD(cRA849.OutputMessage().Get_D_VERSAOVIG_RD(iCount).trim());
                    occursItem.setVERSAOCUR(cRA849.OutputMessage().Get_D_VERSAOCUR(iCount).trim());
                    occursItem.setVERSAOCUR_RD(cRA849.OutputMessage().Get_D_VERSAOCUR_RD(iCount).trim());
                    occursItem.setTEMPLATE(cRA849.OutputMessage().Get_D_TEMPLATE(iCount).trim());
                    occursItem.setESTADO(cRA849.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setXNUC(cRA849.OutputMessage().Get_D_XNUC(iCount).trim());
                    occursItem.setDTULTALT(cRA849.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDTAPROV(cRA849.OutputMessage().Get_D_DTAPROV(iCount).trim());
                    occursItem.setDTVALID(cRA849.OutputMessage().Get_D_DTVALID(iCount).trim());
                    occursItem.setXNUCAPROV(cRA849.OutputMessage().Get_D_XNUCAPROV(iCount).trim());
                    occursItem.setCRIACAODF(cRA849.OutputMessage().Get_D_CRIACAODF(iCount).trim());
                    occursItem.setCRIACAODF_RD(cRA849.OutputMessage().Get_D_CRIACAODF_RD(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setEXERCICIO_PAG(cRA849.OutputMessage().Get_D_EXERCICIO(cRA849.VIAL4000().getOCORRENCIAS()));
				response.setRA849RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA849.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA849.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA849.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA849.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA849.VIAL4000().getSESSION());
			viaHeader.setToken(cRA849.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA849.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA849.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA849.VIAL4000().getCAPLIC()+cRA849.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA849.VIAL4000().getERRMSG());
			
        }
		
        response.setRA849ListOccurs(listOccurs);
		response.setRA849Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA849RequestHeader(request);
		
		return response;
	    
	
    }
}


