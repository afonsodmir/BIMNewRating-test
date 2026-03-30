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

public class RACV2090
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV2090(SubFormatENum cSep)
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
        mvarFields.put("NOME-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("NOME-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("NUIT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CIF_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME", cMyType);

        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("NUIT", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ACTIVIDADES", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG", cMyType);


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


	public ErrorItem NOME_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("NOME-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("NOME-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("NOME", (String) mvarFields.get("NOME-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("NOME-MSG").getValue(false)), (String) mvarFields.get("NOME-DESC").getValue(false), "");

                return cError;
	}
	
	public String NOME()
	{
                return (String) mvarFields.get("NOME").getValue(false);
	}

	public void ReSet_NOME(String sValue)
	{
		mvarFields.get("NOME").setValue(sValue);
	}


	public ErrorItem NUIT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("NUIT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("NUIT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("NUIT", (String) mvarFields.get("NUIT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("NUIT-MSG").getValue(false)), (String) mvarFields.get("NUIT-DESC").getValue(false), "");

                return cError;
	}
	
	public String NUIT()
	{
                return (String) mvarFields.get("NUIT").getValue(false);
	}

	public void ReSet_NUIT(String sValue)
	{
		mvarFields.get("NUIT").setValue(sValue);
	}


	public ErrorItem ACTIVIDADES_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ACTIVIDADES-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ACTIVIDADES-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ACTIVIDADES", (String) mvarFields.get("ACTIVIDADES-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ACTIVIDADES-MSG").getValue(false)), (String) mvarFields.get("ACTIVIDADES-DESC").getValue(false), "");

                return cError;
	}
	
	public String ACTIVIDADES()
	{
                return (String) mvarFields.get("ACTIVIDADES").getValue(false);
	}

	public void ReSet_ACTIVIDADES(String sValue)
	{
		mvarFields.get("ACTIVIDADES").setValue(sValue);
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



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sNOME ,  String  sNUIT ,  String  sACTIVIDADES ,  String  sCIF_PAG)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("NOME").setValue(sNOME, true, 'I');
        mvarFields.get("NUIT").setValue(sNUIT, true, 'I');
        mvarFields.get("ACTIVIDADES").setValue(sACTIVIDADES, true, 'I');
        mvarFields.get("CIF_PAG").setValue(sCIF_PAG, true, 'I');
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

