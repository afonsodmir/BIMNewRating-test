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

public class RACV1010
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV1010(SubFormatENum cSep)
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






















        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD1", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD2", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD3", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD4", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD5", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD6", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD7", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD8", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD9", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD10", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD11", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD12", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD13", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD14", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD15", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD16", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD17", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD18", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD19", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFILAD20", cMyType);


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



	public String GPERFILAD1()
	{
                return (String)mvarFields.get("GPERFILAD1").getValue(false);
	}

	public void ReSet_GPERFILAD1(String sValue)
	{
		mvarFields.get("GPERFILAD1").setValue(sValue);
	}



	public String GPERFILAD2()
	{
                return (String)mvarFields.get("GPERFILAD2").getValue(false);
	}

	public void ReSet_GPERFILAD2(String sValue)
	{
		mvarFields.get("GPERFILAD2").setValue(sValue);
	}



	public String GPERFILAD3()
	{
                return (String)mvarFields.get("GPERFILAD3").getValue(false);
	}

	public void ReSet_GPERFILAD3(String sValue)
	{
		mvarFields.get("GPERFILAD3").setValue(sValue);
	}



	public String GPERFILAD4()
	{
                return (String)mvarFields.get("GPERFILAD4").getValue(false);
	}

	public void ReSet_GPERFILAD4(String sValue)
	{
		mvarFields.get("GPERFILAD4").setValue(sValue);
	}



	public String GPERFILAD5()
	{
                return (String)mvarFields.get("GPERFILAD5").getValue(false);
	}

	public void ReSet_GPERFILAD5(String sValue)
	{
		mvarFields.get("GPERFILAD5").setValue(sValue);
	}



	public String GPERFILAD6()
	{
                return (String)mvarFields.get("GPERFILAD6").getValue(false);
	}

	public void ReSet_GPERFILAD6(String sValue)
	{
		mvarFields.get("GPERFILAD6").setValue(sValue);
	}



	public String GPERFILAD7()
	{
                return (String)mvarFields.get("GPERFILAD7").getValue(false);
	}

	public void ReSet_GPERFILAD7(String sValue)
	{
		mvarFields.get("GPERFILAD7").setValue(sValue);
	}



	public String GPERFILAD8()
	{
                return (String)mvarFields.get("GPERFILAD8").getValue(false);
	}

	public void ReSet_GPERFILAD8(String sValue)
	{
		mvarFields.get("GPERFILAD8").setValue(sValue);
	}



	public String GPERFILAD9()
	{
                return (String)mvarFields.get("GPERFILAD9").getValue(false);
	}

	public void ReSet_GPERFILAD9(String sValue)
	{
		mvarFields.get("GPERFILAD9").setValue(sValue);
	}



	public String GPERFILAD10()
	{
                return (String)mvarFields.get("GPERFILAD10").getValue(false);
	}

	public void ReSet_GPERFILAD10(String sValue)
	{
		mvarFields.get("GPERFILAD10").setValue(sValue);
	}



	public String GPERFILAD11()
	{
                return (String)mvarFields.get("GPERFILAD11").getValue(false);
	}

	public void ReSet_GPERFILAD11(String sValue)
	{
		mvarFields.get("GPERFILAD11").setValue(sValue);
	}



	public String GPERFILAD12()
	{
                return (String)mvarFields.get("GPERFILAD12").getValue(false);
	}

	public void ReSet_GPERFILAD12(String sValue)
	{
		mvarFields.get("GPERFILAD12").setValue(sValue);
	}



	public String GPERFILAD13()
	{
                return (String)mvarFields.get("GPERFILAD13").getValue(false);
	}

	public void ReSet_GPERFILAD13(String sValue)
	{
		mvarFields.get("GPERFILAD13").setValue(sValue);
	}



	public String GPERFILAD14()
	{
                return (String)mvarFields.get("GPERFILAD14").getValue(false);
	}

	public void ReSet_GPERFILAD14(String sValue)
	{
		mvarFields.get("GPERFILAD14").setValue(sValue);
	}



	public String GPERFILAD15()
	{
                return (String)mvarFields.get("GPERFILAD15").getValue(false);
	}

	public void ReSet_GPERFILAD15(String sValue)
	{
		mvarFields.get("GPERFILAD15").setValue(sValue);
	}



	public String GPERFILAD16()
	{
                return (String)mvarFields.get("GPERFILAD16").getValue(false);
	}

	public void ReSet_GPERFILAD16(String sValue)
	{
		mvarFields.get("GPERFILAD16").setValue(sValue);
	}



	public String GPERFILAD17()
	{
                return (String)mvarFields.get("GPERFILAD17").getValue(false);
	}

	public void ReSet_GPERFILAD17(String sValue)
	{
		mvarFields.get("GPERFILAD17").setValue(sValue);
	}



	public String GPERFILAD18()
	{
                return (String)mvarFields.get("GPERFILAD18").getValue(false);
	}

	public void ReSet_GPERFILAD18(String sValue)
	{
		mvarFields.get("GPERFILAD18").setValue(sValue);
	}



	public String GPERFILAD19()
	{
                return (String)mvarFields.get("GPERFILAD19").getValue(false);
	}

	public void ReSet_GPERFILAD19(String sValue)
	{
		mvarFields.get("GPERFILAD19").setValue(sValue);
	}



	public String GPERFILAD20()
	{
                return (String)mvarFields.get("GPERFILAD20").getValue(false);
	}

	public void ReSet_GPERFILAD20(String sValue)
	{
		mvarFields.get("GPERFILAD20").setValue(sValue);
	}



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sXNUC ,  String  sGPERFILAD1 ,  String  sGPERFILAD2 ,  String  sGPERFILAD3 ,  String  sGPERFILAD4 ,  String  sGPERFILAD5 ,  String  sGPERFILAD6 ,  String  sGPERFILAD7 ,  String  sGPERFILAD8 ,  String  sGPERFILAD9 ,  String  sGPERFILAD10 ,  String  sGPERFILAD11 ,  String  sGPERFILAD12 ,  String  sGPERFILAD13 ,  String  sGPERFILAD14 ,  String  sGPERFILAD15 ,  String  sGPERFILAD16 ,  String  sGPERFILAD17 ,  String  sGPERFILAD18 ,  String  sGPERFILAD19 ,  String  sGPERFILAD20)

	{
        mvarFields.get("XNUC").setValue(sXNUC, true, 'I');
        mvarFields.get("GPERFILAD1").setValue(sGPERFILAD1, true, 'I');
        mvarFields.get("GPERFILAD2").setValue(sGPERFILAD2, true, 'I');
        mvarFields.get("GPERFILAD3").setValue(sGPERFILAD3, true, 'I');
        mvarFields.get("GPERFILAD4").setValue(sGPERFILAD4, true, 'I');
        mvarFields.get("GPERFILAD5").setValue(sGPERFILAD5, true, 'I');
        mvarFields.get("GPERFILAD6").setValue(sGPERFILAD6, true, 'I');
        mvarFields.get("GPERFILAD7").setValue(sGPERFILAD7, true, 'I');
        mvarFields.get("GPERFILAD8").setValue(sGPERFILAD8, true, 'I');
        mvarFields.get("GPERFILAD9").setValue(sGPERFILAD9, true, 'I');
        mvarFields.get("GPERFILAD10").setValue(sGPERFILAD10, true, 'I');
        mvarFields.get("GPERFILAD11").setValue(sGPERFILAD11, true, 'I');
        mvarFields.get("GPERFILAD12").setValue(sGPERFILAD12, true, 'I');
        mvarFields.get("GPERFILAD13").setValue(sGPERFILAD13, true, 'I');
        mvarFields.get("GPERFILAD14").setValue(sGPERFILAD14, true, 'I');
        mvarFields.get("GPERFILAD15").setValue(sGPERFILAD15, true, 'I');
        mvarFields.get("GPERFILAD16").setValue(sGPERFILAD16, true, 'I');
        mvarFields.get("GPERFILAD17").setValue(sGPERFILAD17, true, 'I');
        mvarFields.get("GPERFILAD18").setValue(sGPERFILAD18, true, 'I');
        mvarFields.get("GPERFILAD19").setValue(sGPERFILAD19, true, 'I');
        mvarFields.get("GPERFILAD20").setValue(sGPERFILAD20, true, 'I');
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

