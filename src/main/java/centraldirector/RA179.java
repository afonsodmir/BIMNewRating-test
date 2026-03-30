package centraldirector;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.LinkedHashMap;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.rpc.holders.StringHolder;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import com.via.app.errors.ATCK0001;

import viamain.VIAL4000;
import enums.ExecutionStatusEnum;
import enums.TransactionTypeEnum;
import enums.SubFormatENum;
import functions.ErrorItem;
import stringutils.StringUtils;
import convert.Convert;
import xmlutils.XmlUtils;

public class RA179  {
	private RACV1790 mvarInputMessage;
	private RACV1791 mvarOutputMessage;
	private VIAL4000 mvarVIAL4000;
	private String paramsLocation;
	private String logId;

	public int FirstDataField() {
		return 10;
    }
	
	public RA179(String ParamsLocation, String sLogId) {
	
		logId = sLogId;
		String sFileName = null;
		Document cXML = null;
		SubFormatENum cSep = null;
		InputSource is = new InputSource();
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
	    DocumentBuilder db = null;
	    StringBuilder XML = new StringBuilder();
		paramsLocation = ParamsLocation;
		
		File gtLoc = new File(paramsLocation + "/Params");
		
		try {
			sFileName = gtLoc.getCanonicalPath() + "/Main.XML";
		} 
		catch (IOException e) {} 
		
        cSep = SubFormatENum.SepColon;
        if(new File(sFileName.trim()).exists()) {
        	try {
        		db = dbf.newDocumentBuilder();
        	}
        	catch(ParserConfigurationException e){}
			
			try {
			    BufferedReader in = new BufferedReader(new FileReader(sFileName));
			    String str;
			    while ((str = in.readLine()) != null) {
			    	XML.append(str);
			    }
			    in.close();
			} 
			catch (IOException e) {}
			
        	is.setCharacterStream(new StringReader(XML.toString()));
			try {
				cXML = db.parse(is);
			} 
			catch (SAXException e) {} 
			catch (IOException e) {}
        	
			String sAux = XmlUtils.ReadXMLTag(cXML, "TimeSeparator");
            if(sAux.trim().equals(":")) {
            	cSep = SubFormatENum.SepColon;
            }
            else if(sAux.trim().equals(".")) {
            	cSep = SubFormatENum.SepPeriod;
            }
            else {
            	cSep = SubFormatENum.SepColon;
            }
        }

        mvarVIAL4000 = new VIAL4000(paramsLocation, logId);
        mvarInputMessage = new RACV1790(cSep);
        mvarOutputMessage = new RACV1791(cSep);
	}
	
	public VIAL4000 VIAL4000() {
		return mvarVIAL4000;
	}
	
	public RACV1790 InputMessage() {
		return mvarInputMessage;
	}
	
	public RACV1791 OutputMessage() {
		return mvarOutputMessage;
	}
	
