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

public class RACV5610
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV5610(SubFormatENum cSep)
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
        mvarFields.put("EXERCICIO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("EXERCICIO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-DESC", cMyType);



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











        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(7, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDCOMENT", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(25, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ORIGCOMENT", cMyType);

        cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DATAHORA", cMyType);

        cMyType = new MyType(3000, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COMENTARIO", cMyType);

        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("NPRODIGITA", cMyType);

        cMyType = new MyType(255, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOMEDIGITA", cMyType);

        cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDANEXO", cMyType);

        cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOMESERVIDOR", cMyType);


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


	public ErrorItem EXERCICIO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("EXERCICIO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("EXERCICIO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("EXERCICIO", (String) mvarFields.get("EXERCICIO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("EXERCICIO-MSG").getValue(false)), (String) mvarFields.get("EXERCICIO-DESC").getValue(false), "");

                return cError;
	}
	
	public String EXERCICIO()
	{
                return (String) mvarFields.get("EXERCICIO").getValue(false);
	}

	public void ReSet_EXERCICIO(String sValue)
	{
		mvarFields.get("EXERCICIO").setValue(sValue);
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



	public String XNUC()
	{
                return (String)mvarFields.get("XNUC").getValue(false);
	}

	public void ReSet_XNUC(String sValue)
	{
		mvarFields.get("XNUC").setValue(sValue);
	}



	public String ORIGCOMENT()
	{
                return (String)mvarFields.get("ORIGCOMENT").getValue(false);
	}

	public void ReSet_ORIGCOMENT(String sValue)
	{
		mvarFields.get("ORIGCOMENT").setValue(sValue);
	}



	public String DATAHORA()
	{
                return (String)mvarFields.get("DATAHORA").getValue(false);
	}

	public void ReSet_DATAHORA(String sValue)
	{
		mvarFields.get("DATAHORA").setValue(sValue);
	}



	public String COMENTARIO()
	{
                return (String)mvarFields.get("COMENTARIO").getValue(false);
	}

	public void ReSet_COMENTARIO(String sValue)
	{
		mvarFields.get("COMENTARIO").setValue(sValue);
	}



	public String NPRODIGITA()
	{
                return (String)mvarFields.get("NPRODIGITA").getValue(false);
	}

	public void ReSet_NPRODIGITA(String sValue)
	{
		mvarFields.get("NPRODIGITA").setValue(sValue);
	}



	public String NOMEDIGITA()
	{
                return (String)mvarFields.get("NOMEDIGITA").getValue(false);
	}

	public void ReSet_NOMEDIGITA(String sValue)
	{
		mvarFields.get("NOMEDIGITA").setValue(sValue);
	}



	public String NOME()
	{
                return (String)mvarFields.get("NOME").getValue(false);
	}

	public void ReSet_NOME(String sValue)
	{
		mvarFields.get("NOME").setValue(sValue);
	}



	public String INDANEXO()
	{
                return (String)mvarFields.get("INDANEXO").getValue(false);
	}

	public void ReSet_INDANEXO(String sValue)
	{
		mvarFields.get("INDANEXO").setValue(sValue);
	}



	public String NOMESERVIDOR()
	{
                return (String)mvarFields.get("NOMESERVIDOR").getValue(false);
	}

	public void ReSet_NOMESERVIDOR(String sValue)
	{
		mvarFields.get("NOMESERVIDOR").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sEXERCICIO ,  String  sVERSAO ,  String  sIDCOMENT ,  String  sXNUC ,  String  sORIGCOMENT ,  String  sDATAHORA ,  String  sCOMENTARIO ,  String  sNPRODIGITA ,  String  sNOMEDIGITA ,  String  sNOME ,  String  sINDANEXO ,  String  sNOMESERVIDOR)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("EXERCICIO").setValue(sEXERCICIO, true, 'I');
        mvarFields.get("VERSAO").setValue(sVERSAO, true, 'I');
        mvarFields.get("IDCOMENT").setValue(sIDCOMENT, true, 'I');
        mvarFields.get("XNUC").setValue(sXNUC, true, 'I');
        mvarFields.get("ORIGCOMENT").setValue(sORIGCOMENT, true, 'I');
        mvarFields.get("DATAHORA").setValue(sDATAHORA, true, 'I');
        mvarFields.get("COMENTARIO").setValue(sCOMENTARIO, true, 'I');
        mvarFields.get("NPRODIGITA").setValue(sNPRODIGITA, true, 'I');
        mvarFields.get("NOMEDIGITA").setValue(sNOMEDIGITA, true, 'I');
        mvarFields.get("NOME").setValue(sNOME, true, 'I');
        mvarFields.get("INDANEXO").setValue(sINDANEXO, true, 'I');
        mvarFields.get("NOMESERVIDOR").setValue(sNOMESERVIDOR, true, 'I');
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

