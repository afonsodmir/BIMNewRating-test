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

import com.via.app.ws.message.requests.RA179RequestHeader;
import com.via.app.ws.message.responses.RA179Response;
import com.via.app.ws.message.responses.RA179Output;
import com.via.app.ws.message.responses.RA179Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA179;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;


public class RAWebServices_179 {


    public RAWebServices_179(){

    }


	public RA179Response RA179_Relatorios(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA179RequestHeader request) {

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
        RA179 cRA179 = new RA179(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA179Response response = new RA179Response();
        RA179Output output = new RA179Output();
		List<RA179Occurs> listOccurs = new ArrayList<RA179Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sIDTIPOIND_PAG = "";
        String sORDEM_PAG = "";
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
        String sCTIPO = "";
        String sNOME = "";
        String sCAE = "";
        String sNUIT = "";
        String sCURSOR = "";
  
        //FT 2018-06-18
        //Director
        cRA179.VIAL4000().setOS(os);
        cRA179.VIAL4000().setWSVERSION(wsVersion);
		cRA179.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sIDTIPOIND_PAG = request.getIDTIPOIND_PAG().trim() ;
    sORDEM_PAG = request.getORDEM_PAG().trim() ;
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
    sCTIPO = request.getCTIPO().trim() ;
    sNOME = request.getNOME().trim() ;
    sCAE = request.getCAE().trim() ;
    sNUIT = request.getNUIT().trim() ;
    sCURSOR = request.getCURSOR().trim() ;

		
        if (!hasError) {
			
			cRA179.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sIDTIPOIND_PAG,sORDEM_PAG,sCIF,sEXERCICIO,sVERSAO,sCTIPO,sNOME,sCAE,sNUIT,sCURSOR,
						cErrors);
			
			if (cRA179.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA179.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setIDTIPOIND_PAG(cRA179.OutputMessage().IDTIPOIND_PAG().trim());
                output.setORDEM_PAG(cRA179.OutputMessage().ORDEM_PAG().trim());
                output.setCIF(cRA179.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA179.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA179.OutputMessage().VERSAO().trim());
                output.setCTIPO(cRA179.OutputMessage().CTIPO().trim());
                output.setNOME(cRA179.OutputMessage().NOME().trim());
                output.setCAE(cRA179.OutputMessage().CAE().trim());
                output.setNUIT(cRA179.OutputMessage().NUIT().trim());
                output.setCURSOR(cRA179.OutputMessage().CURSOR().trim());
			
				for (int iCount = 1; iCount <= cRA179.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA179Occurs occursItem = new RA179Occurs();
			
                    occursItem.setORDEM(cRA179.OutputMessage().Get_D_ORDEM(iCount).trim());
                    occursItem.setALINEA(cRA179.OutputMessage().Get_D_ALINEA(iCount).trim());
                    occursItem.setDESCRICAO(cRA179.OutputMessage().Get_D_DESCRICAO(iCount).trim());
                    occursItem.setTIPO(cRA179.OutputMessage().Get_D_TIPO(iCount).trim());
                    occursItem.setLABELCOL1(cRA179.OutputMessage().Get_D_LABELCOL1(iCount).trim());
                    occursItem.setCOL1VISIVEL(cRA179.OutputMessage().Get_D_COL1VISIVEL(iCount).trim());
                    occursItem.setVALCOL1(cRA179.OutputMessage().Get_D_VALCOL1(iCount).trim());
                    occursItem.setLABELCOL2(cRA179.OutputMessage().Get_D_LABELCOL2(iCount).trim());
                    occursItem.setCOL2VISIVEL(cRA179.OutputMessage().Get_D_COL2VISIVEL(iCount).trim());
                    occursItem.setVALCOL2(cRA179.OutputMessage().Get_D_VALCOL2(iCount).trim());
                    occursItem.setLABELCOL3(cRA179.OutputMessage().Get_D_LABELCOL3(iCount).trim());
                    occursItem.setCOL3VISIVEL(cRA179.OutputMessage().Get_D_COL3VISIVEL(iCount).trim());
                    occursItem.setVALCOL3(cRA179.OutputMessage().Get_D_VALCOL3(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
                   request.setORDEM_PAG(cRA179.OutputMessage().Get_D_ORDEM(cRA179.VIAL4000().getOCORRENCIAS()));
				response.setRA179RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA179.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA179.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA179.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA179.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA179.VIAL4000().getSESSION());
			viaHeader.setToken(cRA179.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA179.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA179.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA179.VIAL4000().getCAPLIC()+cRA179.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA179.VIAL4000().getERRMSG());
			
        }
		
        response.setRA179ListOccurs(listOccurs);
		response.setRA179Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA179RequestHeader(request);
		
		return response;
	    
	
    }
}


