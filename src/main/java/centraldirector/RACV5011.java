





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

public class RACV5011
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV5011(SubFormatENum cSep)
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
        mvarFields.put("ANO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ANO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ANO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ANO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("MES-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("MES-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("MES-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("MES-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOEMPRESA-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("PRIORIDADE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("INDPOPUP-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP-DESC", cMyType);


        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ANO", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("MES", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TIPOEMPRESA", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("PRIORIDADE", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("INDPOPUP", cMyType);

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


	public ErrorItem ANO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ANO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ANO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ANO", (String) mvarFields.get("ANO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ANO-MSG").getValue(false)), (String) mvarFields.get("ANO-DESC").getValue(false), "");

                return cError;
	}
	
	public String ANO()
	{
                return (String) mvarFields.get("ANO").getValue(false);
	}

	public void ReSet_ANO(String sValue)
	{
		mvarFields.get("ANO").setValue(sValue);
	}


    public void Set_ANO(String sValue)
    {
    	mvarFields.get("ANO").setValue(sValue);
    }
    
    public void Set_ANO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("ANO-S").setValue(sAux);
    	mvarFields.get("ANO-CAPLIC").setValue(sAplication);
    	mvarFields.get("ANO-MSG").setValue(sMessage);
		mvarFields.get("ANO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem MES_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("MES-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("MES-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("MES", (String) mvarFields.get("MES-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("MES-MSG").getValue(false)), (String) mvarFields.get("MES-DESC").getValue(false), "");

                return cError;
	}
	
	public String MES()
	{
                return (String) mvarFields.get("MES").getValue(false);
	}

	public void ReSet_MES(String sValue)
	{
		mvarFields.get("MES").setValue(sValue);
	}


    public void Set_MES(String sValue)
    {
    	mvarFields.get("MES").setValue(sValue);
    }
    
    public void Set_MES_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("MES-S").setValue(sAux);
    	mvarFields.get("MES-CAPLIC").setValue(sAplication);
    	mvarFields.get("MES-MSG").setValue(sMessage);
		mvarFields.get("MES-DESC").setValue(sErrorDescription);
    }


	public ErrorItem TIPOEMPRESA_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TIPOEMPRESA-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TIPOEMPRESA-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TIPOEMPRESA", (String) mvarFields.get("TIPOEMPRESA-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TIPOEMPRESA-MSG").getValue(false)), (String) mvarFields.get("TIPOEMPRESA-DESC").getValue(false), "");

                return cError;
	}
	
	public String TIPOEMPRESA()
	{
                return (String) mvarFields.get("TIPOEMPRESA").getValue(false);
	}

	public void ReSet_TIPOEMPRESA(String sValue)
	{
		mvarFields.get("TIPOEMPRESA").setValue(sValue);
	}


    public void Set_TIPOEMPRESA(String sValue)
    {
    	mvarFields.get("TIPOEMPRESA").setValue(sValue);
    }
    
    public void Set_TIPOEMPRESA_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("TIPOEMPRESA-S").setValue(sAux);
    	mvarFields.get("TIPOEMPRESA-CAPLIC").setValue(sAplication);
    	mvarFields.get("TIPOEMPRESA-MSG").setValue(sMessage);
		mvarFields.get("TIPOEMPRESA-DESC").setValue(sErrorDescription);
    }


	public ErrorItem PRIORIDADE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("PRIORIDADE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("PRIORIDADE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("PRIORIDADE", (String) mvarFields.get("PRIORIDADE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("PRIORIDADE-MSG").getValue(false)), (String) mvarFields.get("PRIORIDADE-DESC").getValue(false), "");

                return cError;
	}
	
	public String PRIORIDADE()
	{
                return (String) mvarFields.get("PRIORIDADE").getValue(false);
	}

	public void ReSet_PRIORIDADE(String sValue)
	{
		mvarFields.get("PRIORIDADE").setValue(sValue);
	}


    public void Set_PRIORIDADE(String sValue)
    {
    	mvarFields.get("PRIORIDADE").setValue(sValue);
    }
    
    public void Set_PRIORIDADE_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("PRIORIDADE-S").setValue(sAux);
    	mvarFields.get("PRIORIDADE-CAPLIC").setValue(sAplication);
    	mvarFields.get("PRIORIDADE-MSG").setValue(sMessage);
		mvarFields.get("PRIORIDADE-DESC").setValue(sErrorDescription);
    }


	public ErrorItem INDPOPUP_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("INDPOPUP-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("INDPOPUP-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("INDPOPUP", (String) mvarFields.get("INDPOPUP-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("INDPOPUP-MSG").getValue(false)), (String) mvarFields.get("INDPOPUP-DESC").getValue(false), "");

                return cError;
	}
	
	public String INDPOPUP()
	{
                return (String) mvarFields.get("INDPOPUP").getValue(false);
	}

	public void ReSet_INDPOPUP(String sValue)
	{
		mvarFields.get("INDPOPUP").setValue(sValue);
	}


    public void Set_INDPOPUP(String sValue)
    {
    	mvarFields.get("INDPOPUP").setValue(sValue);
    }
    
    public void Set_INDPOPUP_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("INDPOPUP-S").setValue(sAux);
    	mvarFields.get("INDPOPUP-CAPLIC").setValue(sAplication);
    	mvarFields.get("INDPOPUP-MSG").setValue(sMessage);
		mvarFields.get("INDPOPUP-DESC").setValue(sErrorDescription);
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

	    if(ANO_ERROR().HasError())
	    {
	        cCol.add(ANO_ERROR());
	    }

	    if(MES_ERROR().HasError())
	    {
	        cCol.add(MES_ERROR());
	    }

	    if(TIPOEMPRESA_ERROR().HasError())
	    {
	        cCol.add(TIPOEMPRESA_ERROR());
	    }

	    if(PRIORIDADE_ERROR().HasError())
	    {
	        cCol.add(PRIORIDADE_ERROR());
	    }

	    if(INDPOPUP_ERROR().HasError())
	    {
	        cCol.add(INDPOPUP_ERROR());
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

	    sXML.append("<ANO>" + ANO() + "</ANO>");

	    sXML.append("<MES>" + MES() + "</MES>");

	    sXML.append("<TIPOEMPRESA>" + TIPOEMPRESA() + "</TIPOEMPRESA>");

	    sXML.append("<PRIORIDADE>" + PRIORIDADE() + "</PRIORIDADE>");

	    sXML.append("<INDPOPUP>" + INDPOPUP() + "</INDPOPUP>");

	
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

