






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

public class RACV1191
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1191(SubFormatENum cSep)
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

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDALERTA_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 20; iCount++)
{
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDALERTA" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DATAOCORRENCIA" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CODIGO" + iCount, cMyType);
            cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCRICAO" + iCount, cMyType);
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



	public String IDALERTA_PAG()
	{
                return (String)mvarFields.get("IDALERTA_PAG").getValue(false);
	}

	public void ReSet_IDALERTA_PAG(String sValue)
	{
		mvarFields.get("IDALERTA_PAG").setValue(sValue);
	}



    public void Set_IDALERTA_PAG(String sValue)
    {
    	mvarFields.get("IDALERTA_PAG").setValue(sValue);
    }



    public String Get_D_IDALERTA(int iIndex)
    {
	return (String) mvarFields.get("D_IDALERTA" + iIndex).getValue(false);
    }
    
    public void Set_D_IDALERTA(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDALERTA" + iIndex).setValue(sValue);
    }



    public String Get_D_DATAOCORRENCIA(int iIndex)
    {
	return (String) mvarFields.get("D_DATAOCORRENCIA" + iIndex).getValue(false);
    }
    
    public void Set_D_DATAOCORRENCIA(String sValue, int iIndex)
    {
    	mvarFields.get("D_DATAOCORRENCIA" + iIndex).setValue(sValue);
    }



    public String Get_D_CODIGO(int iIndex)
    {
	return (String) mvarFields.get("D_CODIGO" + iIndex).getValue(false);
    }
    
    public void Set_D_CODIGO(String sValue, int iIndex)
    {
    	mvarFields.get("D_CODIGO" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCRICAO(int iIndex)
    {
	return (String) mvarFields.get("D_DESCRICAO" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCRICAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCRICAO" + iIndex).setValue(sValue);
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

	    sXML.append("<IDALERTA_PAG>" + IDALERTA_PAG() + "</IDALERTA_PAG>");

	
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
	    		sXML.append("<D_IDALERTA><![CDATA[" + (String)mvarFields.get("D_IDALERTA" + iCount).getValue(false) + "]]></D_IDALERTA>");

	    		sXML.append("<D_DATAOCORRENCIA><![CDATA[" + (String)mvarFields.get("D_DATAOCORRENCIA" + iCount).getValue(false) + "]]></D_DATAOCORRENCIA>");

	    		sXML.append("<D_CODIGO><![CDATA[" + (String)mvarFields.get("D_CODIGO" + iCount).getValue(false) + "]]></D_CODIGO>");

	    		sXML.append("<D_DESCRICAO><![CDATA[" + (String)mvarFields.get("D_DESCRICAO" + iCount).getValue(false) + "]]></D_DESCRICAO>");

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

