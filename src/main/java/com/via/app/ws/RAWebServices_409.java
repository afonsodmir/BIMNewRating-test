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

import com.via.app.ws.message.requests.RA409RequestHeader;
import com.via.app.ws.message.responses.RA409Response;
import com.via.app.ws.message.responses.RA409Output;
import com.via.app.ws.message.responses.RA409Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA409;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_409 {

    public RAWebServices_409(){
    }

	public RA409Response RA409_ListaFilaTrabalho(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA409RequestHeader request) {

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
        RA409 cRA409 = new RA409(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA409Response response = new RA409Response();
        RA409Output output = new RA409Output();
		List<RA409Occurs> listOccurs = new ArrayList<RA409Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sCIF_PAG = "";
        String sIDGR_PAG = "";
        String sSEQ_PAG = "";
        String sTIPOACTIVID = "";
  
        //FT 2018-06-18
        //Director
        cRA409.VIAL4000().setOS(os);
        cRA409.VIAL4000().setWSVERSION(wsVersion);
		cRA409.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sCIF_PAG = request.getCIF_PAG().trim() ;
    sIDGR_PAG = request.getIDGR_PAG().trim() ;
    sSEQ_PAG = request.getSEQ_PAG().trim() ;
    sTIPOACTIVID = request.getTIPOACTIVID().trim() ;

		
        if (!hasError) {
			
			cRA409.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sCIF_PAG,sIDGR_PAG,sSEQ_PAG,sTIPOACTIVID,
						cErrors);
			
			if (cRA409.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA409.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA409.OutputMessage().CIF().trim());
                output.setCIF_PAG(cRA409.OutputMessage().CIF_PAG().trim());
                output.setIDGR_PAG(cRA409.OutputMessage().IDGR_PAG().trim());
                output.setSEQ_PAG(cRA409.OutputMessage().SEQ_PAG().trim());
                output.setTIPOACTIVID(cRA409.OutputMessage().TIPOACTIVID().trim());
			
				for (int iCount = 1; iCount <= cRA409.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA409Occurs occursItem = new RA409Occurs();
			
                    occursItem.setIDGR(cRA409.OutputMessage().Get_D_IDGR(iCount).trim());
                    occursItem.setSEQ(cRA409.OutputMessage().Get_D_SEQ(iCount).trim());
                    occursItem.setCIF(cRA409.OutputMessage().Get_D_CIF(iCount).trim());
                    occursItem.setNOME(cRA409.OutputMessage().Get_D_NOME(iCount).trim());
                    occursItem.setACTIVIDADE(cRA409.OutputMessage().Get_D_ACTIVIDADE(iCount).trim());
                    occursItem.setDTINICIO(cRA409.OutputMessage().Get_D_DTINICIO(iCount).trim());
                    occursItem.setDTFIM(cRA409.OutputMessage().Get_D_DTFIM(iCount).trim());
                    occursItem.setXNUCASSIG(cRA409.OutputMessage().Get_D_XNUCASSIG(iCount).trim());
                    occursItem.setESTADO(cRA409.OutputMessage().Get_D_ESTADO(iCount).trim());
                    occursItem.setIDCOMENT(cRA409.OutputMessage().Get_D_IDCOMENT(iCount).trim());
                    occursItem.setSEGMENTO(cRA409.OutputMessage().Get_D_SEGMENTO(iCount).trim());
                    occursItem.setCAE(cRA409.OutputMessage().Get_D_CAE(iCount).trim());
                    occursItem.setSECTOR(cRA409.OutputMessage().Get_D_SECTOR(iCount).trim());
                    occursItem.setGRREVISTO(cRA409.OutputMessage().Get_D_GRREVISTO(iCount).trim());
                    occursItem.setDESCPOPUP(cRA409.OutputMessage().Get_D_DESCPOPUP(iCount).trim());
                    occursItem.setDESCBOTAO1(cRA409.OutputMessage().Get_D_DESCBOTAO1(iCount).trim());
                    occursItem.setBOTAO1_RD(cRA409.OutputMessage().Get_D_BOTAO1_RD(iCount).trim());
                    occursItem.setDESCBOTAO2(cRA409.OutputMessage().Get_D_DESCBOTAO2(iCount).trim());
                    occursItem.setBOTAO2_RD(cRA409.OutputMessage().Get_D_BOTAO2_RD(iCount).trim());
                    occursItem.setDESCBOTAO3(cRA409.OutputMessage().Get_D_DESCBOTAO3(iCount).trim());
                    occursItem.setBOTAO3_RD(cRA409.OutputMessage().Get_D_BOTAO3_RD(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDGR_PAG(cRA409.OutputMessage().Get_D_IDGR(cRA409.VIAL4000().getOCORRENCIAS()));
                   request.setSEQ_PAG(cRA409.OutputMessage().Get_D_SEQ(cRA409.VIAL4000().getOCORRENCIAS()));
                   request.setCIF_PAG(cRA409.OutputMessage().Get_D_CIF(cRA409.VIAL4000().getOCORRENCIAS()));
				response.setRA409RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA409.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA409.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA409.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA409.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA409.VIAL4000().getSESSION());
			viaHeader.setToken(cRA409.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA409.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA409.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA409.VIAL4000().getCAPLIC()+cRA409.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA409.VIAL4000().getERRMSG());
			
        }
		
        response.setRA409ListOccurs(listOccurs);
		response.setRA409Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA409RequestHeader(request);
		
		return response;
	    
	
    }
}


