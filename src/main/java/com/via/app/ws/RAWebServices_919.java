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

import com.via.app.ws.message.requests.RA919RequestHeader;
import com.via.app.ws.message.responses.RA919Response;
import com.via.app.ws.message.responses.RA919Output;
import com.via.app.ws.message.responses.RA919Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA919;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_919 {

    public RAWebServices_919(){

    }


	public RA919Response RA919_ListaResultadosMapas(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA919RequestHeader request) {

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
        RA919 cRA919 = new RA919(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA919Response response = new RA919Response();
        RA919Output output = new RA919Output();
		List<RA919Occurs> listOccurs = new ArrayList<RA919Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sIDPEDIDO_PAG = "";
        String sDTINICIO = "";
        String sDTFIM = "";
        String sIDMAPA = "";
        String sDESCMAPA = "";
  
        //FT 2018-06-18
        //Director
        cRA919.VIAL4000().setOS(os);
        cRA919.VIAL4000().setWSVERSION(wsVersion);
		cRA919.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sIDPEDIDO_PAG = request.getIDPEDIDO_PAG().trim() ;
    sDTINICIO = request.getDTINICIO().trim() ;
    sDTFIM = request.getDTFIM().trim() ;
    sIDMAPA = request.getIDMAPA().trim() ;
    sDESCMAPA = request.getDESCMAPA().trim() ;

		
        if (!hasError) {
			
			cRA919.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sIDPEDIDO_PAG,sDTINICIO,sDTFIM,sIDMAPA,sDESCMAPA,
						cErrors);
			
			if (cRA919.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA919.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setIDPEDIDO_PAG(cRA919.OutputMessage().IDPEDIDO_PAG().trim());
                output.setDTINICIO(cRA919.OutputMessage().DTINICIO().trim());
                output.setDTFIM(cRA919.OutputMessage().DTFIM().trim());
                output.setIDMAPA(cRA919.OutputMessage().IDMAPA().trim());
                output.setDESCMAPA(cRA919.OutputMessage().DESCMAPA().trim());
			
				for (int iCount = 1; iCount <= cRA919.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA919Occurs occursItem = new RA919Occurs();
			
                    occursItem.setIDPEDIDO(cRA919.OutputMessage().Get_D_IDPEDIDO(iCount).trim());
                    occursItem.setCUSERID(cRA919.OutputMessage().Get_D_CUSERID(iCount).trim());
                    occursItem.setDPEDIDO(cRA919.OutputMessage().Get_D_DPEDIDO(iCount).trim());
                    occursItem.setESTADO(cRA919.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setDFICHEIRO(cRA919.OutputMessage().Get_D_DFICHEIRO(iCount).trim());
                    occursItem.setNFICHEIRO(cRA919.OutputMessage().Get_D_NFICHEIRO(iCount).trim());
                    occursItem.setGLINK(cRA919.OutputMessage().Get_D_GLINK(iCount).trim());
                    occursItem.setCIFNOME(cRA919.OutputMessage().Get_D_CIFNOME(iCount).trim());
                    occursItem.setMODELO(cRA919.OutputMessage().Get_D_MODELO(iCount).trim());
                    occursItem.setDTINIPESQ(cRA919.OutputMessage().Get_D_DTINIPESQ(iCount).trim());
                    occursItem.setXNUC(cRA919.OutputMessage().Get_D_XNUC(iCount).trim());
                    occursItem.setGRPACCOES(cRA919.OutputMessage().Get_D_GRPACCOES(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDPEDIDO_PAG(cRA919.OutputMessage().Get_D_IDPEDIDO(cRA919.VIAL4000().getOCORRENCIAS()));
				response.setRA919RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA919.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA919.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA919.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA919.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA919.VIAL4000().getSESSION());
			viaHeader.setToken(cRA919.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA919.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA919.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA919.VIAL4000().getCAPLIC()+cRA919.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA919.VIAL4000().getERRMSG());
			
        }
		
        response.setRA919ListOccurs(listOccurs);
		response.setRA919Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA919RequestHeader(request);
		
		return response;
	    
	
    }
}


