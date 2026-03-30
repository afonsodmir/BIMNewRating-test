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

import com.via.app.ws.message.requests.RA879RequestHeader;
import com.via.app.ws.message.responses.RA879Response;
import com.via.app.ws.message.responses.RA879Output;
import com.via.app.ws.message.responses.RA879Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA879;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_879 {
    public RAWebServices_879(){
    }

	public RA879Response RA879_CarregBalancoProv(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA879RequestHeader request) {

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
        RA879 cRA879 = new RA879(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA879Response response = new RA879Response();
        RA879Output output = new RA879Output();
		List<RA879Occurs> listOccurs = new ArrayList<RA879Occurs>();
		List<Status> listStatus = new ArrayList<Status>();

        // Map input
        String sORDEM_PAG = "";
        String sTEMPLATE = "";
        String sESTADO = "";
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";
  
        //FT 2018-06-18
        //Director
        cRA879.VIAL4000().setOS(os);
        cRA879.VIAL4000().setWSVERSION(wsVersion);
		cRA879.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sORDEM_PAG = request.getORDEM_PAG().trim() ;
    sTEMPLATE = request.getTEMPLATE().trim() ;
    sESTADO = request.getESTADO().trim() ;
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;


        if (!hasError) {
			
			cRA879.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sORDEM_PAG,sTEMPLATE,sESTADO,sCIF,sEXERCICIO,sVERSAO,
						cErrors);
			
			if (cRA879.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA879.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setORDEM_PAG(cRA879.OutputMessage().ORDEM_PAG().trim());
                output.setTEMPLATE(cRA879.OutputMessage().TEMPLATE().trim());
                output.setESTADO(cRA879.OutputMessage().ESTADO().trim());
                output.setCIF(cRA879.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA879.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA879.OutputMessage().VERSAO().trim());
			
				for (int iCount = 1; iCount <= cRA879.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA879Occurs occursItem = new RA879Occurs();
			
                    occursItem.setORDEM(cRA879.OutputMessage().Get_D_ORDEM(iCount).trim());
                    occursItem.setIDCAMPO(cRA879.OutputMessage().Get_D_IDCAMPO(iCount).trim());
                    occursItem.setALINEA(cRA879.OutputMessage().Get_D_ALINEA(iCount).trim());
                    occursItem.setDESCRICAO(cRA879.OutputMessage().Get_D_DESCRICAO(iCount).trim());
                    occursItem.setTIPO(cRA879.OutputMessage().Get_D_TIPO(iCount).trim());
                    occursItem.setLABELCOL1(cRA879.OutputMessage().Get_D_LABELCOL1(iCount).trim());
                    occursItem.setCOL1VISIVEL(cRA879.OutputMessage().Get_D_COL1VISIVEL(iCount).trim());
                    occursItem.setVALCOL1(cRA879.OutputMessage().Get_D_VALCOL1(iCount).trim());
                    occursItem.setLABELCOL2(cRA879.OutputMessage().Get_D_LABELCOL2(iCount).trim());
                    occursItem.setCOL2VISIVEL(cRA879.OutputMessage().Get_D_COL2VISIVEL(iCount).trim());
                    occursItem.setVALCOL2(cRA879.OutputMessage().Get_D_VALCOL2(iCount).trim());
                    occursItem.setLABELCOL3(cRA879.OutputMessage().Get_D_LABELCOL3(iCount).trim());
                    occursItem.setCOL3VISIVEL(cRA879.OutputMessage().Get_D_COL3VISIVEL(iCount).trim());
                    occursItem.setVALCOL3(cRA879.OutputMessage().Get_D_VALCOL3(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
				response.setRA879RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA879.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA879.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA879.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA879.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA879.VIAL4000().getSESSION());
			viaHeader.setToken(cRA879.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA879.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA879.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA879.VIAL4000().getCAPLIC()+cRA879.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA879.VIAL4000().getERRMSG());
			
        }
		
        response.setRA879ListOccurs(listOccurs);
		response.setRA879Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA879RequestHeader(request);
		
		return response;
	    
	
    }
}