	public boolean Execute(String sCoreSys, String sSessao, String sLogin, String sNCliente, String sGnome, String sCTipoAplic, String sIndicativo1, String sMsgType, String dDoperacao, String hHoperacao,String sCpais,String sCidioma,
							String sCIndicativo, String sCcanal, String sOrigem, String sCodServico, TransactionTypeEnum eAccao,String sToken, boolean bPedidoDados, boolean bEndBrowse,
                             String  sIDTIPOIND_PAG ,  String  sORDEM_PAG ,  String  sCIF ,  String  sEXERCICIO ,  String  sVERSAO ,  String  sCTIPO ,  String  sNOME ,  String  sCAE ,  String  sNUIT ,  String  sCURSOR ,  

							ArrayList<Object> cErrors){

		boolean bRet;
		StringHolder sLog = new StringHolder();
		ErrorItem cError; 
		String sAccao;
		String sOccurs;
		int iOccurs;

		bRet = true;
		sAccao = eAccao.getChar();

//[%VALIDATEINPUTFIELDS%]

	    if(bRet) {
	    	if(bEndBrowse) {
				sOccurs = "";
	    		iOccurs = 0;
	    		do {

	    			mvarInputMessage.FormatInput(  sIDTIPOIND_PAG ,  sORDEM_PAG ,  sCIF ,  sEXERCICIO ,  sVERSAO ,  sCTIPO ,  sNOME ,  sCAE ,  sNUIT ,  sCURSOR );
					mvarVIAL4000.FormatInput(sSessao, sLogin, sNCliente, sGnome, sCTipoAplic, sIndicativo1, sMsgType, dDoperacao, hHoperacao, sCpais, sCidioma, 
	    					sCIndicativo, sCcanal, sOrigem, sCodServico, sAccao,sToken, bPedidoDados,mvarInputMessage.ReturnMessage());

	    			sLog.value = "";
	    			mvarVIAL4000.Execute(sCoreSys, sLog);
	    			mvarOutputMessage.FormatOutput(mvarVIAL4000.getOutputMessage());
	    			
	    			if(mvarVIAL4000.getStatus() == ExecutionStatusEnum.Success) {
	    				iOccurs = iOccurs + mvarVIAL4000.getOCORRENCIAS();
	    				sOccurs = sOccurs + mvarOutputMessage.getXMLOccurs(mvarVIAL4000.getOCORRENCIAS() -1, sCidioma);
	    				sOccurs = sOccurs.replace("<DataItems>", "");
	    				sOccurs = sOccurs.replace("</DataItems>", "");
                        sORDEM_PAG = mvarOutputMessage.Get_D_ORDEM(mvarVIAL4000.getOCORRENCIAS());
    				}
	    			else if(mvarVIAL4000.getStatus() == ExecutionStatusEnum.EndBrowse) {
	    				iOccurs = iOccurs + mvarVIAL4000.getOCORRENCIAS();
	    				sOccurs = sOccurs + mvarOutputMessage.getXMLOccurs(mvarVIAL4000.getOCORRENCIAS(), sCidioma);
	    				sOccurs = sOccurs.replace("<DataItems>", "");
	    				sOccurs = sOccurs.replace("</DataItems>", "");
	    				mvarOutputMessage.SetOccursFromXML(sOccurs);
	    				break;
    				}
	    			else {
	    				break;
    				}
    			} while(true);
    		}
	    	else {

				mvarInputMessage.FormatInput(  sIDTIPOIND_PAG ,  sORDEM_PAG ,  sCIF ,  sEXERCICIO ,  sVERSAO ,  sCTIPO ,  sNOME ,  sCAE ,  sNUIT ,  sCURSOR);
	    		mvarVIAL4000.FormatInput(sSessao, sLogin, sNCliente, sGnome, sCTipoAplic, sIndicativo1, sMsgType, dDoperacao, hHoperacao, sCpais, sCidioma, 
    					sCIndicativo, sCcanal, sOrigem, sCodServico, sAccao,sToken, bPedidoDados,mvarInputMessage.ReturnMessage());
	    		sLog.value = "";
	    		mvarVIAL4000.Execute(sCoreSys, sLog);
	    		mvarOutputMessage.FormatOutput(mvarVIAL4000.getOutputMessage());
    		}
	    	
	    	if(mvarVIAL4000.isErrors()) {
				bRet = false;
	    		cError = new ErrorItem("ARCHITECTURE", "1", "AT", mvarVIAL4000.getNRERRO(), mvarVIAL4000.getERRMSG());
	    		cErrors.add(cError);
    		}
	    	else {
	    		bRet = !mvarOutputMessage.isErrors();
	    		cErrors.addAll(mvarOutputMessage.ReturnErrors());
    		}
			//cErrors.addAll(mvarVIAL4000.ReturnExternalErrors());
			
			if((cErrors.isEmpty()) && (mvarVIAL4000.getStatus() == ExecutionStatusEnum.FunctionalError)){
				bRet = false;
	    		cError = new ErrorItem("ARCHITECTURE", "1", "AT", ATCK0001.ATCK0001_ERRO_FU_SEM_ERRO, mvarVIAL4000.getERRMSG());
	    		cErrors.add(cError);
			}

		if((!cErrors.isEmpty()) && (mvarVIAL4000.getStatus() == ExecutionStatusEnum.FunctionalError)){
				for(int i = 0; i < cErrors.size(); i++){
					cError = (ErrorItem) cErrors.get(i);
					 if (cError.ErrorCode() == 0 && cError.StatusCode().equals("1"))
					{
						bRet = false;
						cError = new ErrorItem("ARCHITECTURE", "1", "AT", ATCK0001.ATCK0001_ERRO_FU_ERRO_ZERO, mvarVIAL4000.getERRMSG());
						cErrors.add(cError);
						break;						
					}
				}
			}

//[%CODESTABLEHANDLING%]

//[%LOCALSYNCHANDLING%]

    	}
	    return bRet;
    }
}

