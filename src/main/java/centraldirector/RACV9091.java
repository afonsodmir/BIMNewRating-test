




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

public class RACV9091
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV9091(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
    	mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDMAPA_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDMAPA_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDMAPA_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDMAPA_PAG-DESC", cMyType);






        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDMAPA_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 30; iCount++)
{
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDMAPA" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCMAPA" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SOLICITMAPA_RD" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_RESULTMAPA_RD" + iCount, cMyType);
        }

    }


	public ErrorItem IDMAPA_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDMAPA_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDMAPA_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDMAPA_PAG", (String) mvarFields.get("IDMAPA_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDMAPA_PAG-MSG").getValue(false)), (String) mvarFields.get("IDMAPA_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDMAPA_PAG()
	{
                return (String) mvarFields.get("IDMAPA_PAG").getValue(false);
	}

	public void ReSet_IDMAPA_PAG(String sValue)
	{
		mvarFields.get("IDMAPA_PAG").setValue(sValue);
	}


    public void Set_IDMAPA_PAG(String sValue)
    {
    	mvarFields.get("IDMAPA_PAG").setValue(sValue);
    }
    
    public void Set_IDMAPA_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDMAPA_PAG-S").setValue(sAux);
    	mvarFields.get("IDMAPA_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDMAPA_PAG-MSG").setValue(sMessage);
		mvarFields.get("IDMAPA_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_IDMAPA(int iIndex)
    {
	return (String) mvarFields.get("D_IDMAPA" + iIndex).getValue(false);
    }
    
    public void Set_D_IDMAPA(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDMAPA" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCMAPA(int iIndex)
    {
	return (String) mvarFields.get("D_DESCMAPA" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCMAPA(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCMAPA" + iIndex).setValue(sValue);
    }



    public String Get_D_SOLICITMAPA_RD(int iIndex)
    {
	return (String) mvarFields.get("D_SOLICITMAPA_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_SOLICITMAPA_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_SOLICITMAPA_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_RESULTMAPA_RD(int iIndex)
    {
	return (String) mvarFields.get("D_RESULTMAPA_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_RESULTMAPA_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_RESULTMAPA_RD" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 30;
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

	    if(IDMAPA_PAG_ERROR().HasError())
	    {
	        cCol.add(IDMAPA_PAG_ERROR());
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

	    sXML.append("<IDMAPA_PAG>" + IDMAPA_PAG() + "</IDMAPA_PAG>");

	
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
	    		sXML.append("<D_IDMAPA><![CDATA[" + (String)mvarFields.get("D_IDMAPA" + iCount).getValue(false) + "]]></D_IDMAPA>");

	    		sXML.append("<D_DESCMAPA><![CDATA[" + (String)mvarFields.get("D_DESCMAPA" + iCount).getValue(false) + "]]></D_DESCMAPA>");

	    		sXML.append("<D_SOLICITMAPA_RD><![CDATA[" + (String)mvarFields.get("D_SOLICITMAPA_RD" + iCount).getValue(false) + "]]></D_SOLICITMAPA_RD>");

	    		sXML.append("<D_RESULTMAPA_RD><![CDATA[" + (String)mvarFields.get("D_RESULTMAPA_RD" + iCount).getValue(false) + "]]></D_RESULTMAPA_RD>");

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

