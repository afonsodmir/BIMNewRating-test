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

import com.via.app.ws.message.requests.RA869RequestHeader;
import com.via.app.ws.message.responses.RA869Response;
import com.via.app.ws.message.responses.RA869Output;
import com.via.app.ws.message.responses.RA869Occurs;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA869;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_869 {

    public RAWebServices_869(){
    }

	public RA869Response RA869_ConsultaBalancoProv(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA869RequestHeader request) {
		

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
        RA869 cRA869 = new RA869(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA869Response response = new RA869Response();
        RA869Output output = new RA869Output();
		List<RA869Occurs> listOccurs = new ArrayList<RA869Occurs>();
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
        cRA869.VIAL4000().setOS(os);
        cRA869.VIAL4000().setWSVERSION(wsVersion);
		cRA869.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        //Header
    sORDEM_PAG = request.getORDEM_PAG().trim() ;
    sTEMPLATE = request.getTEMPLATE().trim() ;
    sESTADO = request.getESTADO().trim() ;
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;


		
        if (!hasError) {
			
			cRA869.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
						sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.CONSULTALISTA,sToken, false, false,  
sORDEM_PAG,sTEMPLATE,sESTADO,sCIF,sEXERCICIO,sVERSAO,
						cErrors);
			
			if (cRA869.VIAL4000().getStatus() == ExecutionStatusEnum.Success || cRA869.VIAL4000().getStatus() == ExecutionStatusEnum.EndBrowse) {
			
                output.setORDEM_PAG(cRA869.OutputMessage().ORDEM_PAG().trim());
                output.setTEMPLATE(cRA869.OutputMessage().TEMPLATE().trim());
                output.setESTADO(cRA869.OutputMessage().ESTADO().trim());
                output.setCIF(cRA869.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA869.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA869.OutputMessage().VERSAO().trim());
			
				for (int iCount = 1; iCount <= cRA869.VIAL4000().getOCORRENCIAS(); iCount++) {
					// put item on list
					RA869Occurs occursItem = new RA869Occurs();
			
                    occursItem.setORDEM(cRA869.OutputMessage().Get_D_ORDEM(iCount).trim());
                    occursItem.setIDCAMPO(cRA869.OutputMessage().Get_D_IDCAMPO(iCount).trim());
                    occursItem.setALINEA(cRA869.OutputMessage().Get_D_ALINEA(iCount).trim());
                    occursItem.setDESCRICAO(cRA869.OutputMessage().Get_D_DESCRICAO(iCount).trim());
                    occursItem.setTIPO(cRA869.OutputMessage().Get_D_TIPO(iCount).trim());
                    occursItem.setLABELCOL1(cRA869.OutputMessage().Get_D_LABELCOL1(iCount).trim());
                    occursItem.setCOL1VISIVEL(cRA869.OutputMessage().Get_D_COL1VISIVEL(iCount).trim());
                    occursItem.setVALCOL1(cRA869.OutputMessage().Get_D_VALCOL1(iCount).trim());
                    occursItem.setLABELCOL2(cRA869.OutputMessage().Get_D_LABELCOL2(iCount).trim());
                    occursItem.setCOL2VISIVEL(cRA869.OutputMessage().Get_D_COL2VISIVEL(iCount).trim());
                    occursItem.setVALCOL2(cRA869.OutputMessage().Get_D_VALCOL2(iCount).trim());
                    occursItem.setLABELCOL3(cRA869.OutputMessage().Get_D_LABELCOL3(iCount).trim());
                    occursItem.setCOL3VISIVEL(cRA869.OutputMessage().Get_D_COL3VISIVEL(iCount).trim());
                    occursItem.setVALCOL3(cRA869.OutputMessage().Get_D_VALCOL3(iCount).trim());
					listOccurs.add(occursItem);
				}
			
				// Set RequestHeader with the last item for pagination
				response.setRA869RequestHeader(request);
			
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
			viaHeader.setIndicativo(cRA869.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA869.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA869.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA869.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA869.VIAL4000().getSESSION());
			viaHeader.setToken(cRA869.VIAL4000().getTOKEN());		
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA869.VIAL4000().getFORCEUPDATE());
			//END FT
			errorHeader.setINDERROS(cRA869.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA869.VIAL4000().getCAPLIC()+cRA869.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA869.VIAL4000().getERRMSG());
			
        }
		
        response.setRA869ListOccurs(listOccurs);
		response.setRA869Output(output);
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
		response.setRA869RequestHeader(request);
		
		return response;
	    
	
    }
}


