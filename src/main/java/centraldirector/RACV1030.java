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

public class RACV1030
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV1030(SubFormatENum cSep)
	{
		
		MyType cMyType;
		mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAPLIC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("COPCAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ITIPOBOTAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ITIPOBOTAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ITIPOBOTAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ITIPOBOTAO-DESC", cMyType);


        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC", cMyType);

        cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ITIPOBOTAO", cMyType);


	}

	public ErrorItem CAPLIC_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAPLIC-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAPLIC-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAPLIC", (String) mvarFields.get("CAPLIC-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAPLIC-MSG").getValue(false)), (String) mvarFields.get("CAPLIC-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAPLIC()
	{
                return (String) mvarFields.get("CAPLIC").getValue(false);
	}

	public void ReSet_CAPLIC(String sValue)
	{
		mvarFields.get("CAPLIC").setValue(sValue);
	}


	public ErrorItem COPCAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("COPCAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("COPCAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("COPCAO", (String) mvarFields.get("COPCAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("COPCAO-MSG").getValue(false)), (String) mvarFields.get("COPCAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String COPCAO()
	{
                return (String) mvarFields.get("COPCAO").getValue(false);
	}

	public void ReSet_COPCAO(String sValue)
	{
		mvarFields.get("COPCAO").setValue(sValue);
	}


	public ErrorItem ITIPOBOTAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ITIPOBOTAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ITIPOBOTAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ITIPOBOTAO", (String) mvarFields.get("ITIPOBOTAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ITIPOBOTAO-MSG").getValue(false)), (String) mvarFields.get("ITIPOBOTAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String ITIPOBOTAO()
	{
                return (String) mvarFields.get("ITIPOBOTAO").getValue(false);
	}

	public void ReSet_ITIPOBOTAO(String sValue)
	{
		mvarFields.get("ITIPOBOTAO").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCAPLIC ,  String  sCOPCAO ,  String  sITIPOBOTAO)

	{
        mvarFields.get("CAPLIC").setValue(sCAPLIC, true, 'I');
        mvarFields.get("COPCAO").setValue(sCOPCAO, true, 'I');
        mvarFields.get("ITIPOBOTAO").setValue(sITIPOBOTAO, true, 'I');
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

