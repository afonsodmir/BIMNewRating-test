package com.via.app.ws;


import java.util.ArrayList;
import java.util.List;



import com.via.app.ws.message.requests.RA809RequestHeader;
import com.via.app.ws.message.responses.RA809Occurs;
import com.via.app.ws.message.responses.RA809Output;
import com.via.app.ws.message.responses.RA809Response;

import via.rest.arq.Status;
import via.rest.arq.viaHeader;


import via.webservice.header.ErrorHeader;


import centraldirector.RA809;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;



public class RAWebServices_809 {
    public RAWebServices_809(){;
    }
	public RA809Response RA809_ListaDadosClientes(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA809RequestHeader request) {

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
        RA809 cRA809 = new RA809(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA809Response response = new RA809Response();
        RA809Output output = new RA809Output();
		List<RA809Occurs> listOccurs = new ArrayList<RA809Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sDTALTMIN = "";
        String sDTALTMAX = "";
        String sVERSAO_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA809.VIAL4000().setOS(os);
        cRA809.VIAL4000().setWSVERSION(wsVersion);
		cRA809.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sDTALTMIN = request.getDTALTMIN().trim() ;
    sDTALTMAX = request.getDTALTMAX().trim() ;
    sVERSAO_PAG = request.getVERSAO_PAG().trim() ;

		
        if (!hasError) {
			
			cRA809.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sDTALTMIN,sDTALTMAX,sVERSAO_PAG,
						cErrors);
			
			if (cRA809.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA809.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA809.OutputMessage().CIF().trim());
                output.setDTALTMIN(cRA809.OutputMessage().DTALTMIN().trim());
                output.setDTALTMAX(cRA809.OutputMessage().DTALTMAX().trim());
                output.setVERSAO_PAG(cRA809.OutputMessage().VERSAO_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA809.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA809Occurs occursItem = new RA809Occurs();
			
                    occursItem.setVERSAO(cRA809.OutputMessage().Get_D_VERSAO(iCount).trim());
                    occursItem.setGRUPOECON(cRA809.OutputMessage().Get_D_GRUPOECON(iCount).trim());
                    occursItem.setNUIT(cRA809.OutputMessage().Get_D_NUIT(iCount).trim());
                    occursItem.setCAE(cRA809.OutputMessage().Get_D_CAE(iCount).trim());
                    occursItem.setSECTOR(cRA809.OutputMessage().Get_D_SECTOR(iCount).trim());
                    occursItem.setSEGMICBS(cRA809.OutputMessage().Get_D_SEGMICBS(iCount).trim());
                    occursItem.setSEGMRAT(cRA809.OutputMessage().Get_D_SEGMRAT(iCount).trim());
                    occursItem.setBALCAO(cRA809.OutputMessage().Get_D_BALCAO(iCount).trim());
                    occursItem.setDTULTALT(cRA809.OutputMessage().Get_D_DTULTALT(iCount).trim());
                    occursItem.setDTULTALT_RD(cRA809.OutputMessage().Get_D_DTULTALT_RD(iCount).trim());
                    occursItem.setINDAMBALT(cRA809.OutputMessage().Get_D_INDAMBALT(iCount).trim());
                    occursItem.setINDALTDEST(cRA809.OutputMessage().Get_D_INDALTDEST(iCount).trim());
                    occursItem.setINDALTDEST_RD(cRA809.OutputMessage().Get_D_INDALTDEST_RD(iCount).trim());
                    occursItem.setINDALTMOD(cRA809.OutputMessage().Get_D_INDALTMOD(iCount).trim());
                    occursItem.setINDCALCGR(cRA809.OutputMessage().Get_D_INDCALCGR(iCount).trim());
                    occursItem.setMODANT(cRA809.OutputMessage().Get_D_MODANT(iCount).trim());
                    occursItem.setMODACT(cRA809.OutputMessage().Get_D_MODACT(iCount).trim());
                    occursItem.setIDGR(cRA809.OutputMessage().Get_D_IDGR(iCount).trim());
                    occursItem.setIDGR_RD(cRA809.OutputMessage().Get_D_IDGR_RD(iCount).trim());
					occursItem.setIDDEST(cRA809.OutputMessage().Get_D_IDDEST(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setVERSAO_PAG(cRA809.OutputMessage().Get_D_VERSAO(cRA809.VIAL4000().getOCORRENCIAS()));
				response.setRA809RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA809.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA809.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA809.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA809.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA809.VIAL4000().getSESSION());
			viaHeader.setToken(cRA809.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA809.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA809.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA809.VIAL4000().getCAPLIC()+cRA809.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA809.VIAL4000().getERRMSG());
			
        }
		
        response.setRA809ListOccurs(listOccurs);
		response.setRA809Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA809RequestHeader(request);
		
		return response;
	    
	
    }
}


