package com.via.app.ws;


import java.util.ArrayList;

import java.util.List;



import via.rest.arq.Status;
import via.rest.arq.viaHeader;

import com.via.app.ws.message.requests.RA539RequestHeader;
import com.via.app.ws.message.responses.RA539Response;
import com.via.app.ws.message.responses.RA539Output;
import com.via.app.ws.message.responses.RA539Occurs;

import via.webservice.header.ErrorHeader;


import centraldirector.RA539;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;



public class RAWebServices_539 {
    public RAWebServices_539(){
    }

	public RA539Response RA539_ListaDocsValidados(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA539RequestHeader request) {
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
        RA539 cRA539 = new RA539(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA539Response response = new RA539Response();
        RA539Output output = new RA539Output();
		List<RA539Occurs> listOccurs = new ArrayList<RA539Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sIDCOMENT_PAG = "";
  
        //FT 2018-06-18
        //Director
        cRA539.VIAL4000().setOS(os);
        cRA539.VIAL4000().setWSVERSION(wsVersion);
		cRA539.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sIDCOMENT_PAG = request.getIDCOMENT_PAG().trim() ;

		
        if (!hasError) {
			
			cRA539.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sCIF,sEXERCICIO,sVERSAO,sIDCOMENT_PAG,
						cErrors);
			
			if (cRA539.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA539.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setCIF(cRA539.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA539.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA539.OutputMessage().VERSAO().trim());
                output.setIDCOMENT_PAG(cRA539.OutputMessage().IDCOMENT_PAG().trim());
			
				for (int iCount = 1; iCount <= cRA539.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA539Occurs occursItem = new RA539Occurs();
			
                    occursItem.setIDCOMENT(cRA539.OutputMessage().Get_D_IDCOMENT(iCount).trim());
                    occursItem.setNOME_ORIGINAL(cRA539.OutputMessage().Get_D_NOME_ORIGINAL(iCount).trim());
                    occursItem.setNOME_SERVIDOR(cRA539.OutputMessage().Get_D_NOME_SERVIDOR(iCount).trim());
                    occursItem.setNOME_DIGITA(cRA539.OutputMessage().Get_D_NOME_DIGITA(iCount).trim());
                    occursItem.setUSER_BALCAO(cRA539.OutputMessage().Get_D_USER_BALCAO(iCount).trim());
                    occursItem.setCPROCESSO(cRA539.OutputMessage().Get_D_CPROCESSO(iCount).trim());
                    occursItem.setHTIMEST(cRA539.OutputMessage().Get_D_HTIMEST(iCount).trim());
                    occursItem.setIDTIPODOC(cRA539.OutputMessage().Get_D_IDTIPODOC(iCount).trim());
                    occursItem.setGTIPODOC(cRA539.OutputMessage().Get_D_GTIPODOC(iCount).trim());
                    occursItem.setINDOBRIG(cRA539.OutputMessage().Get_D_INDOBRIG(iCount).trim());
                    occursItem.setDESCESTADO(cRA539.OutputMessage().Get_D_DESCESTADO(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setIDCOMENT_PAG(cRA539.OutputMessage().Get_D_IDCOMENT(cRA539.VIAL4000().getOCORRENCIAS()));
                   request.setIDCOMENT_PAG(cRA539.OutputMessage().Get_D_CPROCESSO(cRA539.VIAL4000().getOCORRENCIAS()));
				response.setRA539RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA539.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA539.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA539.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA539.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA539.VIAL4000().getSESSION());
			viaHeader.setToken(cRA539.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA539.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA539.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA539.VIAL4000().getCAPLIC()+cRA539.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA539.VIAL4000().getERRMSG());
			
        }
		
        response.setRA539ListOccurs(listOccurs);
		response.setRA539Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA539RequestHeader(request);
		
		return response;
	    
	
    }
}


