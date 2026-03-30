


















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

public class RACV8191
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV8191(SubFormatENum cSep)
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
        mvarFields.put("VERSAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ATRIBUTOS-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ATRIBUTOS-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ATRIBUTOS-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ATRIBUTOS-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTULTALT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTULTALT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTULTALT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTULTALT-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG-DESC", cMyType);
















        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ATRIBUTOS", cMyType);

        cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTULTALT", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IREDIRECT", cMyType);

        cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CREDIRECT", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR01", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR02", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR03", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR04", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR05", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR06", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 40; iCount++)
{
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NCAMPO" + iCount, cMyType);
            cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ATRIBUTO" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VALORANT" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VALORACT" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDALTMOD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCGR" + iCount, cMyType);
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


	public ErrorItem VERSAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("VERSAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("VERSAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("VERSAO", (String) mvarFields.get("VERSAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("VERSAO-MSG").getValue(false)), (String) mvarFields.get("VERSAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String VERSAO()
	{
                return (String) mvarFields.get("VERSAO").getValue(false);
	}

	public void ReSet_VERSAO(String sValue)
	{
		mvarFields.get("VERSAO").setValue(sValue);
	}


    public void Set_VERSAO(String sValue)
    {
    	mvarFields.get("VERSAO").setValue(sValue);
    }
    
    public void Set_VERSAO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("VERSAO-S").setValue(sAux);
    	mvarFields.get("VERSAO-CAPLIC").setValue(sAplication);
    	mvarFields.get("VERSAO-MSG").setValue(sMessage);
		mvarFields.get("VERSAO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem ATRIBUTOS_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ATRIBUTOS-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ATRIBUTOS-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ATRIBUTOS", (String) mvarFields.get("ATRIBUTOS-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ATRIBUTOS-MSG").getValue(false)), (String) mvarFields.get("ATRIBUTOS-DESC").getValue(false), "");

                return cError;
	}
	
	public String ATRIBUTOS()
	{
                return (String) mvarFields.get("ATRIBUTOS").getValue(false);
	}

	public void ReSet_ATRIBUTOS(String sValue)
	{
		mvarFields.get("ATRIBUTOS").setValue(sValue);
	}


    public void Set_ATRIBUTOS(String sValue)
    {
    	mvarFields.get("ATRIBUTOS").setValue(sValue);
    }
    
    public void Set_ATRIBUTOS_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("ATRIBUTOS-S").setValue(sAux);
    	mvarFields.get("ATRIBUTOS-CAPLIC").setValue(sAplication);
    	mvarFields.get("ATRIBUTOS-MSG").setValue(sMessage);
		mvarFields.get("ATRIBUTOS-DESC").setValue(sErrorDescription);
    }


	public ErrorItem DTULTALT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTULTALT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTULTALT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTULTALT", (String) mvarFields.get("DTULTALT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTULTALT-MSG").getValue(false)), (String) mvarFields.get("DTULTALT-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTULTALT()
	{
                return (String) mvarFields.get("DTULTALT").getValue(false);
	}

	public void ReSet_DTULTALT(String sValue)
	{
		mvarFields.get("DTULTALT").setValue(sValue);
	}


    public void Set_DTULTALT(String sValue)
    {
    	mvarFields.get("DTULTALT").setValue(sValue);
    }
    
    public void Set_DTULTALT_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTULTALT-S").setValue(sAux);
    	mvarFields.get("DTULTALT-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTULTALT-MSG").setValue(sMessage);
		mvarFields.get("DTULTALT-DESC").setValue(sErrorDescription);
    }


	public ErrorItem NCAMPO_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("NCAMPO_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("NCAMPO_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("NCAMPO_PAG", (String) mvarFields.get("NCAMPO_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("NCAMPO_PAG-MSG").getValue(false)), (String) mvarFields.get("NCAMPO_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String NCAMPO_PAG()
	{
                return (String) mvarFields.get("NCAMPO_PAG").getValue(false);
	}

	public void ReSet_NCAMPO_PAG(String sValue)
	{
		mvarFields.get("NCAMPO_PAG").setValue(sValue);
	}


    public void Set_NCAMPO_PAG(String sValue)
    {
    	mvarFields.get("NCAMPO_PAG").setValue(sValue);
    }
    
    public void Set_NCAMPO_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("NCAMPO_PAG-S").setValue(sAux);
    	mvarFields.get("NCAMPO_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("NCAMPO_PAG-MSG").setValue(sMessage);
		mvarFields.get("NCAMPO_PAG-DESC").setValue(sErrorDescription);
    }



	public String IREDIRECT()
	{
                return (String)mvarFields.get("IREDIRECT").getValue(false);
	}

	public void ReSet_IREDIRECT(String sValue)
	{
		mvarFields.get("IREDIRECT").setValue(sValue);
	}



    public void Set_IREDIRECT(String sValue)
    {
    	mvarFields.get("IREDIRECT").setValue(sValue);
    }



	public String CREDIRECT()
	{
                return (String)mvarFields.get("CREDIRECT").getValue(false);
	}

	public void ReSet_CREDIRECT(String sValue)
	{
		mvarFields.get("CREDIRECT").setValue(sValue);
	}



    public void Set_CREDIRECT(String sValue)
    {
    	mvarFields.get("CREDIRECT").setValue(sValue);
    }



	public String CHVREDIR01()
	{
                return (String)mvarFields.get("CHVREDIR01").getValue(false);
	}

	public void ReSet_CHVREDIR01(String sValue)
	{
		mvarFields.get("CHVREDIR01").setValue(sValue);
	}



    public void Set_CHVREDIR01(String sValue)
    {
    	mvarFields.get("CHVREDIR01").setValue(sValue);
    }



	public String CHVREDIR02()
	{
                return (String)mvarFields.get("CHVREDIR02").getValue(false);
	}

	public void ReSet_CHVREDIR02(String sValue)
	{
		mvarFields.get("CHVREDIR02").setValue(sValue);
	}



    public void Set_CHVREDIR02(String sValue)
    {
    	mvarFields.get("CHVREDIR02").setValue(sValue);
    }



	public String CHVREDIR03()
	{
                return (String)mvarFields.get("CHVREDIR03").getValue(false);
	}

	public void ReSet_CHVREDIR03(String sValue)
	{
		mvarFields.get("CHVREDIR03").setValue(sValue);
	}



    public void Set_CHVREDIR03(String sValue)
    {
    	mvarFields.get("CHVREDIR03").setValue(sValue);
    }



	public String CHVREDIR04()
	{
                return (String)mvarFields.get("CHVREDIR04").getValue(false);
	}

	public void ReSet_CHVREDIR04(String sValue)
	{
		mvarFields.get("CHVREDIR04").setValue(sValue);
	}



    public void Set_CHVREDIR04(String sValue)
    {
    	mvarFields.get("CHVREDIR04").setValue(sValue);
    }



	public String CHVREDIR05()
	{
                return (String)mvarFields.get("CHVREDIR05").getValue(false);
	}

	public void ReSet_CHVREDIR05(String sValue)
	{
		mvarFields.get("CHVREDIR05").setValue(sValue);
	}



    public void Set_CHVREDIR05(String sValue)
    {
    	mvarFields.get("CHVREDIR05").setValue(sValue);
    }



	public String CHVREDIR06()
	{
                return (String)mvarFields.get("CHVREDIR06").getValue(false);
	}

	public void ReSet_CHVREDIR06(String sValue)
	{
		mvarFields.get("CHVREDIR06").setValue(sValue);
	}



    public void Set_CHVREDIR06(String sValue)
    {
    	mvarFields.get("CHVREDIR06").setValue(sValue);
    }



    public String Get_D_NCAMPO(int iIndex)
    {
	return (String) mvarFields.get("D_NCAMPO" + iIndex).getValue(false);
    }
    
    public void Set_D_NCAMPO(String sValue, int iIndex)
    {
    	mvarFields.get("D_NCAMPO" + iIndex).setValue(sValue);
    }



    public String Get_D_ATRIBUTO(int iIndex)
    {
	return (String) mvarFields.get("D_ATRIBUTO" + iIndex).getValue(false);
    }
    
    public void Set_D_ATRIBUTO(String sValue, int iIndex)
    {
    	mvarFields.get("D_ATRIBUTO" + iIndex).setValue(sValue);
    }



    public String Get_D_VALORANT(int iIndex)
    {
	return (String) mvarFields.get("D_VALORANT" + iIndex).getValue(false);
    }
    
    public void Set_D_VALORANT(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALORANT" + iIndex).setValue(sValue);
    }



    public String Get_D_VALORACT(int iIndex)
    {
	return (String) mvarFields.get("D_VALORACT" + iIndex).getValue(false);
    }
    
    public void Set_D_VALORACT(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALORACT" + iIndex).setValue(sValue);
    }



    public String Get_D_INDALTMOD(int iIndex)
    {
	return (String) mvarFields.get("D_INDALTMOD" + iIndex).getValue(false);
    }
    
    public void Set_D_INDALTMOD(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDALTMOD" + iIndex).setValue(sValue);
    }



    public String Get_D_INDCALCGR(int iIndex)
    {
	return (String) mvarFields.get("D_INDCALCGR" + iIndex).getValue(false);
    }
    
    public void Set_D_INDCALCGR(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDCALCGR" + iIndex).setValue(sValue);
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

	    if(VERSAO_ERROR().HasError())
	    {
	        cCol.add(VERSAO_ERROR());
	    }

	    if(ATRIBUTOS_ERROR().HasError())
	    {
	        cCol.add(ATRIBUTOS_ERROR());
	    }

	    if(DTULTALT_ERROR().HasError())
	    {
	        cCol.add(DTULTALT_ERROR());
	    }

	    if(NCAMPO_PAG_ERROR().HasError())
	    {
	        cCol.add(NCAMPO_PAG_ERROR());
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

	    sXML.append("<VERSAO>" + VERSAO() + "</VERSAO>");

	    sXML.append("<ATRIBUTOS>" + ATRIBUTOS() + "</ATRIBUTOS>");

	    sXML.append("<DTULTALT>" + DTULTALT() + "</DTULTALT>");

	    sXML.append("<NCAMPO_PAG>" + NCAMPO_PAG() + "</NCAMPO_PAG>");

	    sXML.append("<IREDIRECT>" + IREDIRECT() + "</IREDIRECT>");

	    sXML.append("<CREDIRECT>" + CREDIRECT() + "</CREDIRECT>");

	    sXML.append("<CHVREDIR01>" + CHVREDIR01() + "</CHVREDIR01>");

	    sXML.append("<CHVREDIR02>" + CHVREDIR02() + "</CHVREDIR02>");

	    sXML.append("<CHVREDIR03>" + CHVREDIR03() + "</CHVREDIR03>");

	    sXML.append("<CHVREDIR04>" + CHVREDIR04() + "</CHVREDIR04>");

	    sXML.append("<CHVREDIR05>" + CHVREDIR05() + "</CHVREDIR05>");

	    sXML.append("<CHVREDIR06>" + CHVREDIR06() + "</CHVREDIR06>");

	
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
	    		sXML.append("<D_NCAMPO><![CDATA[" + (String)mvarFields.get("D_NCAMPO" + iCount).getValue(false) + "]]></D_NCAMPO>");

	    		sXML.append("<D_ATRIBUTO><![CDATA[" + (String)mvarFields.get("D_ATRIBUTO" + iCount).getValue(false) + "]]></D_ATRIBUTO>");

	    		sXML.append("<D_VALORANT><![CDATA[" + (String)mvarFields.get("D_VALORANT" + iCount).getValue(false) + "]]></D_VALORANT>");

	    		sXML.append("<D_VALORACT><![CDATA[" + (String)mvarFields.get("D_VALORACT" + iCount).getValue(false) + "]]></D_VALORACT>");

	    		sXML.append("<D_INDALTMOD><![CDATA[" + (String)mvarFields.get("D_INDALTMOD" + iCount).getValue(false) + "]]></D_INDALTMOD>");

	    		sXML.append("<D_INDCALCGR><![CDATA[" + (String)mvarFields.get("D_INDCALCGR" + iCount).getValue(false) + "]]></D_INDCALCGR>");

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

