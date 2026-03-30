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

public class RACV8090
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV8090(SubFormatENum cSep)
	{
		
		MyType cMyType;
		mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CIF-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTALTMIN-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTALTMAX-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO_PAG", cMyType);


	}

	public ErrorItem CIF_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CIF-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CIF-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CIF", (String) mvarFields.get("CIF-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CIF-MSG").getValue(false)), (String) mvarFields.get("CIF-DESC").getValue(false), "");

                return cError;
	}
	
	public String CIF()
	{
                return (String) mvarFields.get("CIF").getValue(false);
	}

	public void ReSet_CIF(String sValue)
	{
		mvarFields.get("CIF").setValue(sValue);
	}


	public ErrorItem DTALTMIN_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTALTMIN-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTALTMIN-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTALTMIN", (String) mvarFields.get("DTALTMIN-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTALTMIN-MSG").getValue(false)), (String) mvarFields.get("DTALTMIN-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTALTMIN()
	{
                return (String) mvarFields.get("DTALTMIN").getValue(false);
	}

	public void ReSet_DTALTMIN(String sValue)
	{
		mvarFields.get("DTALTMIN").setValue(sValue);
	}


	public ErrorItem DTALTMAX_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTALTMAX-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTALTMAX-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTALTMAX", (String) mvarFields.get("DTALTMAX-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTALTMAX-MSG").getValue(false)), (String) mvarFields.get("DTALTMAX-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTALTMAX()
	{
                return (String) mvarFields.get("DTALTMAX").getValue(false);
	}

	public void ReSet_DTALTMAX(String sValue)
	{
		mvarFields.get("DTALTMAX").setValue(sValue);
	}


	public ErrorItem VERSAO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("VERSAO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("VERSAO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("VERSAO_PAG", (String) mvarFields.get("VERSAO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("VERSAO_PAG-MSG").getValue(false)), (String) mvarFields.get("VERSAO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String VERSAO_PAG()
	{
                return (String) mvarFields.get("VERSAO_PAG").getValue(false);
	}

	public void ReSet_VERSAO_PAG(String sValue)
	{
		mvarFields.get("VERSAO_PAG").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sDTALTMIN ,  String  sDTALTMAX ,  String  sVERSAO_PAG)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("DTALTMIN").setValue(sDTALTMIN, true, 'I');
        mvarFields.get("DTALTMAX").setValue(sDTALTMAX, true, 'I');
        mvarFields.get("VERSAO_PAG").setValue(sVERSAO_PAG, true, 'I');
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

