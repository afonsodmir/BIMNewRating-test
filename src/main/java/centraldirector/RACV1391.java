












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

public class RACV1391
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1391(SubFormatENum cSep)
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

        cMyType = new MyType(72, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDOPERACOES_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 20; iCount++)
{
            cMyType = new MyType(72, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IDOPERACOES" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_PRODUTO" + iCount, cMyType);
            cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCPROD" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_OPERACAO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_MOEDA" + iCount, cMyType);
            cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
            cMyType.setWithSignal(true);
            mvarFields.put("D_VALORINICIAL" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DATAINICIO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DATAFIM" + iCount, cMyType);
            cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
            cMyType.setWithSignal(true);
            mvarFields.put("D_SALDO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
            cMyType.setWithSignal(true);
            mvarFields.put("D_TAXA" + iCount, cMyType);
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



	public String IDOPERACOES_PAG()
	{
                return (String)mvarFields.get("IDOPERACOES_PAG").getValue(false);
	}

	public void ReSet_IDOPERACOES_PAG(String sValue)
	{
		mvarFields.get("IDOPERACOES_PAG").setValue(sValue);
	}



    public void Set_IDOPERACOES_PAG(String sValue)
    {
    	mvarFields.get("IDOPERACOES_PAG").setValue(sValue);
    }



    public String Get_D_IDOPERACOES(int iIndex)
    {
	return (String) mvarFields.get("D_IDOPERACOES" + iIndex).getValue(false);
    }
    
    public void Set_D_IDOPERACOES(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDOPERACOES" + iIndex).setValue(sValue);
    }



    public String Get_D_PRODUTO(int iIndex)
    {
	return (String) mvarFields.get("D_PRODUTO" + iIndex).getValue(false);
    }
    
    public void Set_D_PRODUTO(String sValue, int iIndex)
    {
    	mvarFields.get("D_PRODUTO" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCPROD(int iIndex)
    {
	return (String) mvarFields.get("D_DESCPROD" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCPROD(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCPROD" + iIndex).setValue(sValue);
    }



    public String Get_D_OPERACAO(int iIndex)
    {
	return (String) mvarFields.get("D_OPERACAO" + iIndex).getValue(false);
    }
    
    public void Set_D_OPERACAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_OPERACAO" + iIndex).setValue(sValue);
    }



    public String Get_D_MOEDA(int iIndex)
    {
	return (String) mvarFields.get("D_MOEDA" + iIndex).getValue(false);
    }
    
    public void Set_D_MOEDA(String sValue, int iIndex)
    {
    	mvarFields.get("D_MOEDA" + iIndex).setValue(sValue);
    }



	public String D_VALORINICIAL_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_VALORINICIAL(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_VALORINICIAL" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_VALORINICIAL(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALORINICIAL" + iIndex).setValue(sValue);
    }



    public String Get_D_DATAINICIO(int iIndex)
    {
	return (String) mvarFields.get("D_DATAINICIO" + iIndex).getValue(false);
    }
    
    public void Set_D_DATAINICIO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DATAINICIO" + iIndex).setValue(sValue);
    }



    public String Get_D_DATAFIM(int iIndex)
    {
	return (String) mvarFields.get("D_DATAFIM" + iIndex).getValue(false);
    }
    
    public void Set_D_DATAFIM(String sValue, int iIndex)
    {
    	mvarFields.get("D_DATAFIM" + iIndex).setValue(sValue);
    }



	public String D_SALDO_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_SALDO(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_SALDO" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_SALDO(String sValue, int iIndex)
    {
    	mvarFields.get("D_SALDO" + iIndex).setValue(sValue);
    }



	public String D_TAXA_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_TAXA(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_TAXA" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_TAXA(String sValue, int iIndex)
    {
    	mvarFields.get("D_TAXA" + iIndex).setValue(sValue);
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

	    sXML.append("<IDOPERACOES_PAG>" + IDOPERACOES_PAG() + "</IDOPERACOES_PAG>");

	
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
	    		sXML.append("<D_IDOPERACOES><![CDATA[" + (String)mvarFields.get("D_IDOPERACOES" + iCount).getValue(false) + "]]></D_IDOPERACOES>");

	    		sXML.append("<D_PRODUTO><![CDATA[" + (String)mvarFields.get("D_PRODUTO" + iCount).getValue(false) + "]]></D_PRODUTO>");

	    		sXML.append("<D_DESCPROD><![CDATA[" + (String)mvarFields.get("D_DESCPROD" + iCount).getValue(false) + "]]></D_DESCPROD>");

	    		sXML.append("<D_OPERACAO><![CDATA[" + (String)mvarFields.get("D_OPERACAO" + iCount).getValue(false) + "]]></D_OPERACAO>");

	    		sXML.append("<D_MOEDA><![CDATA[" + (String)mvarFields.get("D_MOEDA" + iCount).getValue(false) + "]]></D_MOEDA>");

	    		sXML.append("<D_VALORINICIAL>" + D_VALORINICIAL_Occurs((String)mvarFields.get("D_VALORINICIAL" + iCount).getValue(false)) + "</D_VALORINICIAL>");
	    		sXML.append("<D_DATAINICIO><![CDATA[" + (String)mvarFields.get("D_DATAINICIO" + iCount).getValue(false) + "]]></D_DATAINICIO>");

	    		sXML.append("<D_DATAFIM><![CDATA[" + (String)mvarFields.get("D_DATAFIM" + iCount).getValue(false) + "]]></D_DATAFIM>");

	    		sXML.append("<D_SALDO>" + D_SALDO_Occurs((String)mvarFields.get("D_SALDO" + iCount).getValue(false)) + "</D_SALDO>");
	    		sXML.append("<D_TAXA>" + D_TAXA_Occurs((String)mvarFields.get("D_TAXA" + iCount).getValue(false)) + "</D_TAXA>");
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

