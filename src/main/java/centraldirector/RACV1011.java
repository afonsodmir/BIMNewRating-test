




















package centraldirector;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import enums.FormatENum;
import enums.SubFormatENum;
import enums.TypeENum;
import functions.CommonFunctions;
import functions.ErrorItem;
import functions.MyType;
import convert.Convert;
import stringutils.StringUtils;

public class RACV1011
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1011(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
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
        mvarFields.put("GPERFIL1", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL2", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL3", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL4", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL5", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL6", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL7", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL8", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL9", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL10", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL11", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL12", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL13", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL14", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL15", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL16", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL17", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL18", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL19", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GPERFIL20", cMyType);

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


    public void Set_XNUC(String sValue)
    {
    	mvarFields.get("XNUC").setValue(sValue);
    }
    
    public void Set_XNUC_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("XNUC-S").setValue(sAux);
    	mvarFields.get("XNUC-CAPLIC").setValue(sAplication);
    	mvarFields.get("XNUC-MSG").setValue(sMessage);
		mvarFields.get("XNUC-DESC").setValue(sErrorDescription);
    }



	public String GPERFIL1()
	{
                return (String)mvarFields.get("GPERFIL1").getValue(false);
	}

	public void ReSet_GPERFIL1(String sValue)
	{
		mvarFields.get("GPERFIL1").setValue(sValue);
	}



    public void Set_GPERFIL1(String sValue)
    {
    	mvarFields.get("GPERFIL1").setValue(sValue);
    }



	public String GPERFIL2()
	{
                return (String)mvarFields.get("GPERFIL2").getValue(false);
	}

	public void ReSet_GPERFIL2(String sValue)
	{
		mvarFields.get("GPERFIL2").setValue(sValue);
	}



    public void Set_GPERFIL2(String sValue)
    {
    	mvarFields.get("GPERFIL2").setValue(sValue);
    }



	public String GPERFIL3()
	{
                return (String)mvarFields.get("GPERFIL3").getValue(false);
	}

	public void ReSet_GPERFIL3(String sValue)
	{
		mvarFields.get("GPERFIL3").setValue(sValue);
	}



    public void Set_GPERFIL3(String sValue)
    {
    	mvarFields.get("GPERFIL3").setValue(sValue);
    }



	public String GPERFIL4()
	{
                return (String)mvarFields.get("GPERFIL4").getValue(false);
	}

	public void ReSet_GPERFIL4(String sValue)
	{
		mvarFields.get("GPERFIL4").setValue(sValue);
	}



    public void Set_GPERFIL4(String sValue)
    {
    	mvarFields.get("GPERFIL4").setValue(sValue);
    }



	public String GPERFIL5()
	{
                return (String)mvarFields.get("GPERFIL5").getValue(false);
	}

	public void ReSet_GPERFIL5(String sValue)
	{
		mvarFields.get("GPERFIL5").setValue(sValue);
	}



    public void Set_GPERFIL5(String sValue)
    {
    	mvarFields.get("GPERFIL5").setValue(sValue);
    }



	public String GPERFIL6()
	{
                return (String)mvarFields.get("GPERFIL6").getValue(false);
	}

	public void ReSet_GPERFIL6(String sValue)
	{
		mvarFields.get("GPERFIL6").setValue(sValue);
	}



    public void Set_GPERFIL6(String sValue)
    {
    	mvarFields.get("GPERFIL6").setValue(sValue);
    }



	public String GPERFIL7()
	{
                return (String)mvarFields.get("GPERFIL7").getValue(false);
	}

	public void ReSet_GPERFIL7(String sValue)
	{
		mvarFields.get("GPERFIL7").setValue(sValue);
	}



    public void Set_GPERFIL7(String sValue)
    {
    	mvarFields.get("GPERFIL7").setValue(sValue);
    }



	public String GPERFIL8()
	{
                return (String)mvarFields.get("GPERFIL8").getValue(false);
	}

	public void ReSet_GPERFIL8(String sValue)
	{
		mvarFields.get("GPERFIL8").setValue(sValue);
	}



    public void Set_GPERFIL8(String sValue)
    {
    	mvarFields.get("GPERFIL8").setValue(sValue);
    }



	public String GPERFIL9()
	{
                return (String)mvarFields.get("GPERFIL9").getValue(false);
	}

	public void ReSet_GPERFIL9(String sValue)
	{
		mvarFields.get("GPERFIL9").setValue(sValue);
	}



    public void Set_GPERFIL9(String sValue)
    {
    	mvarFields.get("GPERFIL9").setValue(sValue);
    }



	public String GPERFIL10()
	{
                return (String)mvarFields.get("GPERFIL10").getValue(false);
	}

	public void ReSet_GPERFIL10(String sValue)
	{
		mvarFields.get("GPERFIL10").setValue(sValue);
	}



    public void Set_GPERFIL10(String sValue)
    {
    	mvarFields.get("GPERFIL10").setValue(sValue);
    }



	public String GPERFIL11()
	{
                return (String)mvarFields.get("GPERFIL11").getValue(false);
	}

	public void ReSet_GPERFIL11(String sValue)
	{
		mvarFields.get("GPERFIL11").setValue(sValue);
	}



    public void Set_GPERFIL11(String sValue)
    {
    	mvarFields.get("GPERFIL11").setValue(sValue);
    }



	public String GPERFIL12()
	{
                return (String)mvarFields.get("GPERFIL12").getValue(false);
	}

	public void ReSet_GPERFIL12(String sValue)
	{
		mvarFields.get("GPERFIL12").setValue(sValue);
	}



    public void Set_GPERFIL12(String sValue)
    {
    	mvarFields.get("GPERFIL12").setValue(sValue);
    }



	public String GPERFIL13()
	{
                return (String)mvarFields.get("GPERFIL13").getValue(false);
	}

	public void ReSet_GPERFIL13(String sValue)
	{
		mvarFields.get("GPERFIL13").setValue(sValue);
	}



    public void Set_GPERFIL13(String sValue)
    {
    	mvarFields.get("GPERFIL13").setValue(sValue);
    }



	public String GPERFIL14()
	{
                return (String)mvarFields.get("GPERFIL14").getValue(false);
	}

	public void ReSet_GPERFIL14(String sValue)
	{
		mvarFields.get("GPERFIL14").setValue(sValue);
	}



    public void Set_GPERFIL14(String sValue)
    {
    	mvarFields.get("GPERFIL14").setValue(sValue);
    }



	public String GPERFIL15()
	{
                return (String)mvarFields.get("GPERFIL15").getValue(false);
	}

	public void ReSet_GPERFIL15(String sValue)
	{
		mvarFields.get("GPERFIL15").setValue(sValue);
	}



    public void Set_GPERFIL15(String sValue)
    {
    	mvarFields.get("GPERFIL15").setValue(sValue);
    }



	public String GPERFIL16()
	{
                return (String)mvarFields.get("GPERFIL16").getValue(false);
	}

	public void ReSet_GPERFIL16(String sValue)
	{
		mvarFields.get("GPERFIL16").setValue(sValue);
	}



    public void Set_GPERFIL16(String sValue)
    {
    	mvarFields.get("GPERFIL16").setValue(sValue);
    }



	public String GPERFIL17()
	{
                return (String)mvarFields.get("GPERFIL17").getValue(false);
	}

	public void ReSet_GPERFIL17(String sValue)
	{
		mvarFields.get("GPERFIL17").setValue(sValue);
	}



    public void Set_GPERFIL17(String sValue)
    {
    	mvarFields.get("GPERFIL17").setValue(sValue);
    }



	public String GPERFIL18()
	{
                return (String)mvarFields.get("GPERFIL18").getValue(false);
	}

	public void ReSet_GPERFIL18(String sValue)
	{
		mvarFields.get("GPERFIL18").setValue(sValue);
	}



    public void Set_GPERFIL18(String sValue)
    {
    	mvarFields.get("GPERFIL18").setValue(sValue);
    }



	public String GPERFIL19()
	{
                return (String)mvarFields.get("GPERFIL19").getValue(false);
	}

	public void ReSet_GPERFIL19(String sValue)
	{
		mvarFields.get("GPERFIL19").setValue(sValue);
	}



    public void Set_GPERFIL19(String sValue)
    {
    	mvarFields.get("GPERFIL19").setValue(sValue);
    }



	public String GPERFIL20()
	{
                return (String)mvarFields.get("GPERFIL20").getValue(false);
	}

	public void ReSet_GPERFIL20(String sValue)
	{
		mvarFields.get("GPERFIL20").setValue(sValue);
	}



    public void Set_GPERFIL20(String sValue)
    {
    	mvarFields.get("GPERFIL20").setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 1;
    }
    
    public boolean isErrors()
    {
    	return ReturnErrors().size() > 0;
    }
    
    public void FormatOutput(String sMessage)
    {
    	CommonFunctions cCommon = new CommonFunctions();
    	cCommon.FormatOutput(sMessage, mvarFields);
    }
    
    public ArrayList<Object> ReturnErrors()
    {
    	ArrayList<Object> cCol = new ArrayList<Object>();

	    if(XNUC_ERROR().HasError())
	    {
	        cCol.add(XNUC_ERROR());
	    }






















	    return cCol;
    }
    
    public void SetOccursFromXML(String sOccursXML)
    {
	    mvarOccursSet = true;
	    mvarOccursXML = sOccursXML;
    }
    
    public String getXML(int iOccurs, String sLanguage)
    {
    	StringBuilder sXML = new StringBuilder();
    	String sOut;

    	sXML.append("<TransactionData>");

	    sXML.append("<XNUC>" + XNUC() + "</XNUC>");

	    sXML.append("<GPERFIL1>" + GPERFIL1() + "</GPERFIL1>");

	    sXML.append("<GPERFIL2>" + GPERFIL2() + "</GPERFIL2>");

	    sXML.append("<GPERFIL3>" + GPERFIL3() + "</GPERFIL3>");

	    sXML.append("<GPERFIL4>" + GPERFIL4() + "</GPERFIL4>");

	    sXML.append("<GPERFIL5>" + GPERFIL5() + "</GPERFIL5>");

	    sXML.append("<GPERFIL6>" + GPERFIL6() + "</GPERFIL6>");

	    sXML.append("<GPERFIL7>" + GPERFIL7() + "</GPERFIL7>");

	    sXML.append("<GPERFIL8>" + GPERFIL8() + "</GPERFIL8>");

	    sXML.append("<GPERFIL9>" + GPERFIL9() + "</GPERFIL9>");

	    sXML.append("<GPERFIL10>" + GPERFIL10() + "</GPERFIL10>");

	    sXML.append("<GPERFIL11>" + GPERFIL11() + "</GPERFIL11>");

	    sXML.append("<GPERFIL12>" + GPERFIL12() + "</GPERFIL12>");

	    sXML.append("<GPERFIL13>" + GPERFIL13() + "</GPERFIL13>");

	    sXML.append("<GPERFIL14>" + GPERFIL14() + "</GPERFIL14>");

	    sXML.append("<GPERFIL15>" + GPERFIL15() + "</GPERFIL15>");

	    sXML.append("<GPERFIL16>" + GPERFIL16() + "</GPERFIL16>");

	    sXML.append("<GPERFIL17>" + GPERFIL17() + "</GPERFIL17>");

	    sXML.append("<GPERFIL18>" + GPERFIL18() + "</GPERFIL18>");

	    sXML.append("<GPERFIL19>" + GPERFIL19() + "</GPERFIL19>");

	    sXML.append("<GPERFIL20>" + GPERFIL20() + "</GPERFIL20>");

	
	    sXML.append(getXMLOccurs(iOccurs, sLanguage));
	
	    sXML.append("</TransactionData>");
	
	    sOut = sXML.toString();
	
	    sXML = null;
	
	    return sOut;
    }
    
    public String getXMLOccurs(int iOccurs, String sLanguage)
    {
    	StringBuilder sXML = new StringBuilder();
    	String sOut;
	    int iCount;

    	sXML.append("<DataItems>");

	    if(mvarOccursSet)
	    {
	        sXML.append(mvarOccursXML);
	    }
	    else
	    {
	    	for(iCount = 1; iCount <= iOccurs; iCount++)
	    	{
	    		sXML.append("<DataItem>");
	    		sXML.append("</DataItem>");
    		}
    	}
	
	    sXML.append("</DataItems>");
	
	    sOut = sXML.toString();
	
	    return sOut;
    }
    
    public String ReturnMessage()
    {
    	StringBuilder sMessage = new StringBuilder();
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

