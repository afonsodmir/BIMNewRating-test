package com.via.app.ws;

import java.util.ArrayList;
import java.util.List;

import com.via.app.ws.message.responses.RA101Output;
import com.via.app.ws.message.responses.RA101Response;

import centraldirector.RA101;

import com.via.app.ws.message.requests.RA101Request;
import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.arq.Status;
import via.rest.arq.viaHeader;
import via.webservice.header.ErrorHeader;

public class RAWebServices_101 {
	public RAWebServices_101(){
    }
	public RA101Response RA101_Login(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA101Request request) {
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
        RA101 cRA101 = new RA101(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA101Response response = new RA101Response();
        RA101Output output = new RA101Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sXNUC = "";
        String sGPERFILAD1 = "";
        String sGPERFILAD2 = "";
        String sGPERFILAD3 = "";
        String sGPERFILAD4 = "";
        String sGPERFILAD5 = "";
        String sGPERFILAD6 = "";
        String sGPERFILAD7 = "";
        String sGPERFILAD8 = "";
        String sGPERFILAD9 = "";
        String sGPERFILAD10 = "";
        String sGPERFILAD11 = "";
        String sGPERFILAD12 = "";
        String sGPERFILAD13 = "";
        String sGPERFILAD14 = "";
        String sGPERFILAD15 = "";
        String sGPERFILAD16 = "";
        String sGPERFILAD17 = "";
        String sGPERFILAD18 = "";
        String sGPERFILAD19 = "";
        String sGPERFILAD20 = "";

		//FT 2018-06-18
        //Director
        cRA101.VIAL4000().setOS(os);
        cRA101.VIAL4000().setWSVERSION(wsVersion);
		cRA101.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sXNUC = request.getXNUC().trim() ;
    sGPERFILAD1 = request.getGPERFILAD1().trim() ;
    sGPERFILAD2 = request.getGPERFILAD2().trim() ;
    sGPERFILAD3 = request.getGPERFILAD3().trim() ;
    sGPERFILAD4 = request.getGPERFILAD4().trim() ;
    sGPERFILAD5 = request.getGPERFILAD5().trim() ;
    sGPERFILAD6 = request.getGPERFILAD6().trim() ;
    sGPERFILAD7 = request.getGPERFILAD7().trim() ;
    sGPERFILAD8 = request.getGPERFILAD8().trim() ;
    sGPERFILAD9 = request.getGPERFILAD9().trim() ;
    sGPERFILAD10 = request.getGPERFILAD10().trim() ;
    sGPERFILAD11 = request.getGPERFILAD11().trim() ;
    sGPERFILAD12 = request.getGPERFILAD12().trim() ;
    sGPERFILAD13 = request.getGPERFILAD13().trim() ;
    sGPERFILAD14 = request.getGPERFILAD14().trim() ;
    sGPERFILAD15 = request.getGPERFILAD15().trim() ;
    sGPERFILAD16 = request.getGPERFILAD16().trim() ;
    sGPERFILAD17 = request.getGPERFILAD17().trim() ;
    sGPERFILAD18 = request.getGPERFILAD18().trim() ;
    sGPERFILAD19 = request.getGPERFILAD19().trim() ;
    sGPERFILAD20 = request.getGPERFILAD20().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA101.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sXNUC,sGPERFILAD1,sGPERFILAD2,sGPERFILAD3,sGPERFILAD4,sGPERFILAD5,sGPERFILAD6,sGPERFILAD7,sGPERFILAD8,sGPERFILAD9,sGPERFILAD10,sGPERFILAD11,sGPERFILAD12,sGPERFILAD13,sGPERFILAD14,sGPERFILAD15,sGPERFILAD16,sGPERFILAD17,sGPERFILAD18,sGPERFILAD19,sGPERFILAD20,
								cErrors);
			
			if (cRA101.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setXNUC(cRA101.OutputMessage().XNUC().trim());
                output.setGPERFIL1(cRA101.OutputMessage().GPERFIL1().trim());
                output.setGPERFIL2(cRA101.OutputMessage().GPERFIL2().trim());
                output.setGPERFIL3(cRA101.OutputMessage().GPERFIL3().trim());
                output.setGPERFIL4(cRA101.OutputMessage().GPERFIL4().trim());
                output.setGPERFIL5(cRA101.OutputMessage().GPERFIL5().trim());
                output.setGPERFIL6(cRA101.OutputMessage().GPERFIL6().trim());
                output.setGPERFIL7(cRA101.OutputMessage().GPERFIL7().trim());
                output.setGPERFIL8(cRA101.OutputMessage().GPERFIL8().trim());
                output.setGPERFIL9(cRA101.OutputMessage().GPERFIL9().trim());
                output.setGPERFIL10(cRA101.OutputMessage().GPERFIL10().trim());
                output.setGPERFIL11(cRA101.OutputMessage().GPERFIL11().trim());
                output.setGPERFIL12(cRA101.OutputMessage().GPERFIL12().trim());
                output.setGPERFIL13(cRA101.OutputMessage().GPERFIL13().trim());
                output.setGPERFIL14(cRA101.OutputMessage().GPERFIL14().trim());
                output.setGPERFIL15(cRA101.OutputMessage().GPERFIL15().trim());
                output.setGPERFIL16(cRA101.OutputMessage().GPERFIL16().trim());
                output.setGPERFIL17(cRA101.OutputMessage().GPERFIL17().trim());
                output.setGPERFIL18(cRA101.OutputMessage().GPERFIL18().trim());
                output.setGPERFIL19(cRA101.OutputMessage().GPERFIL19().trim());
                output.setGPERFIL20(cRA101.OutputMessage().GPERFIL20().trim());

				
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
					
				
			}else{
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
			viaHeader.setIndicativo(cRA101.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA101.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA101.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA101.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA101.VIAL4000().getSESSION());
			viaHeader.setToken(cRA101.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA101.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA101.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA101.VIAL4000().getCAPLIC()+cRA101.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA101.VIAL4000().getERRMSG());
		
		}

		
		response.setRA101Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA101Request(request);
		
	    return response;
    }
		
		
}

