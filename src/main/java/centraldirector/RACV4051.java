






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

public class RACV4051
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV4051(SubFormatENum cSep)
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



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("SEQ-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEGMENTO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEGMENTO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("SEGMENTO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEGMENTO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SECTOR-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SECTOR-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("SECTOR-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SECTOR-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GRREVISTO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GRREVISTO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("GRREVISTO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GRREVISTO-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("SEQ", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEGMENTO", cMyType);

        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("CAE", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SECTOR", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GRREVISTO", cMyType);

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


	public ErrorItem SEQ_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("SEQ-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("SEQ-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("SEQ", (String) mvarFields.get("SEQ-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("SEQ-MSG").getValue(false)), (String) mvarFields.get("SEQ-DESC").getValue(false), "");

                return cError;
	}
	
	public String SEQ()
	{
                return (String) mvarFields.get("SEQ").getValue(false);
	}

	public void ReSet_SEQ(String sValue)
	{
		mvarFields.get("SEQ").setValue(sValue);
	}


    public void Set_SEQ(String sValue)
    {
    	mvarFields.get("SEQ").setValue(sValue);
    }
    
    public void Set_SEQ_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("SEQ-S").setValue(sAux);
    	mvarFields.get("SEQ-CAPLIC").setValue(sAplication);
    	mvarFields.get("SEQ-MSG").setValue(sMessage);
		mvarFields.get("SEQ-DESC").setValue(sErrorDescription);
    }


	public ErrorItem SEGMENTO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("SEGMENTO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("SEGMENTO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("SEGMENTO", (String) mvarFields.get("SEGMENTO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("SEGMENTO-MSG").getValue(false)), (String) mvarFields.get("SEGMENTO-DESC").getValue(false), "");

                return cError;
	}
	
	public String SEGMENTO()
	{
                return (String) mvarFields.get("SEGMENTO").getValue(false);
	}

	public void ReSet_SEGMENTO(String sValue)
	{
		mvarFields.get("SEGMENTO").setValue(sValue);
	}


    public void Set_SEGMENTO(String sValue)
    {
    	mvarFields.get("SEGMENTO").setValue(sValue);
    }
    
    public void Set_SEGMENTO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("SEGMENTO-S").setValue(sAux);
    	mvarFields.get("SEGMENTO-CAPLIC").setValue(sAplication);
    	mvarFields.get("SEGMENTO-MSG").setValue(sMessage);
		mvarFields.get("SEGMENTO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CAE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAE", (String) mvarFields.get("CAE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAE-MSG").getValue(false)), (String) mvarFields.get("CAE-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAE()
	{
                return (String) mvarFields.get("CAE").getValue(false);
	}

	public void ReSet_CAE(String sValue)
	{
		mvarFields.get("CAE").setValue(sValue);
	}


    public void Set_CAE(String sValue)
    {
    	mvarFields.get("CAE").setValue(sValue);
    }
    
    public void Set_CAE_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CAE-S").setValue(sAux);
    	mvarFields.get("CAE-CAPLIC").setValue(sAplication);
    	mvarFields.get("CAE-MSG").setValue(sMessage);
		mvarFields.get("CAE-DESC").setValue(sErrorDescription);
    }


	public ErrorItem SECTOR_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("SECTOR-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("SECTOR-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("SECTOR", (String) mvarFields.get("SECTOR-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("SECTOR-MSG").getValue(false)), (String) mvarFields.get("SECTOR-DESC").getValue(false), "");

                return cError;
	}
	
	public String SECTOR()
	{
                return (String) mvarFields.get("SECTOR").getValue(false);
	}

	public void ReSet_SECTOR(String sValue)
	{
		mvarFields.get("SECTOR").setValue(sValue);
	}


    public void Set_SECTOR(String sValue)
    {
    	mvarFields.get("SECTOR").setValue(sValue);
    }
    
    public void Set_SECTOR_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("SECTOR-S").setValue(sAux);
    	mvarFields.get("SECTOR-CAPLIC").setValue(sAplication);
    	mvarFields.get("SECTOR-MSG").setValue(sMessage);
		mvarFields.get("SECTOR-DESC").setValue(sErrorDescription);
    }


	public ErrorItem GRREVISTO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("GRREVISTO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("GRREVISTO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("GRREVISTO", (String) mvarFields.get("GRREVISTO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("GRREVISTO-MSG").getValue(false)), (String) mvarFields.get("GRREVISTO-DESC").getValue(false), "");

                return cError;
	}
	
	public String GRREVISTO()
	{
                return (String) mvarFields.get("GRREVISTO").getValue(false);
	}

	public void ReSet_GRREVISTO(String sValue)
	{
		mvarFields.get("GRREVISTO").setValue(sValue);
	}


    public void Set_GRREVISTO(String sValue)
    {
    	mvarFields.get("GRREVISTO").setValue(sValue);
    }
    
    public void Set_GRREVISTO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("GRREVISTO-S").setValue(sAux);
    	mvarFields.get("GRREVISTO-CAPLIC").setValue(sAplication);
    	mvarFields.get("GRREVISTO-MSG").setValue(sMessage);
		mvarFields.get("GRREVISTO-DESC").setValue(sErrorDescription);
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

	    if(CIF_ERROR().HasError())
	    {
	        cCol.add(CIF_ERROR());
	    }

	    if(IDGR_ERROR().HasError())
	    {
	        cCol.add(IDGR_ERROR());
	    }

	    if(SEQ_ERROR().HasError())
	    {
	        cCol.add(SEQ_ERROR());
	    }

	    if(SEGMENTO_ERROR().HasError())
	    {
	        cCol.add(SEGMENTO_ERROR());
	    }

	    if(CAE_ERROR().HasError())
	    {
	        cCol.add(CAE_ERROR());
	    }

	    if(SECTOR_ERROR().HasError())
	    {
	        cCol.add(SECTOR_ERROR());
	    }

	    if(GRREVISTO_ERROR().HasError())
	    {
	        cCol.add(GRREVISTO_ERROR());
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

	    sXML.append("<SEQ>" + SEQ() + "</SEQ>");

	    sXML.append("<SEGMENTO>" + SEGMENTO() + "</SEGMENTO>");

	    sXML.append("<CAE>" + CAE() + "</CAE>");

	    sXML.append("<SECTOR>" + SECTOR() + "</SECTOR>");

	    sXML.append("<GRREVISTO>" + GRREVISTO() + "</GRREVISTO>");

	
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

