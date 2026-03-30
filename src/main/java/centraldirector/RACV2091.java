




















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

public class RACV2091
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV2091(SubFormatENum cSep)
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
        mvarFields.put("NOME-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("NOME-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("NUIT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ACTIVIDADES-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CIF_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-DESC", cMyType);


















        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME", cMyType);

        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("NUIT", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ACTIVIDADES", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 30; iCount++)
{
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CIF" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CIF_RD" + iCount, cMyType);
            cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NOME" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CLASSIFIC" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_NUIT" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GRUPOECON" + iCount, cMyType);
            cMyType = new MyType(60, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SECTOR" + iCount, cMyType);
            cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SEGMICBS" + iCount, cMyType);
            cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SEGMRAT" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DOCSPV" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DOCSPV_RD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DFPA" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DFPA_RD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GRPA" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GRPA_RD" + iCount, cMyType);
            cMyType = new MyType(9, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_EXERCFISCAL" + iCount, cMyType);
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


	public ErrorItem NOME_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("NOME-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("NOME-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("NOME", (String) mvarFields.get("NOME-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("NOME-MSG").getValue(false)), (String) mvarFields.get("NOME-DESC").getValue(false), "");

                return cError;
	}
	
	public String NOME()
	{
                return (String) mvarFields.get("NOME").getValue(false);
	}

	public void ReSet_NOME(String sValue)
	{
		mvarFields.get("NOME").setValue(sValue);
	}


    public void Set_NOME(String sValue)
    {
    	mvarFields.get("NOME").setValue(sValue);
    }
    
    public void Set_NOME_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("NOME-S").setValue(sAux);
    	mvarFields.get("NOME-CAPLIC").setValue(sAplication);
    	mvarFields.get("NOME-MSG").setValue(sMessage);
		mvarFields.get("NOME-DESC").setValue(sErrorDescription);
    }


	public ErrorItem NUIT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("NUIT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("NUIT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("NUIT", (String) mvarFields.get("NUIT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("NUIT-MSG").getValue(false)), (String) mvarFields.get("NUIT-DESC").getValue(false), "");

                return cError;
	}
	
	public String NUIT()
	{
                return (String) mvarFields.get("NUIT").getValue(false);
	}

	public void ReSet_NUIT(String sValue)
	{
		mvarFields.get("NUIT").setValue(sValue);
	}


    public void Set_NUIT(String sValue)
    {
    	mvarFields.get("NUIT").setValue(sValue);
    }
    
    public void Set_NUIT_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("NUIT-S").setValue(sAux);
    	mvarFields.get("NUIT-CAPLIC").setValue(sAplication);
    	mvarFields.get("NUIT-MSG").setValue(sMessage);
		mvarFields.get("NUIT-DESC").setValue(sErrorDescription);
    }


	public ErrorItem ACTIVIDADES_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ACTIVIDADES-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ACTIVIDADES-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ACTIVIDADES", (String) mvarFields.get("ACTIVIDADES-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ACTIVIDADES-MSG").getValue(false)), (String) mvarFields.get("ACTIVIDADES-DESC").getValue(false), "");

                return cError;
	}
	
	public String ACTIVIDADES()
	{
                return (String) mvarFields.get("ACTIVIDADES").getValue(false);
	}

	public void ReSet_ACTIVIDADES(String sValue)
	{
		mvarFields.get("ACTIVIDADES").setValue(sValue);
	}


    public void Set_ACTIVIDADES(String sValue)
    {
    	mvarFields.get("ACTIVIDADES").setValue(sValue);
    }
    
    public void Set_ACTIVIDADES_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("ACTIVIDADES-S").setValue(sAux);
    	mvarFields.get("ACTIVIDADES-CAPLIC").setValue(sAplication);
    	mvarFields.get("ACTIVIDADES-MSG").setValue(sMessage);
		mvarFields.get("ACTIVIDADES-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CIF_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CIF_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CIF_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CIF_PAG", (String) mvarFields.get("CIF_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CIF_PAG-MSG").getValue(false)), (String) mvarFields.get("CIF_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String CIF_PAG()
	{
                return (String) mvarFields.get("CIF_PAG").getValue(false);
	}

	public void ReSet_CIF_PAG(String sValue)
	{
		mvarFields.get("CIF_PAG").setValue(sValue);
	}


    public void Set_CIF_PAG(String sValue)
    {
    	mvarFields.get("CIF_PAG").setValue(sValue);
    }
    
    public void Set_CIF_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CIF_PAG-S").setValue(sAux);
    	mvarFields.get("CIF_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("CIF_PAG-MSG").setValue(sMessage);
		mvarFields.get("CIF_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_CIF(int iIndex)
    {
	return (String) mvarFields.get("D_CIF" + iIndex).getValue(false);
    }
    
    public void Set_D_CIF(String sValue, int iIndex)
    {
    	mvarFields.get("D_CIF" + iIndex).setValue(sValue);
    }



    public String Get_D_CIF_RD(int iIndex)
    {
	return (String) mvarFields.get("D_CIF_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_CIF_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_CIF_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_NOME(int iIndex)
    {
	return (String) mvarFields.get("D_NOME" + iIndex).getValue(false);
    }
    
    public void Set_D_NOME(String sValue, int iIndex)
    {
    	mvarFields.get("D_NOME" + iIndex).setValue(sValue);
    }



    public String Get_D_CLASSIFIC(int iIndex)
    {
	return (String) mvarFields.get("D_CLASSIFIC" + iIndex).getValue(false);
    }
    
    public void Set_D_CLASSIFIC(String sValue, int iIndex)
    {
    	mvarFields.get("D_CLASSIFIC" + iIndex).setValue(sValue);
    }



    public String Get_D_NUIT(int iIndex)
    {
	return (String) mvarFields.get("D_NUIT" + iIndex).getValue(false);
    }
    
    public void Set_D_NUIT(String sValue, int iIndex)
    {
    	mvarFields.get("D_NUIT" + iIndex).setValue(sValue);
    }



    public String Get_D_GRUPOECON(int iIndex)
    {
	return (String) mvarFields.get("D_GRUPOECON" + iIndex).getValue(false);
    }
    
    public void Set_D_GRUPOECON(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRUPOECON" + iIndex).setValue(sValue);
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



    public String Get_D_DOCSPV(int iIndex)
    {
	return (String) mvarFields.get("D_DOCSPV" + iIndex).getValue(false);
    }
    
    public void Set_D_DOCSPV(String sValue, int iIndex)
    {
    	mvarFields.get("D_DOCSPV" + iIndex).setValue(sValue);
    }



    public String Get_D_DOCSPV_RD(int iIndex)
    {
	return (String) mvarFields.get("D_DOCSPV_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_DOCSPV_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_DOCSPV_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_DFPA(int iIndex)
    {
	return (String) mvarFields.get("D_DFPA" + iIndex).getValue(false);
    }
    
    public void Set_D_DFPA(String sValue, int iIndex)
    {
    	mvarFields.get("D_DFPA" + iIndex).setValue(sValue);
    }



    public String Get_D_DFPA_RD(int iIndex)
    {
	return (String) mvarFields.get("D_DFPA_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_DFPA_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_DFPA_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_GRPA(int iIndex)
    {
	return (String) mvarFields.get("D_GRPA" + iIndex).getValue(false);
    }
    
    public void Set_D_GRPA(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRPA" + iIndex).setValue(sValue);
    }



    public String Get_D_GRPA_RD(int iIndex)
    {
	return (String) mvarFields.get("D_GRPA_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_GRPA_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRPA_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_EXERCFISCAL(int iIndex)
    {
	return (String) mvarFields.get("D_EXERCFISCAL" + iIndex).getValue(false);
    }
    
    public void Set_D_EXERCFISCAL(String sValue, int iIndex)
    {
    	mvarFields.get("D_EXERCFISCAL" + iIndex).setValue(sValue);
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

	    if(NOME_ERROR().HasError())
	    {
	        cCol.add(NOME_ERROR());
	    }

	    if(NUIT_ERROR().HasError())
	    {
	        cCol.add(NUIT_ERROR());
	    }

	    if(ACTIVIDADES_ERROR().HasError())
	    {
	        cCol.add(ACTIVIDADES_ERROR());
	    }

	    if(CIF_PAG_ERROR().HasError())
	    {
	        cCol.add(CIF_PAG_ERROR());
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

	    sXML.append("<NOME>" + NOME() + "</NOME>");

	    sXML.append("<NUIT>" + NUIT() + "</NUIT>");

	    sXML.append("<ACTIVIDADES>" + ACTIVIDADES() + "</ACTIVIDADES>");

	    sXML.append("<CIF_PAG>" + CIF_PAG() + "</CIF_PAG>");

	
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
	    		sXML.append("<D_CIF><![CDATA[" + (String)mvarFields.get("D_CIF" + iCount).getValue(false) + "]]></D_CIF>");

	    		sXML.append("<D_CIF_RD><![CDATA[" + (String)mvarFields.get("D_CIF_RD" + iCount).getValue(false) + "]]></D_CIF_RD>");

	    		sXML.append("<D_NOME><![CDATA[" + (String)mvarFields.get("D_NOME" + iCount).getValue(false) + "]]></D_NOME>");

	    		sXML.append("<D_CLASSIFIC><![CDATA[" + (String)mvarFields.get("D_CLASSIFIC" + iCount).getValue(false) + "]]></D_CLASSIFIC>");

	    		sXML.append("<D_NUIT><![CDATA[" + (String)mvarFields.get("D_NUIT" + iCount).getValue(false) + "]]></D_NUIT>");

	    		sXML.append("<D_GRUPOECON><![CDATA[" + (String)mvarFields.get("D_GRUPOECON" + iCount).getValue(false) + "]]></D_GRUPOECON>");

	    		sXML.append("<D_SECTOR><![CDATA[" + (String)mvarFields.get("D_SECTOR" + iCount).getValue(false) + "]]></D_SECTOR>");

	    		sXML.append("<D_SEGMICBS><![CDATA[" + (String)mvarFields.get("D_SEGMICBS" + iCount).getValue(false) + "]]></D_SEGMICBS>");

	    		sXML.append("<D_SEGMRAT><![CDATA[" + (String)mvarFields.get("D_SEGMRAT" + iCount).getValue(false) + "]]></D_SEGMRAT>");

	    		sXML.append("<D_DOCSPV><![CDATA[" + (String)mvarFields.get("D_DOCSPV" + iCount).getValue(false) + "]]></D_DOCSPV>");

	    		sXML.append("<D_DOCSPV_RD><![CDATA[" + (String)mvarFields.get("D_DOCSPV_RD" + iCount).getValue(false) + "]]></D_DOCSPV_RD>");

	    		sXML.append("<D_DFPA><![CDATA[" + (String)mvarFields.get("D_DFPA" + iCount).getValue(false) + "]]></D_DFPA>");

	    		sXML.append("<D_DFPA_RD><![CDATA[" + (String)mvarFields.get("D_DFPA_RD" + iCount).getValue(false) + "]]></D_DFPA_RD>");

	    		sXML.append("<D_GRPA><![CDATA[" + (String)mvarFields.get("D_GRPA" + iCount).getValue(false) + "]]></D_GRPA>");

	    		sXML.append("<D_GRPA_RD><![CDATA[" + (String)mvarFields.get("D_GRPA_RD" + iCount).getValue(false) + "]]></D_GRPA_RD>");

	    		sXML.append("<D_EXERCFISCAL><![CDATA[" + (String)mvarFields.get("D_EXERCFISCAL" + iCount).getValue(false) + "]]></D_EXERCFISCAL>");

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

