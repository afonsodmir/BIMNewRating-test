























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

public class RACV8091
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV8091(SubFormatENum cSep)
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
        mvarFields.put("VERSAO_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO_PAG-DESC", cMyType);






















        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMIN", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTMAX", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 40; iCount++)
{
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAO" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GRUPOECON" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_NUIT" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_CAE" + iCount, cMyType);
            cMyType = new MyType(60, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SECTOR" + iCount, cMyType);
            cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SEGMICBS" + iCount, cMyType);
            cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SEGMRAT" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_BALCAO" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTULTALT" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTULTALT_RD" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDAMBALT" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDALTDEST" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDALTDEST_RD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDALTMOD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCGR" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_MODANT" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_MODACT" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDGR" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IDGR_RD" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDDEST" + iCount, cMyType);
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



    public String Get_D_GRUPOECON(int iIndex)
    {
	return (String) mvarFields.get("D_GRUPOECON" + iIndex).getValue(false);
    }
    
    public void Set_D_GRUPOECON(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRUPOECON" + iIndex).setValue(sValue);
    }



    public String Get_D_NUIT(int iIndex)
    {
	return (String) mvarFields.get("D_NUIT" + iIndex).getValue(false);
    }
    
    public void Set_D_NUIT(String sValue, int iIndex)
    {
    	mvarFields.get("D_NUIT" + iIndex).setValue(sValue);
    }



    public String Get_D_CAE(int iIndex)
    {
	return (String) mvarFields.get("D_CAE" + iIndex).getValue(false);
    }
    
    public void Set_D_CAE(String sValue, int iIndex)
    {
    	mvarFields.get("D_CAE" + iIndex).setValue(sValue);
    }



    public String Get_D_SECTOR(int iIndex)
    {
	return (String) mvarFields.get("D_SECTOR" + iIndex).getValue(false);
    }
    
    public void Set_D_SECTOR(String sValue, int iIndex)
    {
    	mvarFields.get("D_SECTOR" + iIndex).setValue(sValue);
    }



    public String Get_D_SEGMICBS(int iIndex)
    {
	return (String) mvarFields.get("D_SEGMICBS" + iIndex).getValue(false);
    }
    
    public void Set_D_SEGMICBS(String sValue, int iIndex)
    {
    	mvarFields.get("D_SEGMICBS" + iIndex).setValue(sValue);
    }



    public String Get_D_SEGMRAT(int iIndex)
    {
	return (String) mvarFields.get("D_SEGMRAT" + iIndex).getValue(false);
    }
    
    public void Set_D_SEGMRAT(String sValue, int iIndex)
    {
    	mvarFields.get("D_SEGMRAT" + iIndex).setValue(sValue);
    }



    public String Get_D_BALCAO(int iIndex)
    {
	return (String) mvarFields.get("D_BALCAO" + iIndex).getValue(false);
    }
    
    public void Set_D_BALCAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_BALCAO" + iIndex).setValue(sValue);
    }



    public String Get_D_DTULTALT(int iIndex)
    {
	return (String) mvarFields.get("D_DTULTALT" + iIndex).getValue(false);
    }
    
    public void Set_D_DTULTALT(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTULTALT" + iIndex).setValue(sValue);
    }



    public String Get_D_DTULTALT_RD(int iIndex)
    {
	return (String) mvarFields.get("D_DTULTALT_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_DTULTALT_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTULTALT_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_INDAMBALT(int iIndex)
    {
	return (String) mvarFields.get("D_INDAMBALT" + iIndex).getValue(false);
    }
    
    public void Set_D_INDAMBALT(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDAMBALT" + iIndex).setValue(sValue);
    }



    public String Get_D_INDALTDEST(int iIndex)
    {
	return (String) mvarFields.get("D_INDALTDEST" + iIndex).getValue(false);
    }
    
    public void Set_D_INDALTDEST(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDALTDEST" + iIndex).setValue(sValue);
    }



    public String Get_D_INDALTDEST_RD(int iIndex)
    {
	return (String) mvarFields.get("D_INDALTDEST_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_INDALTDEST_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDALTDEST_RD" + iIndex).setValue(sValue);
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



    public String Get_D_MODANT(int iIndex)
    {
	return (String) mvarFields.get("D_MODANT" + iIndex).getValue(false);
    }
    
    public void Set_D_MODANT(String sValue, int iIndex)
    {
    	mvarFields.get("D_MODANT" + iIndex).setValue(sValue);
    }



    public String Get_D_MODACT(int iIndex)
    {
	return (String) mvarFields.get("D_MODACT" + iIndex).getValue(false);
    }
    
    public void Set_D_MODACT(String sValue, int iIndex)
    {
    	mvarFields.get("D_MODACT" + iIndex).setValue(sValue);
    }



    public String Get_D_IDGR(int iIndex)
    {
	return (String) mvarFields.get("D_IDGR" + iIndex).getValue(false);
    }
    
    public void Set_D_IDGR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDGR" + iIndex).setValue(sValue);
    }



    public String Get_D_IDGR_RD(int iIndex)
    {
	return (String) mvarFields.get("D_IDGR_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_IDGR_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDGR_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_IDDEST(int iIndex)
    {
	return (String) mvarFields.get("D_IDDEST" + iIndex).getValue(false);
    }
    
    public void Set_D_IDDEST(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDDEST" + iIndex).setValue(sValue);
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

	    sXML.append("<DTALTMIN>" + DTALTMIN() + "</DTALTMIN>");

	    sXML.append("<DTALTMAX>" + DTALTMAX() + "</DTALTMAX>");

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

	    		sXML.append("<D_GRUPOECON><![CDATA[" + (String)mvarFields.get("D_GRUPOECON" + iCount).getValue(false) + "]]></D_GRUPOECON>");

	    		sXML.append("<D_NUIT><![CDATA[" + (String)mvarFields.get("D_NUIT" + iCount).getValue(false) + "]]></D_NUIT>");

	    		sXML.append("<D_CAE><![CDATA[" + (String)mvarFields.get("D_CAE" + iCount).getValue(false) + "]]></D_CAE>");

	    		sXML.append("<D_SECTOR><![CDATA[" + (String)mvarFields.get("D_SECTOR" + iCount).getValue(false) + "]]></D_SECTOR>");

	    		sXML.append("<D_SEGMICBS><![CDATA[" + (String)mvarFields.get("D_SEGMICBS" + iCount).getValue(false) + "]]></D_SEGMICBS>");

	    		sXML.append("<D_SEGMRAT><![CDATA[" + (String)mvarFields.get("D_SEGMRAT" + iCount).getValue(false) + "]]></D_SEGMRAT>");

	    		sXML.append("<D_BALCAO><![CDATA[" + (String)mvarFields.get("D_BALCAO" + iCount).getValue(false) + "]]></D_BALCAO>");

	    		sXML.append("<D_DTULTALT><![CDATA[" + (String)mvarFields.get("D_DTULTALT" + iCount).getValue(false) + "]]></D_DTULTALT>");

	    		sXML.append("<D_DTULTALT_RD><![CDATA[" + (String)mvarFields.get("D_DTULTALT_RD" + iCount).getValue(false) + "]]></D_DTULTALT_RD>");

	    		sXML.append("<D_INDAMBALT><![CDATA[" + (String)mvarFields.get("D_INDAMBALT" + iCount).getValue(false) + "]]></D_INDAMBALT>");

	    		sXML.append("<D_INDALTDEST><![CDATA[" + (String)mvarFields.get("D_INDALTDEST" + iCount).getValue(false) + "]]></D_INDALTDEST>");

	    		sXML.append("<D_INDALTDEST_RD><![CDATA[" + (String)mvarFields.get("D_INDALTDEST_RD" + iCount).getValue(false) + "]]></D_INDALTDEST_RD>");

	    		sXML.append("<D_INDALTMOD><![CDATA[" + (String)mvarFields.get("D_INDALTMOD" + iCount).getValue(false) + "]]></D_INDALTMOD>");

	    		sXML.append("<D_INDCALCGR><![CDATA[" + (String)mvarFields.get("D_INDCALCGR" + iCount).getValue(false) + "]]></D_INDCALCGR>");

	    		sXML.append("<D_MODANT><![CDATA[" + (String)mvarFields.get("D_MODANT" + iCount).getValue(false) + "]]></D_MODANT>");

	    		sXML.append("<D_MODACT><![CDATA[" + (String)mvarFields.get("D_MODACT" + iCount).getValue(false) + "]]></D_MODACT>");

	    		sXML.append("<D_IDGR><![CDATA[" + (String)mvarFields.get("D_IDGR" + iCount).getValue(false) + "]]></D_IDGR>");

	    		sXML.append("<D_IDGR_RD><![CDATA[" + (String)mvarFields.get("D_IDGR_RD" + iCount).getValue(false) + "]]></D_IDGR_RD>");

	    		sXML.append("<D_IDDEST><![CDATA[" + (String)mvarFields.get("D_IDDEST" + iCount).getValue(false) + "]]></D_IDDEST>");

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

