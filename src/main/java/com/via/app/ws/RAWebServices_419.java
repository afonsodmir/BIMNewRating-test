package com.via.app.ws;


import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;


import javax.ws.rs.PathParam;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.HttpHeaders;


import com.via.app.ws.message.requests.RA419RequestHeader;
import com.via.app.ws.message.responses.RA419Occurs;
import com.via.app.ws.message.responses.RA419Output;
import com.via.app.ws.message.responses.RA419Response;

import via.rest.arq.Status;
import via.rest.arq.viaHeader;


import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;


import centraldirector.RA419;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;



public class RAWebServices_419 {
    public RAWebServices_419(){
    }
	public RA419Response RA419_DetalheGRCli(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA419RequestHeader request) {
		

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
        RA419 cRA419 = new RA419(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA419Response response = new RA419Response();
        RA419Output output = new RA419Output();
		List<RA419Occurs> listOccurs = new ArrayList<RA419Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sIDGR = "";
        String sDTULTALT = "";
        String sNCAMPO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA419.VIAL4000().setOS(os);
        cRA419.VIAL4000().setWSVERSION(wsVersion);
		cRA419.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sIDGR = request.getIDGR().trim() ;
    sDTULTALT = request.getDTULTALT().trim() ;
    sNCAMPO_PAG = request.getNCAMPO_PAG().trim() ;
    //sXNUCAPROV = request.getXNUCAPROV().trim() ;

		
        if (!hasError) {
			
			cRA419.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sIDGR,sDTULTALT,sNCAMPO_PAG,
						cErrors);
			
			if (cRA419.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA419.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA419.OutputMessage().CIF().trim());
                output.setIDGR(cRA419.OutputMessage().IDGR().trim());
                output.setDTULTALT(cRA419.OutputMessage().DTULTALT().trim());
                output.setNCAMPO_PAG(cRA419.OutputMessage().NCAMPO_PAG().trim());
                output.setAPROVTAC(cRA419.OutputMessage().APROVTAC().trim());
                output.setXNUCAPROV(cRA419.OutputMessage().XNUCAPROV().trim());
                output.setDTAPROV  (cRA419.OutputMessage().DTAPROV  ().trim());
                output.setNDIASAPROV(cRA419.OutputMessage().NDIASAPROV().trim());
			
				for (int iCount = 1; iCount <= cRA419.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA419Occurs occursItem = new RA419Occurs();
			
                    occursItem.setNCAMPO(cRA419.OutputMessage().Get_D_NCAMPO(iCount).trim());
                    occursItem.setATRIBUTO(cRA419.OutputMessage().Get_D_ATRIBUTO(iCount).trim());
                    occursItem.setVALOR(cRA419.OutputMessage().Get_D_VALOR(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setNCAMPO_PAG(cRA419.OutputMessage().Get_D_NCAMPO(cRA419.VIAL4000().getOCORRENCIAS()));
				response.setRA419RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA419.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA419.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA419.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA419.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA419.VIAL4000().getSESSION());
			viaHeader.setToken(cRA419.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA419.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA419.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA419.VIAL4000().getCAPLIC()+cRA419.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA419.VIAL4000().getERRMSG());
			
        }
		
        response.setRA419ListOccurs(listOccurs);
		response.setRA419Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA419RequestHeader(request);
		
		return response;
	    
	
    }
}


