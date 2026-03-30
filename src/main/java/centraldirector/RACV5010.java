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

public class RACV5010
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV5010(SubFormatENum cSep)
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
        mvarFields.put("ANO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ANO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ANO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ANO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("MES-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("MES-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("MES-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("MES-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("INDPOPUP-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ANO", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("MES", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TIPOEMPRESA", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("PRIORIDADE", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP", cMyType);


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


	public ErrorItem ANO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ANO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ANO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ANO", (String) mvarFields.get("ANO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ANO-MSG").getValue(false)), (String) mvarFields.get("ANO-DESC").getValue(false), "");

                return cError;
	}
	
	public String ANO()
	{
                return (String) mvarFields.get("ANO").getValue(false);
	}

	public void ReSet_ANO(String sValue)
	{
		mvarFields.get("ANO").setValue(sValue);
	}


	public ErrorItem MES_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("MES-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("MES-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("MES", (String) mvarFields.get("MES-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("MES-MSG").getValue(false)), (String) mvarFields.get("MES-DESC").getValue(false), "");

                return cError;
	}
	
	public String MES()
	{
                return (String) mvarFields.get("MES").getValue(false);
	}

	public void ReSet_MES(String sValue)
	{
		mvarFields.get("MES").setValue(sValue);
	}


	public ErrorItem TIPOEMPRESA_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TIPOEMPRESA-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TIPOEMPRESA-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TIPOEMPRESA", (String) mvarFields.get("TIPOEMPRESA-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TIPOEMPRESA-MSG").getValue(false)), (String) mvarFields.get("TIPOEMPRESA-DESC").getValue(false), "");

                return cError;
	}
	
	public String TIPOEMPRESA()
	{
                return (String) mvarFields.get("TIPOEMPRESA").getValue(false);
	}

	public void ReSet_TIPOEMPRESA(String sValue)
	{
		mvarFields.get("TIPOEMPRESA").setValue(sValue);
	}


	public ErrorItem PRIORIDADE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("PRIORIDADE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("PRIORIDADE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("PRIORIDADE", (String) mvarFields.get("PRIORIDADE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("PRIORIDADE-MSG").getValue(false)), (String) mvarFields.get("PRIORIDADE-DESC").getValue(false), "");

                return cError;
	}
	
	public String PRIORIDADE()
	{
                return (String) mvarFields.get("PRIORIDADE").getValue(false);
	}

	public void ReSet_PRIORIDADE(String sValue)
	{
		mvarFields.get("PRIORIDADE").setValue(sValue);
	}


	public ErrorItem INDPOPUP_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("INDPOPUP-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("INDPOPUP-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("INDPOPUP", (String) mvarFields.get("INDPOPUP-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("INDPOPUP-MSG").getValue(false)), (String) mvarFields.get("INDPOPUP-DESC").getValue(false), "");

                return cError;
	}
	
	public String INDPOPUP()
	{
                return (String) mvarFields.get("INDPOPUP").getValue(false);
	}

	public void ReSet_INDPOPUP(String sValue)
	{
		mvarFields.get("INDPOPUP").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sANO ,  String  sMES ,  String  sTIPOEMPRESA ,  String  sPRIORIDADE ,  String  sINDPOPUP)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("ANO").setValue(sANO, true, 'I');
        mvarFields.get("MES").setValue(sMES, true, 'I');
        mvarFields.get("TIPOEMPRESA").setValue(sTIPOEMPRESA, true, 'I');
        mvarFields.get("PRIORIDADE").setValue(sPRIORIDADE, true, 'I');
        mvarFields.get("INDPOPUP").setValue(sINDPOPUP, true, 'I');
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

