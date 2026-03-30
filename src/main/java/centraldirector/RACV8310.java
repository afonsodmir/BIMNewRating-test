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

public class RACV8310
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV8310(SubFormatENum cSep)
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
        mvarFields.put("IDGR-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG", cMyType);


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


	public ErrorItem NCAMPO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("NCAMPO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("NCAMPO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("NCAMPO_PAG", (String) mvarFields.get("NCAMPO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("NCAMPO_PAG-MSG").getValue(false)), (String) mvarFields.get("NCAMPO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String NCAMPO_PAG()
	{
                return (String) mvarFields.get("NCAMPO_PAG").getValue(false);
	}

	public void ReSet_NCAMPO_PAG(String sValue)
	{
		mvarFields.get("NCAMPO_PAG").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sEXERCICIO ,  String  sVERSAO ,  String  sIDGR ,  String  sNCAMPO_PAG)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("EXERCICIO").setValue(sEXERCICIO, true, 'I');
        mvarFields.get("VERSAO").setValue(sVERSAO, true, 'I');
        mvarFields.get("IDGR").setValue(sIDGR, true, 'I');
        mvarFields.get("NCAMPO_PAG").setValue(sNCAMPO_PAG, true, 'I');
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

