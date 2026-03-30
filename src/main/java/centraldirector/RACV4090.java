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

public class RACV4090
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV4090(SubFormatENum cSep)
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
        mvarFields.put("CIF_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CIF_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR_PAG", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("SEQ_PAG", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TIPOACTIVID", cMyType);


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


	public ErrorItem CIF_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CIF_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CIF_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CIF_PAG", (String) mvarFields.get("CIF_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CIF_PAG-MSG").getValue(false)), (String) mvarFields.get("CIF_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String CIF_PAG()
	{
                return (String) mvarFields.get("CIF_PAG").getValue(false);
	}

	public void ReSet_CIF_PAG(String sValue)
	{
		mvarFields.get("CIF_PAG").setValue(sValue);
	}


	public ErrorItem IDGR_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDGR_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDGR_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDGR_PAG", (String) mvarFields.get("IDGR_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDGR_PAG-MSG").getValue(false)), (String) mvarFields.get("IDGR_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDGR_PAG()
	{
                return (String) mvarFields.get("IDGR_PAG").getValue(false);
	}

	public void ReSet_IDGR_PAG(String sValue)
	{
		mvarFields.get("IDGR_PAG").setValue(sValue);
	}


	public ErrorItem SEQ_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("SEQ_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("SEQ_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("SEQ_PAG", (String) mvarFields.get("SEQ_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("SEQ_PAG-MSG").getValue(false)), (String) mvarFields.get("SEQ_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String SEQ_PAG()
	{
                return (String) mvarFields.get("SEQ_PAG").getValue(false);
	}

	public void ReSet_SEQ_PAG(String sValue)
	{
		mvarFields.get("SEQ_PAG").setValue(sValue);
	}


	public ErrorItem TIPOACTIVID_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TIPOACTIVID-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TIPOACTIVID-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TIPOACTIVID", (String) mvarFields.get("TIPOACTIVID-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TIPOACTIVID-MSG").getValue(false)), (String) mvarFields.get("TIPOACTIVID-DESC").getValue(false), "");

                return cError;
	}
	
	public String TIPOACTIVID()
	{
                return (String) mvarFields.get("TIPOACTIVID").getValue(false);
	}

	public void ReSet_TIPOACTIVID(String sValue)
	{
		mvarFields.get("TIPOACTIVID").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sCIF_PAG ,  String  sIDGR_PAG ,  String  sSEQ_PAG ,  String  sTIPOACTIVID)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("CIF_PAG").setValue(sCIF_PAG, true, 'I');
        mvarFields.get("IDGR_PAG").setValue(sIDGR_PAG, true, 'I');
        mvarFields.get("SEQ_PAG").setValue(sSEQ_PAG, true, 'I');
        mvarFields.get("TIPOACTIVID").setValue(sTIPOACTIVID, true, 'I');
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

