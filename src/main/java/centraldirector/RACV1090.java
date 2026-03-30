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

public class RACV1090
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV1090(SubFormatENum cSep)
	{
		
		MyType cMyType;
		mvarFields = new LinkedHashMap<String, MyType>();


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
        mvarFields.put("XNUC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("XNUC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE1-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE2-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE3-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE4-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE5-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5-DESC", cMyType);


        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("COPCAO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5", cMyType);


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


	public ErrorItem CHAVE1_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE1-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE1-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE1", (String) mvarFields.get("CHAVE1-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE1-MSG").getValue(false)), (String) mvarFields.get("CHAVE1-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE1()
	{
                return (String) mvarFields.get("CHAVE1").getValue(false);
	}

	public void ReSet_CHAVE1(String sValue)
	{
		mvarFields.get("CHAVE1").setValue(sValue);
	}


	public ErrorItem CHAVE2_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE2-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE2-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE2", (String) mvarFields.get("CHAVE2-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE2-MSG").getValue(false)), (String) mvarFields.get("CHAVE2-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE2()
	{
                return (String) mvarFields.get("CHAVE2").getValue(false);
	}

	public void ReSet_CHAVE2(String sValue)
	{
		mvarFields.get("CHAVE2").setValue(sValue);
	}


	public ErrorItem CHAVE3_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE3-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE3-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE3", (String) mvarFields.get("CHAVE3-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE3-MSG").getValue(false)), (String) mvarFields.get("CHAVE3-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE3()
	{
                return (String) mvarFields.get("CHAVE3").getValue(false);
	}

	public void ReSet_CHAVE3(String sValue)
	{
		mvarFields.get("CHAVE3").setValue(sValue);
	}


	public ErrorItem CHAVE4_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE4-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE4-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE4", (String) mvarFields.get("CHAVE4-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE4-MSG").getValue(false)), (String) mvarFields.get("CHAVE4-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE4()
	{
                return (String) mvarFields.get("CHAVE4").getValue(false);
	}

	public void ReSet_CHAVE4(String sValue)
	{
		mvarFields.get("CHAVE4").setValue(sValue);
	}


	public ErrorItem CHAVE5_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE5-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE5-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE5", (String) mvarFields.get("CHAVE5-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE5-MSG").getValue(false)), (String) mvarFields.get("CHAVE5-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE5()
	{
                return (String) mvarFields.get("CHAVE5").getValue(false);
	}

	public void ReSet_CHAVE5(String sValue)
	{
		mvarFields.get("CHAVE5").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCAPLIC ,  String  sCOPCAO ,  String  sXNUC ,  String  sCHAVE1 ,  String  sCHAVE2 ,  String  sCHAVE3 ,  String  sCHAVE4 ,  String  sCHAVE5)

	{
        mvarFields.get("CAPLIC").setValue(sCAPLIC, true, 'I');
        mvarFields.get("COPCAO").setValue(sCOPCAO, true, 'I');
        mvarFields.get("XNUC").setValue(sXNUC, true, 'I');
        mvarFields.get("CHAVE1").setValue(sCHAVE1, true, 'I');
        mvarFields.get("CHAVE2").setValue(sCHAVE2, true, 'I');
        mvarFields.get("CHAVE3").setValue(sCHAVE3, true, 'I');
        mvarFields.get("CHAVE4").setValue(sCHAVE4, true, 'I');
        mvarFields.get("CHAVE5").setValue(sCHAVE5, true, 'I');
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

