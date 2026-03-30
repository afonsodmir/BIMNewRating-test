

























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

public class RACV2591
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV2591(SubFormatENum cSep)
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
        mvarFields.put("CPESQUISA-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CPESQUISA-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CPESQUISA-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CPESQUISA-DESC", cMyType);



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

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("CPESQUISA", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 60; iCount++)
{
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDGR" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTULTCALCULO" + iCount, cMyType);
            cMyType = new MyType(35, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_MODELO" + iCount, cMyType);
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_EXERCICIO" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_PD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_GR" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GR_RD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDAPL" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDAPL_RD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDREJ" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDREJ_RD" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_GRREVISTO" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_GRFINAL" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_RP" + iCount, cMyType);
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESTADO" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_NIVELSERV" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTLIMITE" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VALIDADE" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCDF" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCDEST" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCDCLI" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCSIMUL" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDCALCOB" + iCount, cMyType);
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


	public ErrorItem CPESQUISA_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CPESQUISA-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CPESQUISA-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CPESQUISA", (String) mvarFields.get("CPESQUISA-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CPESQUISA-MSG").getValue(false)), (String) mvarFields.get("CPESQUISA-DESC").getValue(false), "");

                return cError;
	}
	
	public String CPESQUISA()
	{
                return (String) mvarFields.get("CPESQUISA").getValue(false);
	}

	public void ReSet_CPESQUISA(String sValue)
	{
		mvarFields.get("CPESQUISA").setValue(sValue);
	}


    public void Set_CPESQUISA(String sValue)
    {
    	mvarFields.get("CPESQUISA").setValue(sValue);
    }
    
    public void Set_CPESQUISA_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CPESQUISA-S").setValue(sAux);
    	mvarFields.get("CPESQUISA-CAPLIC").setValue(sAplication);
    	mvarFields.get("CPESQUISA-MSG").setValue(sMessage);
		mvarFields.get("CPESQUISA-DESC").setValue(sErrorDescription);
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



    public String Get_D_IDGR(int iIndex)
    {
	return (String) mvarFields.get("D_IDGR" + iIndex).getValue(false);
    }
    
    public void Set_D_IDGR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDGR" + iIndex).setValue(sValue);
    }



    public String Get_D_DTULTCALCULO(int iIndex)
    {
	return (String) mvarFields.get("D_DTULTCALCULO" + iIndex).getValue(false);
    }
    
    public void Set_D_DTULTCALCULO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTULTCALCULO" + iIndex).setValue(sValue);
    }



    public String Get_D_MODELO(int iIndex)
    {
	return (String) mvarFields.get("D_MODELO" + iIndex).getValue(false);
    }
    
    public void Set_D_MODELO(String sValue, int iIndex)
    {
    	mvarFields.get("D_MODELO" + iIndex).setValue(sValue);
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



	public String D_PD_Occurs(String sInput) {
		
		return sInput.replace(" ", "");
	}


    public String Get_D_PD(int iIndex)
    {
	String sInput = (String) mvarFields.get("D_PD" + iIndex).getValue(false);

	return sInput.replace(" ", "");
	
    }
    
    public void Set_D_PD(String sValue, int iIndex)
    {
    	mvarFields.get("D_PD" + iIndex).setValue(sValue);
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



    public String Get_D_INDAPL(int iIndex)
    {
	return (String) mvarFields.get("D_INDAPL" + iIndex).getValue(false);
    }
    
    public void Set_D_INDAPL(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDAPL" + iIndex).setValue(sValue);
    }



    public String Get_D_INDAPL_RD(int iIndex)
    {
	return (String) mvarFields.get("D_INDAPL_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_INDAPL_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDAPL_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_INDREJ(int iIndex)
    {
	return (String) mvarFields.get("D_INDREJ" + iIndex).getValue(false);
    }
    
    public void Set_D_INDREJ(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDREJ" + iIndex).setValue(sValue);
    }



    public String Get_D_INDREJ_RD(int iIndex)
    {
	return (String) mvarFields.get("D_INDREJ_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_INDREJ_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDREJ_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_GRREVISTO(int iIndex)
    {
	return (String) mvarFields.get("D_GRREVISTO" + iIndex).getValue(false);
    }
    
    public void Set_D_GRREVISTO(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRREVISTO" + iIndex).setValue(sValue);
    }



    public String Get_D_GRFINAL(int iIndex)
    {
	return (String) mvarFields.get("D_GRFINAL" + iIndex).getValue(false);
    }
    
    public void Set_D_GRFINAL(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRFINAL" + iIndex).setValue(sValue);
    }



    public String Get_D_RP(int iIndex)
    {
	return (String) mvarFields.get("D_RP" + iIndex).getValue(false);
    }
    
    public void Set_D_RP(String sValue, int iIndex)
    {
    	mvarFields.get("D_RP" + iIndex).setValue(sValue);
    }


    public String Get_D_DESTADO(int iIndex)
    {
	return (String) mvarFields.get("D_DESTADO" + iIndex).getValue(false);
    }
    
    public void Set_D_DESTADO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESTADO" + iIndex).setValue(sValue);
    }



    public String Get_D_NIVELSERV(int iIndex)
    {
	return (String) mvarFields.get("D_NIVELSERV" + iIndex).getValue(false);
    }
    
    public void Set_D_NIVELSERV(String sValue, int iIndex)
    {
    	mvarFields.get("D_NIVELSERV" + iIndex).setValue(sValue);
    }



    public String Get_D_DTLIMITE(int iIndex)
    {
	return (String) mvarFields.get("D_DTLIMITE" + iIndex).getValue(false);
    }
    
    public void Set_D_DTLIMITE(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTLIMITE" + iIndex).setValue(sValue);
    }



    public String Get_D_VALIDADE(int iIndex)
    {
	return (String) mvarFields.get("D_VALIDADE" + iIndex).getValue(false);
    }
    
    public void Set_D_VALIDADE(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALIDADE" + iIndex).setValue(sValue);
    }



    public String Get_D_INDCALCDF(int iIndex)
    {
	return (String) mvarFields.get("D_INDCALCDF" + iIndex).getValue(false);
    }
    
    public void Set_D_INDCALCDF(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDCALCDF" + iIndex).setValue(sValue);
    }



    public String Get_D_INDCALCDEST(int iIndex)
    {
	return (String) mvarFields.get("D_INDCALCDEST" + iIndex).getValue(false);
    }
    
    public void Set_D_INDCALCDEST(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDCALCDEST" + iIndex).setValue(sValue);
    }



    public String Get_D_INDCALCDCLI(int iIndex)
    {
	return (String) mvarFields.get("D_INDCALCDCLI" + iIndex).getValue(false);
    }
    
    public void Set_D_INDCALCDCLI(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDCALCDCLI" + iIndex).setValue(sValue);
    }



    public String Get_D_INDCALCSIMUL(int iIndex)
    {
	return (String) mvarFields.get("D_INDCALCSIMUL" + iIndex).getValue(false);
    }
    
    public void Set_D_INDCALCSIMUL(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDCALCSIMUL" + iIndex).setValue(sValue);
    }



    public String Get_D_INDCALCOB(int iIndex)
    {
	return (String) mvarFields.get("D_INDCALCOB" + iIndex).getValue(false);
    }
    
    public void Set_D_INDCALCOB(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDCALCOB" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 60;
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

	    if(CPESQUISA_ERROR().HasError())
	    {
	        cCol.add(CPESQUISA_ERROR());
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

	    sXML.append("<CPESQUISA>" + CPESQUISA() + "</CPESQUISA>");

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
	    		sXML.append("<D_IDGR><![CDATA[" + (String)mvarFields.get("D_IDGR" + iCount).getValue(false) + "]]></D_IDGR>");

	    		sXML.append("<D_DTULTCALCULO><![CDATA[" + (String)mvarFields.get("D_DTULTCALCULO" + iCount).getValue(false) + "]]></D_DTULTCALCULO>");

	    		sXML.append("<D_MODELO><![CDATA[" + (String)mvarFields.get("D_MODELO" + iCount).getValue(false) + "]]></D_MODELO>");

	    		sXML.append("<D_EXERCICIO><![CDATA[" + (String)mvarFields.get("D_EXERCICIO" + iCount).getValue(false) + "]]></D_EXERCICIO>");

	    		sXML.append("<D_VERSAO><![CDATA[" + (String)mvarFields.get("D_VERSAO" + iCount).getValue(false) + "]]></D_VERSAO>");

	    		sXML.append("<D_PD>" + D_PD_Occurs((String)mvarFields.get("D_PD" + iCount).getValue(false)) + "</D_PD>");
	    		sXML.append("<D_GR><![CDATA[" + (String)mvarFields.get("D_GR" + iCount).getValue(false) + "]]></D_GR>");

	    		sXML.append("<D_GR_RD><![CDATA[" + (String)mvarFields.get("D_GR_RD" + iCount).getValue(false) + "]]></D_GR_RD>");

	    		sXML.append("<D_INDAPL><![CDATA[" + (String)mvarFields.get("D_INDAPL" + iCount).getValue(false) + "]]></D_INDAPL>");

	    		sXML.append("<D_INDAPL_RD><![CDATA[" + (String)mvarFields.get("D_INDAPL_RD" + iCount).getValue(false) + "]]></D_INDAPL_RD>");

	    		sXML.append("<D_INDREJ><![CDATA[" + (String)mvarFields.get("D_INDREJ" + iCount).getValue(false) + "]]></D_INDREJ>");

	    		sXML.append("<D_INDREJ_RD><![CDATA[" + (String)mvarFields.get("D_INDREJ_RD" + iCount).getValue(false) + "]]></D_INDREJ_RD>");

	    		sXML.append("<D_GRREVISTO><![CDATA[" + (String)mvarFields.get("D_GRREVISTO" + iCount).getValue(false) + "]]></D_GRREVISTO>");

	    		sXML.append("<D_GRFINAL><![CDATA[" + (String)mvarFields.get("D_GRFINAL" + iCount).getValue(false) + "]]></D_GRFINAL>");

	    		sXML.append("<D_RP><![CDATA[" + (String)mvarFields.get("D_RP" + iCount).getValue(false) + "]]></D_RP>");
	    		sXML.append("<D_DESTADO><![CDATA[" + (String)mvarFields.get("D_DESTADO" + iCount).getValue(false) + "]]></D_DESTADO>");

	    		sXML.append("<D_NIVELSERV><![CDATA[" + (String)mvarFields.get("D_NIVELSERV" + iCount).getValue(false) + "]]></D_NIVELSERV>");

	    		sXML.append("<D_DTLIMITE><![CDATA[" + (String)mvarFields.get("D_DTLIMITE" + iCount).getValue(false) + "]]></D_DTLIMITE>");

	    		sXML.append("<D_VALIDADE><![CDATA[" + (String)mvarFields.get("D_VALIDADE" + iCount).getValue(false) + "]]></D_VALIDADE>");

	    		sXML.append("<D_INDCALCDF><![CDATA[" + (String)mvarFields.get("D_INDCALCDF" + iCount).getValue(false) + "]]></D_INDCALCDF>");

	    		sXML.append("<D_INDCALCDEST><![CDATA[" + (String)mvarFields.get("D_INDCALCDEST" + iCount).getValue(false) + "]]></D_INDCALCDEST>");

	    		sXML.append("<D_INDCALCDCLI><![CDATA[" + (String)mvarFields.get("D_INDCALCDCLI" + iCount).getValue(false) + "]]></D_INDCALCDCLI>");

	    		sXML.append("<D_INDCALCSIMUL><![CDATA[" + (String)mvarFields.get("D_INDCALCSIMUL" + iCount).getValue(false) + "]]></D_INDCALCSIMUL>");

	    		sXML.append("<D_INDCALCOB><![CDATA[" + (String)mvarFields.get("D_INDCALCOB" + iCount).getValue(false) + "]]></D_INDCALCOB>");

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

