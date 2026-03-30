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

public class RA703 {
	private RACV7030 mvarInputMessage;
	private RACV7031 mvarOutputMessage;
	private VIAL4000 mvarVIAL4000;
	private String paramsLocation;
	private String logId;

    public int FirstDataField() {
		return 19;
	}

	public RA703(String ParamsLocation, String sLogId) {
	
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
        	try  {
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

        cXML = null;

        mvarVIAL4000 = new VIAL4000(paramsLocation, logId);
        mvarInputMessage = new RACV7030(cSep);
        mvarOutputMessage = new RACV7031(cSep);
	}
	
	public VIAL4000 VIAL4000() {
		return mvarVIAL4000;
	}
	
	public RACV7030 InputMessage() {
		return mvarInputMessage;
	}
	
	public RACV7031 OutputMessage() {
		return mvarOutputMessage;
	}
	
	public boolean  Execute(String sCoreSys, String sSessao, String sLogin, String sNCliente, String sGnome, String sCTipoAplic, String sIndicativo1, String sMsgType, String dDoperacao, String hHoperacao,String sCpais,String sCidioma,
							String sCIndicativo, String sCcanal, String sOrigem, String sCodServico, TransactionTypeEnum eAccao,String sToken, boolean bPedidoDados,
                             String  sCIF ,  String  sEXERCICIO ,  String  sVERSAO ,  String  sCAE ,  String  sTEMPLATE ,  String  sESTADO ,  String  sRVA000 ,  String  sRVA001 ,  String  sRVA002 ,  String  sRVA003 ,  String  sRVA008 ,  String  sRVA009 ,  String  sRVA010 ,  String  sRVA011 ,  String  sRVA012 ,  String  sRVA013 ,  String  sRVA014 ,  String  sRVA015 ,  String  sRVA016 ,  String  sRVA017 ,  String  sRVA018 ,  String  sRVA019 ,  String  sRVA020 ,  String  sRVA021 ,  String  sRVA022 ,  String  sRVA023 ,  String  sRVA024 ,  String  sRVA025 ,  String  sRVA026 ,  String  sRVA027 ,  String  sRVA028 ,  String  sRVA029 ,  String  sRVA030 ,  String  sRVA031 ,  String  sRVA032 ,  String  sRVA033 ,  String  sRVA034 ,  String  sRVA035 ,  String  sRVA036 ,  String  sRVA037 ,  String  sRVA038 ,  String  sRVA039 ,  String  sRVA040 ,  String  sRVA041 ,  String  sRVA042 ,  String  sRVA043 ,  String  sRVA044 ,  String  sRVA045 ,  String  sRVA046 ,  String  sRVA047 ,  String  sRVA048 ,  String  sRVA049 ,  String  sRVA050 ,  String  sRVA051 ,  String  sRVA052 ,  String  sRVA053 ,  String  sRVA054 ,  String  sRVA055 ,  String  sRVA056 ,  String  sRVA057 ,  String  sRVA058 ,  String  sRVA059 ,  String  sRVA060 ,  String  sRVA061 ,  String  sRVA062 ,  String  sRVA063 ,  String  sRVA064 ,  String  sRVA065 ,  String  sRVA066 ,  String  sRVA067 ,  String  sRVA068 ,  String  sRVA069 ,  String  sRVA070 ,  String  sRVA071 ,  String  sRVA072 ,  String  sRVA073 ,  String  sRVA074 ,  String  sRVA075 ,  String  sRVA078 ,  String  sRVA079 ,  String  sRVA082 ,  String  sRVA083 ,  String  sRVA084 ,  String  sRVA085 ,  String  sRVA086 ,  String  sRVA087 ,  String  sRVA088 ,  String  sRVA089 ,  String  sRVA090 ,  String  sRVA091 ,  String  sRVA092 ,  String  sRVA093 ,  String  sRVA094 ,  String  sRVA095 ,  String  sRVA096 ,  String  sRVA097 ,  String  sRVA098 ,  String  sRVA099 ,  String  sRVA100 ,  String  sRVA101 ,  String  sRVA102 ,  String  sRVA103 ,  String  sRVA104 ,  String  sRVA105 ,  String  sRVA106 ,  String  sRVA107 ,  String  sRVA108 ,  String  sRVA109 ,  String  sRVA110 ,  String  sRVA111 ,  String  sRVA112 ,  String  sRVA113 ,  String  sRVA114 ,  String  sRVA115 ,  String  sRVA116 ,  String  sRVA117 ,  String  sRVA118 ,  String  sRVA119 ,  String  sRVA120 ,  String  sRVA121 ,  

							ArrayList<Object> cErrors){

		boolean bRet;
		StringHolder sLog = new StringHolder();
		ErrorItem cError; 
	    String sAccao;
	    
		bRet = true;
		sAccao = eAccao.getChar();

	    if(bRet) {

			mvarInputMessage.FormatInput(  sCIF ,  sEXERCICIO ,  sVERSAO ,  sCAE ,  sTEMPLATE ,  sESTADO ,  sRVA000 ,  sRVA001 ,  sRVA002 ,  sRVA003 ,  sRVA008 ,  sRVA009 ,  sRVA010 ,  sRVA011 ,  sRVA012 ,  sRVA013 ,  sRVA014 ,  sRVA015 ,  sRVA016 ,  sRVA017 ,  sRVA018 ,  sRVA019 ,  sRVA020 ,  sRVA021 ,  sRVA022 ,  sRVA023 ,  sRVA024 ,  sRVA025 ,  sRVA026 ,  sRVA027 ,  sRVA028 ,  sRVA029 ,  sRVA030 ,  sRVA031 ,  sRVA032 ,  sRVA033 ,  sRVA034 ,  sRVA035 ,  sRVA036 ,  sRVA037 ,  sRVA038 ,  sRVA039 ,  sRVA040 ,  sRVA041 ,  sRVA042 ,  sRVA043 ,  sRVA044 ,  sRVA045 ,  sRVA046 ,  sRVA047 ,  sRVA048 ,  sRVA049 ,  sRVA050 ,  sRVA051 ,  sRVA052 ,  sRVA053 ,  sRVA054 ,  sRVA055 ,  sRVA056 ,  sRVA057 ,  sRVA058 ,  sRVA059 ,  sRVA060 ,  sRVA061 ,  sRVA062 ,  sRVA063 ,  sRVA064 ,  sRVA065 ,  sRVA066 ,  sRVA067 ,  sRVA068 ,  sRVA069 ,  sRVA070 ,  sRVA071 ,  sRVA072 ,  sRVA073 ,  sRVA074 ,  sRVA075 ,  sRVA078 ,  sRVA079 ,  sRVA082 ,  sRVA083 ,  sRVA084 ,  sRVA085 ,  sRVA086 ,  sRVA087 ,  sRVA088 ,  sRVA089 ,  sRVA090 ,  sRVA091 ,  sRVA092 ,  sRVA093 ,  sRVA094 ,  sRVA095 ,  sRVA096 ,  sRVA097 ,  sRVA098 ,  sRVA099 ,  sRVA100 ,  sRVA101 ,  sRVA102 ,  sRVA103 ,  sRVA104 ,  sRVA105 ,  sRVA106 ,  sRVA107 ,  sRVA108 ,  sRVA109 ,  sRVA110 ,  sRVA111 ,  sRVA112 ,  sRVA113 ,  sRVA114 ,  sRVA115 ,  sRVA116 ,  sRVA117 ,  sRVA118 ,  sRVA119 ,  sRVA120 ,  sRVA121 );
			
			mvarVIAL4000.FormatInput(sSessao, sLogin, sNCliente, sGnome, sCTipoAplic, sIndicativo1, sMsgType, dDoperacao, hHoperacao, sCpais, sCidioma, 
					sCIndicativo, sCcanal, sOrigem, sCodServico, sAccao,sToken, bPedidoDados,mvarInputMessage.ReturnMessage());

			sLog.value = "";
			mvarVIAL4000.Execute(sCoreSys, sLog);
			mvarOutputMessage.FormatOutput(mvarVIAL4000.getOutputMessage());
	    			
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

