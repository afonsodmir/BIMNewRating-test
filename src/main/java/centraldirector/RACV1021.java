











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

public class RACV1021
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1021(SubFormatENum cSep)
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
        mvarFields.put("CSUBOPCAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO-DESC", cMyType);










        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC", cMyType);

        cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO", cMyType);

        cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CSUBOPCAO", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IACESSO", cMyType);

        cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CREDIRECT", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR01", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR02", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR03", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR04", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR05", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR06", cMyType);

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


    public void Set_CAPLIC(String sValue)
    {
    	mvarFields.get("CAPLIC").setValue(sValue);
    }
    
    public void Set_CAPLIC_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CAPLIC-S").setValue(sAux);
    	mvarFields.get("CAPLIC-CAPLIC").setValue(sAplication);
    	mvarFields.get("CAPLIC-MSG").setValue(sMessage);
		mvarFields.get("CAPLIC-DESC").setValue(sErrorDescription);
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


    public void Set_COPCAO(String sValue)
    {
    	mvarFields.get("COPCAO").setValue(sValue);
    }
    
    public void Set_COPCAO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("COPCAO-S").setValue(sAux);
    	mvarFields.get("COPCAO-CAPLIC").setValue(sAplication);
    	mvarFields.get("COPCAO-MSG").setValue(sMessage);
		mvarFields.get("COPCAO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CSUBOPCAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CSUBOPCAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CSUBOPCAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CSUBOPCAO", (String) mvarFields.get("CSUBOPCAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CSUBOPCAO-MSG").getValue(false)), (String) mvarFields.get("CSUBOPCAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String CSUBOPCAO()
	{
                return (String) mvarFields.get("CSUBOPCAO").getValue(false);
	}

	public void ReSet_CSUBOPCAO(String sValue)
	{
		mvarFields.get("CSUBOPCAO").setValue(sValue);
	}


    public void Set_CSUBOPCAO(String sValue)
    {
    	mvarFields.get("CSUBOPCAO").setValue(sValue);
    }
    
    public void Set_CSUBOPCAO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CSUBOPCAO-S").setValue(sAux);
    	mvarFields.get("CSUBOPCAO-CAPLIC").setValue(sAplication);
    	mvarFields.get("CSUBOPCAO-MSG").setValue(sMessage);
		mvarFields.get("CSUBOPCAO-DESC").setValue(sErrorDescription);
    }



	public String IACESSO()
	{
                return (String)mvarFields.get("IACESSO").getValue(false);
	}

	public void ReSet_IACESSO(String sValue)
	{
		mvarFields.get("IACESSO").setValue(sValue);
	}



    public void Set_IACESSO(String sValue)
    {
    	mvarFields.get("IACESSO").setValue(sValue);
    }



	public String CREDIRECT()
	{
                return (String)mvarFields.get("CREDIRECT").getValue(false);
	}

	public void ReSet_CREDIRECT(String sValue)
	{
		mvarFields.get("CREDIRECT").setValue(sValue);
	}



    public void Set_CREDIRECT(String sValue)
    {
    	mvarFields.get("CREDIRECT").setValue(sValue);
    }



	public String CHVREDIR01()
	{
                return (String)mvarFields.get("CHVREDIR01").getValue(false);
	}

	public void ReSet_CHVREDIR01(String sValue)
	{
		mvarFields.get("CHVREDIR01").setValue(sValue);
	}



    public void Set_CHVREDIR01(String sValue)
    {
    	mvarFields.get("CHVREDIR01").setValue(sValue);
    }



	public String CHVREDIR02()
	{
                return (String)mvarFields.get("CHVREDIR02").getValue(false);
	}

	public void ReSet_CHVREDIR02(String sValue)
	{
		mvarFields.get("CHVREDIR02").setValue(sValue);
	}



    public void Set_CHVREDIR02(String sValue)
    {
    	mvarFields.get("CHVREDIR02").setValue(sValue);
    }



	public String CHVREDIR03()
	{
                return (String)mvarFields.get("CHVREDIR03").getValue(false);
	}

	public void ReSet_CHVREDIR03(String sValue)
	{
		mvarFields.get("CHVREDIR03").setValue(sValue);
	}



    public void Set_CHVREDIR03(String sValue)
    {
    	mvarFields.get("CHVREDIR03").setValue(sValue);
    }



	public String CHVREDIR04()
	{
                return (String)mvarFields.get("CHVREDIR04").getValue(false);
	}

	public void ReSet_CHVREDIR04(String sValue)
	{
		mvarFields.get("CHVREDIR04").setValue(sValue);
	}



    public void Set_CHVREDIR04(String sValue)
    {
    	mvarFields.get("CHVREDIR04").setValue(sValue);
    }



	public String CHVREDIR05()
	{
                return (String)mvarFields.get("CHVREDIR05").getValue(false);
	}

	public void ReSet_CHVREDIR05(String sValue)
	{
		mvarFields.get("CHVREDIR05").setValue(sValue);
	}



    public void Set_CHVREDIR05(String sValue)
    {
    	mvarFields.get("CHVREDIR05").setValue(sValue);
    }



	public String CHVREDIR06()
	{
                return (String)mvarFields.get("CHVREDIR06").getValue(false);
	}

	public void ReSet_CHVREDIR06(String sValue)
	{
		mvarFields.get("CHVREDIR06").setValue(sValue);
	}



    public void Set_CHVREDIR06(String sValue)
    {
    	mvarFields.get("CHVREDIR06").setValue(sValue);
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

	    if(CAPLIC_ERROR().HasError())
	    {
	        cCol.add(CAPLIC_ERROR());
	    }

	    if(COPCAO_ERROR().HasError())
	    {
	        cCol.add(COPCAO_ERROR());
	    }

	    if(CSUBOPCAO_ERROR().HasError())
	    {
	        cCol.add(CSUBOPCAO_ERROR());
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

	    sXML.append("<CAPLIC>" + CAPLIC() + "</CAPLIC>");

	    sXML.append("<COPCAO>" + COPCAO() + "</COPCAO>");

	    sXML.append("<CSUBOPCAO>" + CSUBOPCAO() + "</CSUBOPCAO>");

	    sXML.append("<IACESSO>" + IACESSO() + "</IACESSO>");

	    sXML.append("<CREDIRECT>" + CREDIRECT() + "</CREDIRECT>");

	    sXML.append("<CHVREDIR01>" + CHVREDIR01() + "</CHVREDIR01>");

	    sXML.append("<CHVREDIR02>" + CHVREDIR02() + "</CHVREDIR02>");

	    sXML.append("<CHVREDIR03>" + CHVREDIR03() + "</CHVREDIR03>");

	    sXML.append("<CHVREDIR04>" + CHVREDIR04() + "</CHVREDIR04>");

	    sXML.append("<CHVREDIR05>" + CHVREDIR05() + "</CHVREDIR05>");

	    sXML.append("<CHVREDIR06>" + CHVREDIR06() + "</CHVREDIR06>");

	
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

