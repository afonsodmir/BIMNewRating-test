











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

public class RACV1691
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1691(SubFormatENum cSep)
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













        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDCOMENT_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 30; iCount++)
{
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDCOMENT" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDANEXO" + iCount, cMyType);
            cMyType = new MyType(25, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ORIGCOMENT" + iCount, cMyType);
            cMyType = new MyType(60, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_COMENTARIO" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUC" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DATAHORA" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_COMCOMP_RD" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_UPDCOMENT_RD" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DELCOMENT_RD" + iCount, cMyType);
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



	public String IDGR()
	{
                return (String)mvarFields.get("IDGR").getValue(false);
	}

	public void ReSet_IDGR(String sValue)
	{
		mvarFields.get("IDGR").setValue(sValue);
	}



    public void Set_IDGR(String sValue)
    {
    	mvarFields.get("IDGR").setValue(sValue);
    }



	public String IDCOMENT_PAG()
	{
                return (String)mvarFields.get("IDCOMENT_PAG").getValue(false);
	}

	public void ReSet_IDCOMENT_PAG(String sValue)
	{
		mvarFields.get("IDCOMENT_PAG").setValue(sValue);
	}



    public void Set_IDCOMENT_PAG(String sValue)
    {
    	mvarFields.get("IDCOMENT_PAG").setValue(sValue);
    }



    public String Get_D_IDCOMENT(int iIndex)
    {
	return (String) mvarFields.get("D_IDCOMENT" + iIndex).getValue(false);
    }
    
    public void Set_D_IDCOMENT(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDCOMENT" + iIndex).setValue(sValue);
    }



    public String Get_D_INDANEXO(int iIndex)
    {
	return (String) mvarFields.get("D_INDANEXO" + iIndex).getValue(false);
    }
    
    public void Set_D_INDANEXO(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDANEXO" + iIndex).setValue(sValue);
    }



    public String Get_D_ORIGCOMENT(int iIndex)
    {
	return (String) mvarFields.get("D_ORIGCOMENT" + iIndex).getValue(false);
    }
    
    public void Set_D_ORIGCOMENT(String sValue, int iIndex)
    {
    	mvarFields.get("D_ORIGCOMENT" + iIndex).setValue(sValue);
    }



    public String Get_D_COMENTARIO(int iIndex)
    {
	return (String) mvarFields.get("D_COMENTARIO" + iIndex).getValue(false);
    }
    
    public void Set_D_COMENTARIO(String sValue, int iIndex)
    {
    	mvarFields.get("D_COMENTARIO" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUC(int iIndex)
    {
	return (String) mvarFields.get("D_XNUC" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUC(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUC" + iIndex).setValue(sValue);
    }



    public String Get_D_DATAHORA(int iIndex)
    {
	return (String) mvarFields.get("D_DATAHORA" + iIndex).getValue(false);
    }
    
    public void Set_D_DATAHORA(String sValue, int iIndex)
    {
    	mvarFields.get("D_DATAHORA" + iIndex).setValue(sValue);
    }



    public String Get_D_COMCOMP_RD(int iIndex)
    {
	return (String) mvarFields.get("D_COMCOMP_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_COMCOMP_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_COMCOMP_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_UPDCOMENT_RD(int iIndex)
    {
	return (String) mvarFields.get("D_UPDCOMENT_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_UPDCOMENT_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_UPDCOMENT_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_DELCOMENT_RD(int iIndex)
    {
	return (String) mvarFields.get("D_DELCOMENT_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_DELCOMENT_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_DELCOMENT_RD" + iIndex).setValue(sValue);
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

	    if(CIF_ERROR().HasError())
	    {
	        cCol.add(CIF_ERROR());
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

	    sXML.append("<IDCOMENT_PAG>" + IDCOMENT_PAG() + "</IDCOMENT_PAG>");

	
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
	    		sXML.append("<D_IDCOMENT><![CDATA[" + (String)mvarFields.get("D_IDCOMENT" + iCount).getValue(false) + "]]></D_IDCOMENT>");

	    		sXML.append("<D_INDANEXO><![CDATA[" + (String)mvarFields.get("D_INDANEXO" + iCount).getValue(false) + "]]></D_INDANEXO>");

	    		sXML.append("<D_ORIGCOMENT><![CDATA[" + (String)mvarFields.get("D_ORIGCOMENT" + iCount).getValue(false) + "]]></D_ORIGCOMENT>");

	    		sXML.append("<D_COMENTARIO><![CDATA[" + (String)mvarFields.get("D_COMENTARIO" + iCount).getValue(false) + "]]></D_COMENTARIO>");

	    		sXML.append("<D_XNUC><![CDATA[" + (String)mvarFields.get("D_XNUC" + iCount).getValue(false) + "]]></D_XNUC>");

	    		sXML.append("<D_DATAHORA><![CDATA[" + (String)mvarFields.get("D_DATAHORA" + iCount).getValue(false) + "]]></D_DATAHORA>");

	    		sXML.append("<D_COMCOMP_RD><![CDATA[" + (String)mvarFields.get("D_COMCOMP_RD" + iCount).getValue(false) + "]]></D_COMCOMP_RD>");

	    		sXML.append("<D_UPDCOMENT_RD><![CDATA[" + (String)mvarFields.get("D_UPDCOMENT_RD" + iCount).getValue(false) + "]]></D_UPDCOMENT_RD>");

	    		sXML.append("<D_DELCOMENT_RD><![CDATA[" + (String)mvarFields.get("D_DELCOMENT_RD" + iCount).getValue(false) + "]]></D_DELCOMENT_RD>");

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

