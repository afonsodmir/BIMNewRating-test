package centraldirector;

import java.util.LinkedHashMap;

import convert.Convert;
import enums.FormatENum;
import enums.SubFormatENum;
import enums.TypeENum;
import functions.ErrorItem;
import functions.MyType;
import functions.CommonFunctions;
import stringutils.StringUtils;

public class RACV9030
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV9030(SubFormatENum cSep)
	{
		
		MyType cMyType;
		mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CUSERID-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDPEDIDO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID", cMyType);


	}

	public ErrorItem IDPEDIDO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDPEDIDO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDPEDIDO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDPEDIDO", (String) mvarFields.get("IDPEDIDO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDPEDIDO-MSG").getValue(false)), (String) mvarFields.get("IDPEDIDO-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDPEDIDO()
	{
                return (String) mvarFields.get("IDPEDIDO").getValue(false);
	}

	public void ReSet_IDPEDIDO(String sValue)
	{
		mvarFields.get("IDPEDIDO").setValue(sValue);
	}


	public ErrorItem CUSERID_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CUSERID-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CUSERID-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CUSERID", (String) mvarFields.get("CUSERID-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CUSERID-MSG").getValue(false)), (String) mvarFields.get("CUSERID-DESC").getValue(false), "");

                return cError;
	}
	
	public String CUSERID()
	{
                return (String) mvarFields.get("CUSERID").getValue(false);
	}

	public void ReSet_CUSERID(String sValue)
	{
		mvarFields.get("CUSERID").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sIDPEDIDO ,  String  sCUSERID)

	{
        mvarFields.get("IDPEDIDO").setValue(sIDPEDIDO, true, 'I');
        mvarFields.get("CUSERID").setValue(sCUSERID, true, 'I');
	}

	
	public String ReturnMessage()
	{
		StringBuilder sMessage = new StringBuilder();
		//MyType cMyType;
		String sOut;
		boolean bEdited;

		for(String MyTypeKey : mvarFields.keySet())
		{
			if(mvarFields.get(MyTypeKey).isEdited())
			{
				bEdited = true;
				mvarFields.get(MyTypeKey).setEdited(false);
			}
			else
			{
				bEdited = false;
			}
        
			sMessage.append(mvarFields.get(MyTypeKey).getValue(false));
			if(bEdited)
			{
				mvarFields.get(MyTypeKey).setEdited(true);
			}
		}

		sOut = sMessage.toString();

		return sOut;
	}
}

