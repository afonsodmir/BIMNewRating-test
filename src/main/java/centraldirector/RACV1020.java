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

public class RACV1020
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV1020(SubFormatENum cSep)
	{
		
		MyType cMyType;
		mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("XNUC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-DESC", cMyType);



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
        mvarFields.put("CSUBOPCAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC", cMyType);

        cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO", cMyType);

        cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO", cMyType);


	}

	public ErrorItem XNUC_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("XNUC-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("XNUC-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("XNUC", (String) mvarFields.get("XNUC-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("XNUC-MSG").getValue(false)), (String) mvarFields.get("XNUC-DESC").getValue(false), "");

                return cError;
	}
	
	public String XNUC()
	{
                return (String) mvarFields.get("XNUC").getValue(false);
	}

	public void ReSet_XNUC(String sValue)
	{
		mvarFields.get("XNUC").setValue(sValue);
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


	public ErrorItem CSUBOPCAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CSUBOPCAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CSUBOPCAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CSUBOPCAO", (String) mvarFields.get("CSUBOPCAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CSUBOPCAO-MSG").getValue(false)), (String) mvarFields.get("CSUBOPCAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String CSUBOPCAO()
	{
                return (String) mvarFields.get("CSUBOPCAO").getValue(false);
	}

	public void ReSet_CSUBOPCAO(String sValue)
	{
		mvarFields.get("CSUBOPCAO").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sXNUC ,  String  sCAPLIC ,  String  sCOPCAO ,  String  sCSUBOPCAO)

	{
        mvarFields.get("XNUC").setValue(sXNUC, true, 'I');
        mvarFields.get("CAPLIC").setValue(sCAPLIC, true, 'I');
        mvarFields.get("COPCAO").setValue(sCOPCAO, true, 'I');
        mvarFields.get("CSUBOPCAO").setValue(sCSUBOPCAO, true, 'I');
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

