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

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import com.via.app.ws.message.requests.RA679RequestHeader;
import com.via.app.ws.message.responses.RA679Occurs;
import com.via.app.ws.message.requests.RA679Request;
import com.via.app.ws.message.responses.RA679Response;
import com.via.app.ws.message.responses.RA679Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA679;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_679 {
    public RAWebServices_679(){
    }

	public RA679Response RA679_IndicadoresRacios(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA679RequestHeader request) {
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
        RA679 cRA679 = new RA679(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA679Response response = new RA679Response();
        RA679Output output = new RA679Output();
		List<RA679Occurs> listOccurs = new ArrayList<RA679Occurs>();															  
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sDTFECHO = "";
        String sDTAPROV = "";
        String sNCAMPO_PAG = "";

		//FT 2018-06-18
        //Director
        cRA679.VIAL4000().setOS(os);
        cRA679.VIAL4000().setWSVERSION(wsVersion);
		cRA679.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sDTFECHO = request.getDTFECHO().trim() ;
    sDTAPROV = request.getDTAPROV().trim() ;
    sNCAMPO_PAG = request.getNCAMPO_PAG().trim() ;
        
		
        if (!hasError) {
			
															
			cRA679.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO,sDTFECHO,sDTAPROV,sNCAMPO_PAG,
						cErrors);
			
			if (cRA679.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA679.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA679.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA679.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA679.OutputMessage().VERSAO().trim());
                output.setDTFECHO(cRA679.OutputMessage().DTFECHO().trim());
                output.setDTAPROV(cRA679.OutputMessage().DTAPROV().trim());
                output.setNCAMPO_PAG(cRA679.OutputMessage().NCAMPO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA679.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA679Occurs occursItem = new RA679Occurs();
			
                    occursItem.setNCAMPO(cRA679.OutputMessage().Get_D_NCAMPO(iCount).trim());
                    occursItem.setATRIBUTO(cRA679.OutputMessage().Get_D_ATRIBUTO(iCount).trim());
                    occursItem.setVALOR(cRA679.OutputMessage().Get_D_VALOR(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setNCAMPO_PAG(cRA679.OutputMessage().Get_D_NCAMPO(cRA679.VIAL4000().getOCORRENCIAS()));
				response.setRA679RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA679.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA679.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA679.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA679.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA679.VIAL4000().getSESSION());
			viaHeader.setToken(cRA679.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA679.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA679.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA679.VIAL4000().getCAPLIC()+cRA679.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA679.VIAL4000().getERRMSG());
			
        }

  
		
        response.setRA679ListOccurs(listOccurs);
		response.setRA679Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
   
		response.setRA679RequestHeader(request);
		
	    return  response;
    }
		
		
}

