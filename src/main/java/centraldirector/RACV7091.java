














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

public class RACV7091
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV7091(SubFormatENum cSep)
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
        mvarFields.put("EXERCICIO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("EXERCICIO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO_PAG-DESC", cMyType);















        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 40; iCount++)
{
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_EXERCICIO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_EXERCICIO_RD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAOVIG" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VERSAOVIG_RD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAOCUR" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VERSAOCUR_RD" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_CAE" + iCount, cMyType);
            cMyType = new MyType(60, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_TEMPLATE" + iCount, cMyType);
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ESTADO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUC" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTULTALT" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CRIACAORVA" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CRIACAORVA_RD" + iCount, cMyType);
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


	public ErrorItem EXERCICIO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("EXERCICIO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("EXERCICIO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("EXERCICIO_PAG", (String) mvarFields.get("EXERCICIO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("EXERCICIO_PAG-MSG").getValue(false)), (String) mvarFields.get("EXERCICIO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String EXERCICIO_PAG()
	{
                return (String) mvarFields.get("EXERCICIO_PAG").getValue(false);
	}

	public void ReSet_EXERCICIO_PAG(String sValue)
	{
		mvarFields.get("EXERCICIO_PAG").setValue(sValue);
	}


    public void Set_EXERCICIO_PAG(String sValue)
    {
    	mvarFields.get("EXERCICIO_PAG").setValue(sValue);
    }
    
    public void Set_EXERCICIO_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("EXERCICIO_PAG-S").setValue(sAux);
    	mvarFields.get("EXERCICIO_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("EXERCICIO_PAG-MSG").setValue(sMessage);
		mvarFields.get("EXERCICIO_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_EXERCICIO(int iIndex)
    {
	return (String) mvarFields.get("D_EXERCICIO" + iIndex).getValue(false);
    }
    
    public void Set_D_EXERCICIO(String sValue, int iIndex)
    {
    	mvarFields.get("D_EXERCICIO" + iIndex).setValue(sValue);
    }



    public String Get_D_EXERCICIO_RD(int iIndex)
    {
	return (String) mvarFields.get("D_EXERCICIO_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_EXERCICIO_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_EXERCICIO_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAOVIG(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAOVIG" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAOVIG(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAOVIG" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAOVIG_RD(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAOVIG_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAOVIG_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAOVIG_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAOCUR(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAOCUR" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAOCUR(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAOCUR" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAOCUR_RD(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAOCUR_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAOCUR_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAOCUR_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_CAE(int iIndex)
    {
	return (String) mvarFields.get("D_CAE" + iIndex).getValue(false);
    }
    
    public void Set_D_CAE(String sValue, int iIndex)
    {
    	mvarFields.get("D_CAE" + iIndex).setValue(sValue);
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



    public String Get_D_XNUC(int iIndex)
    {
	return (String) mvarFields.get("D_XNUC" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUC(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUC" + iIndex).setValue(sValue);
    }



    public String Get_D_DTULTALT(int iIndex)
    {
	return (String) mvarFields.get("D_DTULTALT" + iIndex).getValue(false);
    }
    
    public void Set_D_DTULTALT(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTULTALT" + iIndex).setValue(sValue);
    }



    public String Get_D_CRIACAORVA(int iIndex)
    {
	return (String) mvarFields.get("D_CRIACAORVA" + iIndex).getValue(false);
    }
    
    public void Set_D_CRIACAORVA(String sValue, int iIndex)
    {
    	mvarFields.get("D_CRIACAORVA" + iIndex).setValue(sValue);
    }



    public String Get_D_CRIACAORVA_RD(int iIndex)
    {
	return (String) mvarFields.get("D_CRIACAORVA_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_CRIACAORVA_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_CRIACAORVA_RD" + iIndex).setValue(sValue);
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

	    if(EXERCICIO_PAG_ERROR().HasError())
	    {
	        cCol.add(EXERCICIO_PAG_ERROR());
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

	    sXML.append("<EXERCICIO_PAG>" + EXERCICIO_PAG() + "</EXERCICIO_PAG>");

	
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

	    		sXML.append("<D_EXERCICIO_RD><![CDATA[" + (String)mvarFields.get("D_EXERCICIO_RD" + iCount).getValue(false) + "]]></D_EXERCICIO_RD>");

	    		sXML.append("<D_VERSAOVIG><![CDATA[" + (String)mvarFields.get("D_VERSAOVIG" + iCount).getValue(false) + "]]></D_VERSAOVIG>");

	    		sXML.append("<D_VERSAOVIG_RD><![CDATA[" + (String)mvarFields.get("D_VERSAOVIG_RD" + iCount).getValue(false) + "]]></D_VERSAOVIG_RD>");

	    		sXML.append("<D_VERSAOCUR><![CDATA[" + (String)mvarFields.get("D_VERSAOCUR" + iCount).getValue(false) + "]]></D_VERSAOCUR>");

	    		sXML.append("<D_VERSAOCUR_RD><![CDATA[" + (String)mvarFields.get("D_VERSAOCUR_RD" + iCount).getValue(false) + "]]></D_VERSAOCUR_RD>");

	    		sXML.append("<D_CAE><![CDATA[" + (String)mvarFields.get("D_CAE" + iCount).getValue(false) + "]]></D_CAE>");

	    		sXML.append("<D_TEMPLATE><![CDATA[" + (String)mvarFields.get("D_TEMPLATE" + iCount).getValue(false) + "]]></D_TEMPLATE>");

	    		sXML.append("<D_ESTADO><![CDATA[" + (String)mvarFields.get("D_ESTADO" + iCount).getValue(false) + "]]></D_ESTADO>");

	    		sXML.append("<D_XNUC><![CDATA[" + (String)mvarFields.get("D_XNUC" + iCount).getValue(false) + "]]></D_XNUC>");

	    		sXML.append("<D_DTULTALT><![CDATA[" + (String)mvarFields.get("D_DTULTALT" + iCount).getValue(false) + "]]></D_DTULTALT>");

	    		sXML.append("<D_CRIACAORVA><![CDATA[" + (String)mvarFields.get("D_CRIACAORVA" + iCount).getValue(false) + "]]></D_CRIACAORVA>");

	    		sXML.append("<D_CRIACAORVA_RD><![CDATA[" + (String)mvarFields.get("D_CRIACAORVA_RD" + iCount).getValue(false) + "]]></D_CRIACAORVA_RD>");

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

