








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

public class RACV1491
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1491(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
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
        mvarFields.put("IDGR-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-DESC", cMyType);









        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPO_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 20; iCount++)
{
            cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_TIPO" + iCount, cMyType);
            cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_TIPODESC" + iCount, cMyType);
            cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
            cMyType.setWithSignal(true);
            mvarFields.put("D_VALOROIC" + iCount, cMyType);
            cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
            cMyType.setWithSignal(true);
            mvarFields.put("D_VALORBIM" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NCENTRISCO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
            cMyType.setWithSignal(true);
            mvarFields.put("D_QUOTA" + iCount, cMyType);
        }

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


    public void Set_CIF(String sValue)
    {
    	mvarFields.get("CIF").setValue(sValue);
    }
    
    public void Set_CIF_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CIF-S").setValue(sAux);
    	mvarFields.get("CIF-CAPLIC").setValue(sAplication);
    	mvarFields.get("CIF-MSG").setValue(sMessage);
		mvarFields.get("CIF-DESC").setValue(sErrorDescription);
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


    public void Set_IDGR(String sValue)
    {
    	mvarFields.get("IDGR").setValue(sValue);
    }
    
    public void Set_IDGR_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDGR-S").setValue(sAux);
    	mvarFields.get("IDGR-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDGR-MSG").setValue(sMessage);
		mvarFields.get("IDGR-DESC").setValue(sErrorDescription);
    }



	public String TIPO_PAG()
	{
                return (String)mvarFields.get("TIPO_PAG").getValue(false);
	}

	public void ReSet_TIPO_PAG(String sValue)
	{
		mvarFields.get("TIPO_PAG").setValue(sValue);
	}



    public void Set_TIPO_PAG(String sValue)
    {
    	mvarFields.get("TIPO_PAG").setValue(sValue);
    }



    public String Get_D_TIPO(int iIndex)
    {
	return (String) mvarFields.get("D_TIPO" + iIndex).getValue(false);
    }
    
    public void Set_D_TIPO(String sValue, int iIndex)
    {
    	mvarFields.get("D_TIPO" + iIndex).setValue(sValue);
    }



    public String Get_D_TIPODESC(int iIndex)
    {
	return (String) mvarFields.get("D_TIPODESC" + iIndex).getValue(false);
    }
    
    public void Set_D_TIPODESC(String sValue, int iIndex)
    {
    	mvarFields.get("D_TIPODESC" + iIndex).setValue(sValue);
    }



	public String D_VALOROIC_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_VALOROIC(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_VALOROIC" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_VALOROIC(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALOROIC" + iIndex).setValue(sValue);
    }



	public String D_VALORBIM_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_VALORBIM(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_VALORBIM" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_VALORBIM(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALORBIM" + iIndex).setValue(sValue);
    }



    public String Get_D_NCENTRISCO(int iIndex)
    {
	return (String) mvarFields.get("D_NCENTRISCO" + iIndex).getValue(false);
    }
    
    public void Set_D_NCENTRISCO(String sValue, int iIndex)
    {
    	mvarFields.get("D_NCENTRISCO" + iIndex).setValue(sValue);
    }



	public String D_QUOTA_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_QUOTA(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_QUOTA" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_QUOTA(String sValue, int iIndex)
    {
    	mvarFields.get("D_QUOTA" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 20;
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

	    if(CIF_ERROR().HasError())
	    {
	        cCol.add(CIF_ERROR());
	    }

	    if(IDGR_ERROR().HasError())
	    {
	        cCol.add(IDGR_ERROR());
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

	    sXML.append("<CIF>" + CIF() + "</CIF>");

	    sXML.append("<IDGR>" + IDGR() + "</IDGR>");

	    sXML.append("<TIPO_PAG>" + TIPO_PAG() + "</TIPO_PAG>");

	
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
	    		sXML.append("<D_TIPO><![CDATA[" + (String)mvarFields.get("D_TIPO" + iCount).getValue(false) + "]]></D_TIPO>");

	    		sXML.append("<D_TIPODESC><![CDATA[" + (String)mvarFields.get("D_TIPODESC" + iCount).getValue(false) + "]]></D_TIPODESC>");

	    		sXML.append("<D_VALOROIC>" + D_VALOROIC_Occurs((String)mvarFields.get("D_VALOROIC" + iCount).getValue(false)) + "</D_VALOROIC>");
	    		sXML.append("<D_VALORBIM>" + D_VALORBIM_Occurs((String)mvarFields.get("D_VALORBIM" + iCount).getValue(false)) + "</D_VALORBIM>");
	    		sXML.append("<D_NCENTRISCO><![CDATA[" + (String)mvarFields.get("D_NCENTRISCO" + iCount).getValue(false) + "]]></D_NCENTRISCO>");

	    		sXML.append("<D_QUOTA>" + D_QUOTA_Occurs((String)mvarFields.get("D_QUOTA" + iCount).getValue(false)) + "</D_QUOTA>");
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

