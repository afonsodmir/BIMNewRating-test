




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

public class RACV1891
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1891(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
    	mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CODTABLE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAMPOF-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG-DESC", cMyType);




        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CODTABLE", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPOF", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAMPO_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 60; iCount++)
{
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CAMPO" + iCount, cMyType);
            cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCRITIVO" + iCount, cMyType);
        }

    }


	public ErrorItem CODTABLE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CODTABLE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CODTABLE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CODTABLE", (String) mvarFields.get("CODTABLE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CODTABLE-MSG").getValue(false)), (String) mvarFields.get("CODTABLE-DESC").getValue(false), "");

                return cError;
	}
	
	public String CODTABLE()
	{
                return (String) mvarFields.get("CODTABLE").getValue(false);
	}

	public void ReSet_CODTABLE(String sValue)
	{
		mvarFields.get("CODTABLE").setValue(sValue);
	}


    public void Set_CODTABLE(String sValue)
    {
    	mvarFields.get("CODTABLE").setValue(sValue);
    }
    
    public void Set_CODTABLE_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CODTABLE-S").setValue(sAux);
    	mvarFields.get("CODTABLE-CAPLIC").setValue(sAplication);
    	mvarFields.get("CODTABLE-MSG").setValue(sMessage);
		mvarFields.get("CODTABLE-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CAMPOF_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAMPOF-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAMPOF-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAMPOF", (String) mvarFields.get("CAMPOF-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAMPOF-MSG").getValue(false)), (String) mvarFields.get("CAMPOF-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAMPOF()
	{
                return (String) mvarFields.get("CAMPOF").getValue(false);
	}

	public void ReSet_CAMPOF(String sValue)
	{
		mvarFields.get("CAMPOF").setValue(sValue);
	}


    public void Set_CAMPOF(String sValue)
    {
    	mvarFields.get("CAMPOF").setValue(sValue);
    }
    
    public void Set_CAMPOF_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CAMPOF-S").setValue(sAux);
    	mvarFields.get("CAMPOF-CAPLIC").setValue(sAplication);
    	mvarFields.get("CAMPOF-MSG").setValue(sMessage);
		mvarFields.get("CAMPOF-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CAMPO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAMPO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAMPO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAMPO_PAG", (String) mvarFields.get("CAMPO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAMPO_PAG-MSG").getValue(false)), (String) mvarFields.get("CAMPO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAMPO_PAG()
	{
                return (String) mvarFields.get("CAMPO_PAG").getValue(false);
	}

	public void ReSet_CAMPO_PAG(String sValue)
	{
		mvarFields.get("CAMPO_PAG").setValue(sValue);
	}


    public void Set_CAMPO_PAG(String sValue)
    {
    	mvarFields.get("CAMPO_PAG").setValue(sValue);
    }
    
    public void Set_CAMPO_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CAMPO_PAG-S").setValue(sAux);
    	mvarFields.get("CAMPO_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("CAMPO_PAG-MSG").setValue(sMessage);
		mvarFields.get("CAMPO_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_CAMPO(int iIndex)
    {
	return (String) mvarFields.get("D_CAMPO" + iIndex).getValue(false);
    }
    
    public void Set_D_CAMPO(String sValue, int iIndex)
    {
    	mvarFields.get("D_CAMPO" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCRITIVO(int iIndex)
    {
	return (String) mvarFields.get("D_DESCRITIVO" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCRITIVO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCRITIVO" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 60;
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

	    if(CODTABLE_ERROR().HasError())
	    {
	        cCol.add(CODTABLE_ERROR());
	    }

	    if(CAMPOF_ERROR().HasError())
	    {
	        cCol.add(CAMPOF_ERROR());
	    }

	    if(CAMPO_PAG_ERROR().HasError())
	    {
	        cCol.add(CAMPO_PAG_ERROR());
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

	    sXML.append("<CODTABLE>" + CODTABLE() + "</CODTABLE>");

	    sXML.append("<CAMPOF>" + CAMPOF() + "</CAMPOF>");

	    sXML.append("<CAMPO_PAG>" + CAMPO_PAG() + "</CAMPO_PAG>");

	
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
	    		sXML.append("<D_CAMPO><![CDATA[" + (String)mvarFields.get("D_CAMPO" + iCount).getValue(false) + "]]></D_CAMPO>");

	    		sXML.append("<D_DESCRITIVO><![CDATA[" + (String)mvarFields.get("D_DESCRITIVO" + iCount).getValue(false) + "]]></D_DESCRITIVO>");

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

