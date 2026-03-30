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

import com.via.app.ws.message.requests.RA625RequestHeader;
import com.via.app.ws.message.requests.RA625Request;
import com.via.app.ws.message.responses.RA625Response_Header;
import com.via.app.ws.message.responses.RA625Response;
import com.via.app.ws.message.responses.RA625Output;

import via.webservice.header.ErrorHeader;
import via.webservice.params.LoadParameters;
import via.webservice.params.Parameters;

import centraldirector.RA625;

import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.logger.Logged;



public class RAWebServices_625 {
    public RAWebServices_625(){
    }

	public RA625Response RA625_IndicadoresRacios(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA625Request request) {	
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
        RA625 cRA625 = new RA625(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA625Response response = new RA625Response();
        RA625Output output = new RA625Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";
        String sEXERCICIO = "";
        String sVERSAO = "";

		//FT 2018-06-18
        //Director
        cRA625.VIAL4000().setOS(os);
        cRA625.VIAL4000().setWSVERSION(wsVersion);
		cRA625.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
    sEXERCICIO = request.getEXERCICIO().trim() ;
    sVERSAO = request.getVERSAO().trim() ;
        
		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA625.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,sEXERCICIO,sVERSAO,
								cErrors);
			
			if (cRA625.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA625.OutputMessage().CIF().trim());
                output.setEXERCICIO(cRA625.OutputMessage().EXERCICIO().trim());
                output.setVERSAO(cRA625.OutputMessage().VERSAO().trim());
                output.setDTFECHO(cRA625.OutputMessage().DTFECHO().trim());
                output.setDTAPROV(cRA625.OutputMessage().DTAPROV().trim());
                output.setIDR001(cRA625.OutputMessage().IDR001().trim());
                output.setIDR002(cRA625.OutputMessage().IDR002().trim());
                output.setIDR003(cRA625.OutputMessage().IDR003().trim());
                output.setIDR004(cRA625.OutputMessage().IDR004().trim());
                output.setIDR005(cRA625.OutputMessage().IDR005().trim());
                output.setIDR006(cRA625.OutputMessage().IDR006().trim());
                output.setIDR007(cRA625.OutputMessage().IDR007().trim());
                output.setIDR008(cRA625.OutputMessage().IDR008().trim());
                output.setIDR009(cRA625.OutputMessage().IDR009().trim());
                output.setIDR010(cRA625.OutputMessage().IDR010().trim());
                output.setIDR011(cRA625.OutputMessage().IDR011().trim());
                output.setIDR012(cRA625.OutputMessage().IDR012().trim());
                output.setIDR013(cRA625.OutputMessage().IDR013().trim());
                output.setIDR014(cRA625.OutputMessage().IDR014().trim());
                output.setIDR015(cRA625.OutputMessage().IDR015().trim());
                output.setIDR016(cRA625.OutputMessage().IDR016().trim());
                output.setIDR017(cRA625.OutputMessage().IDR017().trim());
                output.setIDR018(cRA625.OutputMessage().IDR018().trim());
                output.setIDR019(cRA625.OutputMessage().IDR019().trim());
                output.setIDR020(cRA625.OutputMessage().IDR020().trim());
                output.setIDR021(cRA625.OutputMessage().IDR021().trim());
                output.setIDR022(cRA625.OutputMessage().IDR022().trim());
                output.setIDR023(cRA625.OutputMessage().IDR023().trim());
                output.setIDR024(cRA625.OutputMessage().IDR024().trim());
                output.setIDR025(cRA625.OutputMessage().IDR025().trim());
                output.setIDR026(cRA625.OutputMessage().IDR026().trim());
                output.setIDR027(cRA625.OutputMessage().IDR027().trim());
                output.setIDR028(cRA625.OutputMessage().IDR028().trim());
                output.setIDR029(cRA625.OutputMessage().IDR029().trim());
                output.setIDR030(cRA625.OutputMessage().IDR030().trim());
                output.setIDR031(cRA625.OutputMessage().IDR031().trim());
                output.setIDR032(cRA625.OutputMessage().IDR032().trim());
                output.setIDR033(cRA625.OutputMessage().IDR033().trim());
                output.setIDR034(cRA625.OutputMessage().IDR034().trim());
                output.setIDR035(cRA625.OutputMessage().IDR035().trim());
                output.setIDR036(cRA625.OutputMessage().IDR036().trim());
                output.setIDR037(cRA625.OutputMessage().IDR037().trim());
                output.setIDR038(cRA625.OutputMessage().IDR038().trim());
                output.setIDR039(cRA625.OutputMessage().IDR039().trim());
                output.setIDR040(cRA625.OutputMessage().IDR040().trim());
                output.setIDR041(cRA625.OutputMessage().IDR041().trim());
                output.setIDR042(cRA625.OutputMessage().IDR042().trim());
                output.setIDR043(cRA625.OutputMessage().IDR043().trim());
                output.setIDR044(cRA625.OutputMessage().IDR044().trim());
                output.setIDR045(cRA625.OutputMessage().IDR045().trim());
                output.setIDR046(cRA625.OutputMessage().IDR046().trim());
                output.setIDR047(cRA625.OutputMessage().IDR047().trim());
                output.setIDR048(cRA625.OutputMessage().IDR048().trim());
                output.setIDR049(cRA625.OutputMessage().IDR049().trim());
                output.setIDR050(cRA625.OutputMessage().IDR050().trim());
                output.setIDR051(cRA625.OutputMessage().IDR051().trim());
                output.setIDR052(cRA625.OutputMessage().IDR052().trim());
                output.setIDR053(cRA625.OutputMessage().IDR053().trim());
                output.setIDR054(cRA625.OutputMessage().IDR054().trim());
                output.setIDR055(cRA625.OutputMessage().IDR055().trim());
                output.setIDR056(cRA625.OutputMessage().IDR056().trim());
                output.setIDR057(cRA625.OutputMessage().IDR057().trim());
                output.setIDR058(cRA625.OutputMessage().IDR058().trim());
                output.setIDR059(cRA625.OutputMessage().IDR059().trim());

				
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
			viaHeader.setIndicativo(cRA625.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA625.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA625.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA625.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA625.VIAL4000().getSESSION());
			viaHeader.setToken(cRA625.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA625.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA625.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA625.VIAL4000().getCAPLIC()+cRA625.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA625.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA625Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA625Request(request);
		
	    return response;
    }
		
		
}

