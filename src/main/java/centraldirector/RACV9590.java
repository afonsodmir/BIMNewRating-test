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

public class RACV9590
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV9590(SubFormatENum cSep)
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
        mvarFields.put("XNUC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("XNUC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TipoAccoes-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TipoAccoes-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TipoAccoes-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TipoAccoes-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GrupoAccoes", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TipoAccoes", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDAUDIT_PAG", cMyType);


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


	public ErrorItem GrupoAccoes_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("GrupoAccoes-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("GrupoAccoes-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("GrupoAccoes", (String) mvarFields.get("GrupoAccoes-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("GrupoAccoes-MSG").getValue(false)), (String) mvarFields.get("GrupoAccoes-DESC").getValue(false), "");

                return cError;
	}
	
	public String GrupoAccoes()
	{
                return (String) mvarFields.get("GrupoAccoes").getValue(false);
	}

	public void ReSet_GrupoAccoes(String sValue)
	{
		mvarFields.get("GrupoAccoes").setValue(sValue);
	}


	public ErrorItem TipoAccoes_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TipoAccoes-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TipoAccoes-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TipoAccoes", (String) mvarFields.get("TipoAccoes-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TipoAccoes-MSG").getValue(false)), (String) mvarFields.get("TipoAccoes-DESC").getValue(false), "");

                return cError;
	}
	
	public String TipoAccoes()
	{
                return (String) mvarFields.get("TipoAccoes").getValue(false);
	}

	public void ReSet_TipoAccoes(String sValue)
	{
		mvarFields.get("TipoAccoes").setValue(sValue);
	}


	public ErrorItem DTACCAOMIN_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTACCAOMIN-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTACCAOMIN-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTACCAOMIN", (String) mvarFields.get("DTACCAOMIN-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTACCAOMIN-MSG").getValue(false)), (String) mvarFields.get("DTACCAOMIN-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTACCAOMIN()
	{
                return (String) mvarFields.get("DTACCAOMIN").getValue(false);
	}

	public void ReSet_DTACCAOMIN(String sValue)
	{
		mvarFields.get("DTACCAOMIN").setValue(sValue);
	}


	public ErrorItem DTACCAOMAX_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTACCAOMAX-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTACCAOMAX-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTACCAOMAX", (String) mvarFields.get("DTACCAOMAX-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTACCAOMAX-MSG").getValue(false)), (String) mvarFields.get("DTACCAOMAX-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTACCAOMAX()
	{
                return (String) mvarFields.get("DTACCAOMAX").getValue(false);
	}

	public void ReSet_DTACCAOMAX(String sValue)
	{
		mvarFields.get("DTACCAOMAX").setValue(sValue);
	}


	public ErrorItem IDAUDIT_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDAUDIT_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDAUDIT_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDAUDIT_PAG", (String) mvarFields.get("IDAUDIT_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDAUDIT_PAG-MSG").getValue(false)), (String) mvarFields.get("IDAUDIT_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDAUDIT_PAG()
	{
                return (String) mvarFields.get("IDAUDIT_PAG").getValue(false);
	}

	public void ReSet_IDAUDIT_PAG(String sValue)
	{
		mvarFields.get("IDAUDIT_PAG").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sXNUC ,  String  sGrupoAccoes ,  String  sTipoAccoes ,  String  sDTACCAOMIN ,  String  sDTACCAOMAX ,  String  sIDAUDIT_PAG)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("XNUC").setValue(sXNUC, true, 'I');
        mvarFields.get("GrupoAccoes").setValue(sGrupoAccoes, true, 'I');
        mvarFields.get("TipoAccoes").setValue(sTipoAccoes, true, 'I');
        mvarFields.get("DTACCAOMIN").setValue(sDTACCAOMIN, true, 'I');
        mvarFields.get("DTACCAOMAX").setValue(sDTACCAOMAX, true, 'I');
        mvarFields.get("IDAUDIT_PAG").setValue(sIDAUDIT_PAG, true, 'I');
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

