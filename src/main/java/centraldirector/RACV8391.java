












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

public class RACV8391
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV8391(SubFormatENum cSep)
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
        mvarFields.put("DTALTMIN-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTALTMIN-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTALTMAX-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-DESC", cMyType);











        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 40; iCount++)
{
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_EXERCICIO" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VERSAO" + iCount, cMyType);
            cMyType = new MyType(35, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_MODELO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDGR" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_GR" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GR_RD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_PD" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUCSIM" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTSIMULACAO" + iCount, cMyType);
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


	public ErrorItem DTALTMIN_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTALTMIN-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTALTMIN-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTALTMIN", (String) mvarFields.get("DTALTMIN-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTALTMIN-MSG").getValue(false)), (String) mvarFields.get("DTALTMIN-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTALTMIN()
	{
                return (String) mvarFields.get("DTALTMIN").getValue(false);
	}

	public void ReSet_DTALTMIN(String sValue)
	{
		mvarFields.get("DTALTMIN").setValue(sValue);
	}


    public void Set_DTALTMIN(String sValue)
    {
    	mvarFields.get("DTALTMIN").setValue(sValue);
    }
    
    public void Set_DTALTMIN_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTALTMIN-S").setValue(sAux);
    	mvarFields.get("DTALTMIN-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTALTMIN-MSG").setValue(sMessage);
		mvarFields.get("DTALTMIN-DESC").setValue(sErrorDescription);
    }


	public ErrorItem DTALTMAX_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTALTMAX-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTALTMAX-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTALTMAX", (String) mvarFields.get("DTALTMAX-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTALTMAX-MSG").getValue(false)), (String) mvarFields.get("DTALTMAX-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTALTMAX()
	{
                return (String) mvarFields.get("DTALTMAX").getValue(false);
	}

	public void ReSet_DTALTMAX(String sValue)
	{
		mvarFields.get("DTALTMAX").setValue(sValue);
	}


    public void Set_DTALTMAX(String sValue)
    {
    	mvarFields.get("DTALTMAX").setValue(sValue);
    }
    
    public void Set_DTALTMAX_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTALTMAX-S").setValue(sAux);
    	mvarFields.get("DTALTMAX-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTALTMAX-MSG").setValue(sMessage);
		mvarFields.get("DTALTMAX-DESC").setValue(sErrorDescription);
    }


	public ErrorItem IDGR_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDGR_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDGR_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDGR_PAG", (String) mvarFields.get("IDGR_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDGR_PAG-MSG").getValue(false)), (String) mvarFields.get("IDGR_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDGR_PAG()
	{
                return (String) mvarFields.get("IDGR_PAG").getValue(false);
	}

	public void ReSet_IDGR_PAG(String sValue)
	{
		mvarFields.get("IDGR_PAG").setValue(sValue);
	}


    public void Set_IDGR_PAG(String sValue)
    {
    	mvarFields.get("IDGR_PAG").setValue(sValue);
    }
    
    public void Set_IDGR_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDGR_PAG-S").setValue(sAux);
    	mvarFields.get("IDGR_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDGR_PAG-MSG").setValue(sMessage);
		mvarFields.get("IDGR_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_EXERCICIO(int iIndex)
    {
	return (String) mvarFields.get("D_EXERCICIO" + iIndex).getValue(false);
    }
    
    public void Set_D_EXERCICIO(String sValue, int iIndex)
    {
    	mvarFields.get("D_EXERCICIO" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAO(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAO" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAO" + iIndex).setValue(sValue);
    }



    public String Get_D_MODELO(int iIndex)
    {
	return (String) mvarFields.get("D_MODELO" + iIndex).getValue(false);
    }
    
    public void Set_D_MODELO(String sValue, int iIndex)
    {
    	mvarFields.get("D_MODELO" + iIndex).setValue(sValue);
    }



    public String Get_D_IDGR(int iIndex)
    {
	return (String) mvarFields.get("D_IDGR" + iIndex).getValue(false);
    }
    
    public void Set_D_IDGR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDGR" + iIndex).setValue(sValue);
    }



    public String Get_D_GR(int iIndex)
    {
	return (String) mvarFields.get("D_GR" + iIndex).getValue(false);
    }
    
    public void Set_D_GR(String sValue, int iIndex)
    {
    	mvarFields.get("D_GR" + iIndex).setValue(sValue);
    }



    public String Get_D_GR_RD(int iIndex)
    {
	return (String) mvarFields.get("D_GR_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_GR_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_GR_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_PD(int iIndex)
    {
	return (String) mvarFields.get("D_PD" + iIndex).getValue(false);
    }
    
    public void Set_D_PD(String sValue, int iIndex)
    {
    	mvarFields.get("D_PD" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUCSIM(int iIndex)
    {
	return (String) mvarFields.get("D_XNUCSIM" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUCSIM(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUCSIM" + iIndex).setValue(sValue);
    }



    public String Get_D_DTSIMULACAO(int iIndex)
    {
	return (String) mvarFields.get("D_DTSIMULACAO" + iIndex).getValue(false);
    }
    
    public void Set_D_DTSIMULACAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTSIMULACAO" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 40;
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

	    if(DTALTMIN_ERROR().HasError())
	    {
	        cCol.add(DTALTMIN_ERROR());
	    }

	    if(DTALTMAX_ERROR().HasError())
	    {
	        cCol.add(DTALTMAX_ERROR());
	    }

	    if(IDGR_PAG_ERROR().HasError())
	    {
	        cCol.add(IDGR_PAG_ERROR());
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

	    sXML.append("<DTALTMIN>" + DTALTMIN() + "</DTALTMIN>");

	    sXML.append("<DTALTMAX>" + DTALTMAX() + "</DTALTMAX>");

	    sXML.append("<IDGR_PAG>" + IDGR_PAG() + "</IDGR_PAG>");

	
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
	    		sXML.append("<D_EXERCICIO><![CDATA[" + (String)mvarFields.get("D_EXERCICIO" + iCount).getValue(false) + "]]></D_EXERCICIO>");

	    		sXML.append("<D_VERSAO><![CDATA[" + (String)mvarFields.get("D_VERSAO" + iCount).getValue(false) + "]]></D_VERSAO>");

	    		sXML.append("<D_MODELO><![CDATA[" + (String)mvarFields.get("D_MODELO" + iCount).getValue(false) + "]]></D_MODELO>");

	    		sXML.append("<D_IDGR><![CDATA[" + (String)mvarFields.get("D_IDGR" + iCount).getValue(false) + "]]></D_IDGR>");

	    		sXML.append("<D_GR><![CDATA[" + (String)mvarFields.get("D_GR" + iCount).getValue(false) + "]]></D_GR>");

	    		sXML.append("<D_GR_RD><![CDATA[" + (String)mvarFields.get("D_GR_RD" + iCount).getValue(false) + "]]></D_GR_RD>");

	    		sXML.append("<D_PD><![CDATA[" + (String)mvarFields.get("D_PD" + iCount).getValue(false) + "]]></D_PD>");

	    		sXML.append("<D_XNUCSIM><![CDATA[" + (String)mvarFields.get("D_XNUCSIM" + iCount).getValue(false) + "]]></D_XNUCSIM>");

	    		sXML.append("<D_DTSIMULACAO><![CDATA[" + (String)mvarFields.get("D_DTSIMULACAO" + iCount).getValue(false) + "]]></D_DTSIMULACAO>");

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

