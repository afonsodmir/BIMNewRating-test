package com.via.app.ws;

import java.util.ArrayList;
import java.util.List;

import com.via.app.ws.message.requests.RA201Request;
import com.via.app.ws.message.responses.RA201Output;
import com.via.app.ws.message.responses.RA201Response;

import centraldirector.RA201;
import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import functions.ErrorItem;
import via.rest.arq.Status;
import via.rest.arq.viaHeader;
import via.webservice.header.ErrorHeader;


public class RAWebServices_201 {
    public RAWebServices_201(){
    }
	public RA201Response RA201_FichaCliente(String sCoreSys, String mvarParamsLocation, String logId, String wsVersion, RA201Request request) {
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
        RA201 cRA201 = new RA201(mvarParamsLocation, logId);
        ArrayList<Object> cErrors = new ArrayList<Object>();

        RA201Response response = new RA201Response();
        RA201Output output = new RA201Output();
		List<Status> listStatus = new ArrayList<Status>();
		
        // Map input
        String sCIF = "";

		//FT 2018-06-18
        //Director
        cRA201.VIAL4000().setOS(os);
        cRA201.VIAL4000().setWSVERSION(wsVersion);
		cRA201.VIAL4000().setAPPVERSION(appVersion);
        //END FT
		
        // Header
    sCIF = request.getCIF().trim() ;
        

		
        if (!hasError) {
		
		//ReplyRequest - uma invocacao com pedido de dados = false
		cRA201.Execute(sCoreSys, sSessao, sLogin, sNrCliente,sNomeCliente, sCTipoAplic, "", "continue", dDoperacao, hHoperacao, sCpais, sCidioma, 
								sCIndicativo, sCcanal, sOrigem, sCodServico, TransactionTypeEnum.VISUALIZACAO,sToken, false, 
sCIF,
								cErrors);
			
			if (cRA201.VIAL4000().getStatus() == ExecutionStatusEnum.Success) {
			
                output.setCIF(cRA201.OutputMessage().CIF().trim());
                output.setGRUPOECON(cRA201.OutputMessage().GRUPOECON().trim());
                output.setSEGMICBS(cRA201.OutputMessage().SEGMICBS().trim());
                output.setSEGMRAT(cRA201.OutputMessage().SEGMRAT().trim());
                output.setDTSEGMENTO(cRA201.OutputMessage().DTSEGMENTO().trim());
                output.setVOLVENDAS(cRA201.OutputMessage().VOLVENDAS().trim());
                output.setCLASSIFIC(cRA201.OutputMessage().CLASSIFIC().trim());
                output.setNUIT(cRA201.OutputMessage().NUIT().trim());
                output.setCAE(cRA201.OutputMessage().CAE().trim());
                output.setDTCAE(cRA201.OutputMessage().DTCAE().trim());
                output.setSECTOR(cRA201.OutputMessage().SECTOR().trim());
                output.setXNUCASSIG(cRA201.OutputMessage().XNUCASSIG().trim());
                output.setGMODRAT(cRA201.OutputMessage().GMODRAT().trim());
                output.setDTMODRAT(cRA201.OutputMessage().DTMODRAT().trim());
                output.setGR(cRA201.OutputMessage().GR().trim());
                output.setDTGR(cRA201.OutputMessage().DTGR().trim());
                output.setGRREVISTO(cRA201.OutputMessage().GRREVISTO().trim());
                output.setDTGRREVISTO(cRA201.OutputMessage().DTGRREVISTO().trim());
                output.setXNUCREVISAO(cRA201.OutputMessage().XNUCREVISAO().trim());
                output.setGRFINAL(cRA201.OutputMessage().GRFINAL().trim());
                output.setDTGRFINAL(cRA201.OutputMessage().DTGRFINAL().trim());
                output.setXNUCAPROV(cRA201.OutputMessage().XNUCAPROV().trim());
                output.setDTULTDEST(cRA201.OutputMessage().DTULTDEST().trim());
                output.setDTULTDCLI(cRA201.OutputMessage().DTULTDCLI().trim());
                output.setDTRVA(cRA201.OutputMessage().DTRVA().trim());
                output.setXNUCRVA(cRA201.OutputMessage().XNUCRVA().trim());
                output.setDTFECHOBAL(cRA201.OutputMessage().DTFECHOBAL().trim());
                output.setXNUCFECHOBAL(cRA201.OutputMessage().XNUCFECHOBAL().trim());
                output.setDTAPROVBAL(cRA201.OutputMessage().DTAPROVBAL().trim());
                output.setXNUCAROVBAL(cRA201.OutputMessage().XNUCAROVBAL().trim());
                output.setIREDIRECT(cRA201.OutputMessage().IREDIRECT().trim());
                output.setCREDIRECT(cRA201.OutputMessage().CREDIRECT().trim());
                output.setCHVREDIR01(cRA201.OutputMessage().CHVREDIR01().trim());
                output.setCHVREDIR02(cRA201.OutputMessage().CHVREDIR02().trim());
                output.setCHVREDIR03(cRA201.OutputMessage().CHVREDIR03().trim());
                output.setCHVREDIR04(cRA201.OutputMessage().CHVREDIR04().trim());
                output.setDTABERTURA(cRA201.OutputMessage().DTABERTURA().trim());
                output.setGalerta(cRA201.OutputMessage().Galerta().trim());
                output.setRP(cRA201.OutputMessage().RP().trim());
                output.setDTALTRP(cRA201.OutputMessage().DTALTRP().trim());
                output.setANO1(cRA201.OutputMessage().ANO1().trim());
                output.setANO2(cRA201.OutputMessage().ANO2().trim());
                output.setANO3(cRA201.OutputMessage().ANO3().trim());
                output.setGR1(cRA201.OutputMessage().GR1().trim());
                output.setGR2(cRA201.OutputMessage().GR2().trim());
                output.setGR3(cRA201.OutputMessage().GR3().trim());
				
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
			viaHeader.setIndicativo(cRA201.VIAL4000().getCINDICATIVO().trim());
			viaHeader.setCanal(cRA201.VIAL4000().getCCANAL());
			viaHeader.setLogin(cRA201.VIAL4000().getLOGIN());
			viaHeader.setNrCliente(Integer.toString(cRA201.VIAL4000().getNCLIENTE()));
			viaHeader.setSessao(cRA201.VIAL4000().getSESSION());
			viaHeader.setToken(cRA201.VIAL4000().getTOKEN());
			//FT 2018-06-18
			viaHeader.setForceUpdate(cRA201.VIAL4000().getFORCEUPDATE());
			//END FT			
			errorHeader.setINDERROS(cRA201.VIAL4000().getINDERROS());
			errorHeader.setERRCODE(cRA201.VIAL4000().getCAPLIC()+cRA201.VIAL4000().getNRERRO());
			errorHeader.setDESCERR(cRA201.VIAL4000().getERRMSG());
		
		}

		
		
		response.setRA201Output(output); 
		response.setErrorheader(errorHeader);
		response.setListStatus(listStatus);
			
	    response.setRA201Request(request);
	    return response;
    }
		
		
}


