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

public class RACV1890
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV1890(SubFormatENum cSep)
	{
		
		MyType cMyType;
		mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CODTABLE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAMPOF-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG", cMyType);


	}

	public ErrorItem CODTABLE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CODTABLE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CODTABLE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CODTABLE", (String) mvarFields.get("CODTABLE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CODTABLE-MSG").getValue(false)), (String) mvarFields.get("CODTABLE-DESC").getValue(false), "");

                return cError;
	}
	
	public String CODTABLE()
	{
                return (String) mvarFields.get("CODTABLE").getValue(false);
	}

	public void ReSet_CODTABLE(String sValue)
	{
		mvarFields.get("CODTABLE").setValue(sValue);
	}


	public ErrorItem CAMPOF_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAMPOF-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAMPOF-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAMPOF", (String) mvarFields.get("CAMPOF-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAMPOF-MSG").getValue(false)), (String) mvarFields.get("CAMPOF-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAMPOF()
	{
                return (String) mvarFields.get("CAMPOF").getValue(false);
	}

	public void ReSet_CAMPOF(String sValue)
	{
		mvarFields.get("CAMPOF").setValue(sValue);
	}


	public ErrorItem CAMPO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAMPO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAMPO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAMPO_PAG", (String) mvarFields.get("CAMPO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAMPO_PAG-MSG").getValue(false)), (String) mvarFields.get("CAMPO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAMPO_PAG()
	{
                return (String) mvarFields.get("CAMPO_PAG").getValue(false);
	}

	public void ReSet_CAMPO_PAG(String sValue)
	{
		mvarFields.get("CAMPO_PAG").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCODTABLE ,  String  sCAMPOF ,  String  sCAMPO_PAG)

	{
        mvarFields.get("CODTABLE").setValue(sCODTABLE, true, 'I');
        mvarFields.get("CAMPOF").setValue(sCAMPOF, true, 'I');
        mvarFields.get("CAMPO_PAG").setValue(sCAMPO_PAG, true, 'I');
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

