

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

public class RACV9031
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV9031(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
    	mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDPEDIDO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CUSERID-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDPEDIDO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CUSERID", cMyType);

    }


	public ErrorItem IDPEDIDO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDPEDIDO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDPEDIDO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDPEDIDO", (String) mvarFields.get("IDPEDIDO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDPEDIDO-MSG").getValue(false)), (String) mvarFields.get("IDPEDIDO-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDPEDIDO()
	{
                return (String) mvarFields.get("IDPEDIDO").getValue(false);
	}

	public void ReSet_IDPEDIDO(String sValue)
	{
		mvarFields.get("IDPEDIDO").setValue(sValue);
	}


    public void Set_IDPEDIDO(String sValue)
    {
    	mvarFields.get("IDPEDIDO").setValue(sValue);
    }
    
    public void Set_IDPEDIDO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDPEDIDO-S").setValue(sAux);
    	mvarFields.get("IDPEDIDO-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDPEDIDO-MSG").setValue(sMessage);
		mvarFields.get("IDPEDIDO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CUSERID_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CUSERID-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CUSERID-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CUSERID", (String) mvarFields.get("CUSERID-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CUSERID-MSG").getValue(false)), (String) mvarFields.get("CUSERID-DESC").getValue(false), "");

                return cError;
	}
	
	public String CUSERID()
	{
                return (String) mvarFields.get("CUSERID").getValue(false);
	}

	public void ReSet_CUSERID(String sValue)
	{
		mvarFields.get("CUSERID").setValue(sValue);
	}


    public void Set_CUSERID(String sValue)
    {
    	mvarFields.get("CUSERID").setValue(sValue);
    }
    
    public void Set_CUSERID_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CUSERID-S").setValue(sAux);
    	mvarFields.get("CUSERID-CAPLIC").setValue(sAplication);
    	mvarFields.get("CUSERID-MSG").setValue(sMessage);
		mvarFields.get("CUSERID-DESC").setValue(sErrorDescription);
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

	    if(IDPEDIDO_ERROR().HasError())
	    {
	        cCol.add(IDPEDIDO_ERROR());
	    }

	    if(CUSERID_ERROR().HasError())
	    {
	        cCol.add(CUSERID_ERROR());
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

	    sXML.append("<IDPEDIDO>" + IDPEDIDO() + "</IDPEDIDO>");

	    sXML.append("<CUSERID>" + CUSERID() + "</CUSERID>");

	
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

