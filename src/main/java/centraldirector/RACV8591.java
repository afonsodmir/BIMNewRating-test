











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

public class RACV8591
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV8591(SubFormatENum cSep)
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
        mvarFields.put("EXERCICIO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("EXERCICIO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-DESC", cMyType);











        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 40; iCount++)
{
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VERSAO_RD" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_TEMPLATE" + iCount, cMyType);
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ESTADO" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUCCRI" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTULTALT" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTAPROV" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUCAPROV" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTVALID" + iCount, cMyType);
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


	public ErrorItem EXERCICIO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("EXERCICIO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("EXERCICIO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("EXERCICIO", (String) mvarFields.get("EXERCICIO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("EXERCICIO-MSG").getValue(false)), (String) mvarFields.get("EXERCICIO-DESC").getValue(false), "");

                return cError;
	}
	
	public String EXERCICIO()
	{
                return (String) mvarFields.get("EXERCICIO").getValue(false);
	}

	public void ReSet_EXERCICIO(String sValue)
	{
		mvarFields.get("EXERCICIO").setValue(sValue);
	}


    public void Set_EXERCICIO(String sValue)
    {
    	mvarFields.get("EXERCICIO").setValue(sValue);
    }
    
    public void Set_EXERCICIO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("EXERCICIO-S").setValue(sAux);
    	mvarFields.get("EXERCICIO-CAPLIC").setValue(sAplication);
    	mvarFields.get("EXERCICIO-MSG").setValue(sMessage);
		mvarFields.get("EXERCICIO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem VERSAO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("VERSAO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("VERSAO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("VERSAO_PAG", (String) mvarFields.get("VERSAO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("VERSAO_PAG-MSG").getValue(false)), (String) mvarFields.get("VERSAO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String VERSAO_PAG()
	{
                return (String) mvarFields.get("VERSAO_PAG").getValue(false);
	}

	public void ReSet_VERSAO_PAG(String sValue)
	{
		mvarFields.get("VERSAO_PAG").setValue(sValue);
	}


    public void Set_VERSAO_PAG(String sValue)
    {
    	mvarFields.get("VERSAO_PAG").setValue(sValue);
    }
    
    public void Set_VERSAO_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("VERSAO_PAG-S").setValue(sAux);
    	mvarFields.get("VERSAO_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("VERSAO_PAG-MSG").setValue(sMessage);
		mvarFields.get("VERSAO_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_VERSAO(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAO" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAO" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAO_RD(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAO_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAO_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAO_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_TEMPLATE(int iIndex)
    {
	return (String) mvarFields.get("D_TEMPLATE" + iIndex).getValue(false);
    }
    
    public void Set_D_TEMPLATE(String sValue, int iIndex)
    {
    	mvarFields.get("D_TEMPLATE" + iIndex).setValue(sValue);
    }



    public String Get_D_ESTADO(int iIndex)
    {
	return (String) mvarFields.get("D_ESTADO" + iIndex).getValue(false);
    }
    
    public void Set_D_ESTADO(String sValue, int iIndex)
    {
    	mvarFields.get("D_ESTADO" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUCCRI(int iIndex)
    {
	return (String) mvarFields.get("D_XNUCCRI" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUCCRI(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUCCRI" + iIndex).setValue(sValue);
    }



    public String Get_D_DTULTALT(int iIndex)
    {
	return (String) mvarFields.get("D_DTULTALT" + iIndex).getValue(false);
    }
    
    public void Set_D_DTULTALT(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTULTALT" + iIndex).setValue(sValue);
    }



    public String Get_D_DTAPROV(int iIndex)
    {
	return (String) mvarFields.get("D_DTAPROV" + iIndex).getValue(false);
    }
    
    public void Set_D_DTAPROV(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTAPROV" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUCAPROV(int iIndex)
    {
	return (String) mvarFields.get("D_XNUCAPROV" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUCAPROV(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUCAPROV" + iIndex).setValue(sValue);
    }



    public String Get_D_DTVALID(int iIndex)
    {
	return (String) mvarFields.get("D_DTVALID" + iIndex).getValue(false);
    }
    
    public void Set_D_DTVALID(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTVALID" + iIndex).setValue(sValue);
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

	    if(EXERCICIO_ERROR().HasError())
	    {
	        cCol.add(EXERCICIO_ERROR());
	    }

	    if(VERSAO_PAG_ERROR().HasError())
	    {
	        cCol.add(VERSAO_PAG_ERROR());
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

	    sXML.append("<EXERCICIO>" + EXERCICIO() + "</EXERCICIO>");

	    sXML.append("<VERSAO_PAG>" + VERSAO_PAG() + "</VERSAO_PAG>");

	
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
	    		sXML.append("<D_VERSAO><![CDATA[" + (String)mvarFields.get("D_VERSAO" + iCount).getValue(false) + "]]></D_VERSAO>");

	    		sXML.append("<D_VERSAO_RD><![CDATA[" + (String)mvarFields.get("D_VERSAO_RD" + iCount).getValue(false) + "]]></D_VERSAO_RD>");

	    		sXML.append("<D_TEMPLATE><![CDATA[" + (String)mvarFields.get("D_TEMPLATE" + iCount).getValue(false) + "]]></D_TEMPLATE>");

	    		sXML.append("<D_ESTADO><![CDATA[" + (String)mvarFields.get("D_ESTADO" + iCount).getValue(false) + "]]></D_ESTADO>");

	    		sXML.append("<D_XNUCCRI><![CDATA[" + (String)mvarFields.get("D_XNUCCRI" + iCount).getValue(false) + "]]></D_XNUCCRI>");

	    		sXML.append("<D_DTULTALT><![CDATA[" + (String)mvarFields.get("D_DTULTALT" + iCount).getValue(false) + "]]></D_DTULTALT>");

	    		sXML.append("<D_DTAPROV><![CDATA[" + (String)mvarFields.get("D_DTAPROV" + iCount).getValue(false) + "]]></D_DTAPROV>");

	    		sXML.append("<D_XNUCAPROV><![CDATA[" + (String)mvarFields.get("D_XNUCAPROV" + iCount).getValue(false) + "]]></D_XNUCAPROV>");

	    		sXML.append("<D_DTVALID><![CDATA[" + (String)mvarFields.get("D_DTVALID" + iCount).getValue(false) + "]]></D_DTVALID>");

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

