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

public class RACV1110
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV1110(SubFormatENum cSep)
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
        mvarFields.put("IDGR-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-DESC", cMyType);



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
        mvarFields.put("VERSAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDCOMENT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDCOMENT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDCOMENT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDCOMENT-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CPROCESSO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CPROCESSO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CPROCESSO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CPROCESSO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GFICHEIRO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GFICHEIRO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("GFICHEIRO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GFICHEIRO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOCOMENT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOCOMENT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TIPOCOMENT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOCOMENT-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ANO", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("MES", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDCOMENT", cMyType);

        cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CPROCESSO", cMyType);

        cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GFICHEIRO", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TIPOCOMENT", cMyType);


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


	public ErrorItem IDGR_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDGR-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDGR-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDGR", (String) mvarFields.get("IDGR-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDGR-MSG").getValue(false)), (String) mvarFields.get("IDGR-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDGR()
	{
                return (String) mvarFields.get("IDGR").getValue(false);
	}

	public void ReSet_IDGR(String sValue)
	{
		mvarFields.get("IDGR").setValue(sValue);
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


	public ErrorItem VERSAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("VERSAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("VERSAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("VERSAO", (String) mvarFields.get("VERSAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("VERSAO-MSG").getValue(false)), (String) mvarFields.get("VERSAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String VERSAO()
	{
                return (String) mvarFields.get("VERSAO").getValue(false);
	}

	public void ReSet_VERSAO(String sValue)
	{
		mvarFields.get("VERSAO").setValue(sValue);
	}


	public ErrorItem IDCOMENT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDCOMENT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDCOMENT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDCOMENT", (String) mvarFields.get("IDCOMENT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDCOMENT-MSG").getValue(false)), (String) mvarFields.get("IDCOMENT-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDCOMENT()
	{
                return (String) mvarFields.get("IDCOMENT").getValue(false);
	}

	public void ReSet_IDCOMENT(String sValue)
	{
		mvarFields.get("IDCOMENT").setValue(sValue);
	}


	public ErrorItem CPROCESSO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CPROCESSO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CPROCESSO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CPROCESSO", (String) mvarFields.get("CPROCESSO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CPROCESSO-MSG").getValue(false)), (String) mvarFields.get("CPROCESSO-DESC").getValue(false), "");

                return cError;
	}
	
	public String CPROCESSO()
	{
                return (String) mvarFields.get("CPROCESSO").getValue(false);
	}

	public void ReSet_CPROCESSO(String sValue)
	{
		mvarFields.get("CPROCESSO").setValue(sValue);
	}


	public ErrorItem GFICHEIRO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("GFICHEIRO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("GFICHEIRO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("GFICHEIRO", (String) mvarFields.get("GFICHEIRO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("GFICHEIRO-MSG").getValue(false)), (String) mvarFields.get("GFICHEIRO-DESC").getValue(false), "");

                return cError;
	}
	
	public String GFICHEIRO()
	{
                return (String) mvarFields.get("GFICHEIRO").getValue(false);
	}

	public void ReSet_GFICHEIRO(String sValue)
	{
		mvarFields.get("GFICHEIRO").setValue(sValue);
	}


	public ErrorItem TIPOCOMENT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TIPOCOMENT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TIPOCOMENT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TIPOCOMENT", (String) mvarFields.get("TIPOCOMENT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TIPOCOMENT-MSG").getValue(false)), (String) mvarFields.get("TIPOCOMENT-DESC").getValue(false), "");

                return cError;
	}
	
	public String TIPOCOMENT()
	{
                return (String) mvarFields.get("TIPOCOMENT").getValue(false);
	}

	public void ReSet_TIPOCOMENT(String sValue)
	{
		mvarFields.get("TIPOCOMENT").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sIDGR ,  String  sANO ,  String  sMES ,  String  sVERSAO ,  String  sIDCOMENT ,  String  sCPROCESSO ,  String  sGFICHEIRO ,  String  sTIPOCOMENT)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("IDGR").setValue(sIDGR, true, 'I');
        mvarFields.get("ANO").setValue(sANO, true, 'I');
        mvarFields.get("MES").setValue(sMES, true, 'I');
        mvarFields.get("VERSAO").setValue(sVERSAO, true, 'I');
        mvarFields.get("IDCOMENT").setValue(sIDCOMENT, true, 'I');
        mvarFields.get("CPROCESSO").setValue(sCPROCESSO, true, 'I');
        mvarFields.get("GFICHEIRO").setValue(sGFICHEIRO, true, 'I');
        mvarFields.get("TIPOCOMENT").setValue(sTIPOCOMENT, true, 'I');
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

