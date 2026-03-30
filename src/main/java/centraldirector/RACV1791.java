






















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

public class RACV1791
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1791(SubFormatENum cSep)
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
        mvarFields.put("VERSAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAO-DESC", cMyType);




















        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDTIPOIND_PAG", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ORDEM_PAG", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CTIPO", cMyType);

        cMyType = new MyType(130, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NOME", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CURSOR", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 54; iCount++)
{
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_ORDEM" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ALINEA" + iCount, cMyType);
            cMyType = new MyType(70, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCRICAO" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_TIPO" + iCount, cMyType);
            cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_LABELCOL1" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_COL1VISIVEL" + iCount, cMyType);
            cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VALCOL1" + iCount, cMyType);
            cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_LABELCOL2" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_COL2VISIVEL" + iCount, cMyType);
            cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VALCOL2" + iCount, cMyType);
            cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_LABELCOL3" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_COL3VISIVEL" + iCount, cMyType);
            cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_VALCOL3" + iCount, cMyType);
        }

    }



	public String IDTIPOIND_PAG()
	{
                return (String)mvarFields.get("IDTIPOIND_PAG").getValue(false);
	}

	public void ReSet_IDTIPOIND_PAG(String sValue)
	{
		mvarFields.get("IDTIPOIND_PAG").setValue(sValue);
	}



    public void Set_IDTIPOIND_PAG(String sValue)
    {
    	mvarFields.get("IDTIPOIND_PAG").setValue(sValue);
    }



	public String ORDEM_PAG()
	{
                return (String)mvarFields.get("ORDEM_PAG").getValue(false);
	}

	public void ReSet_ORDEM_PAG(String sValue)
	{
		mvarFields.get("ORDEM_PAG").setValue(sValue);
	}



    public void Set_ORDEM_PAG(String sValue)
    {
    	mvarFields.get("ORDEM_PAG").setValue(sValue);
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



	public String CTIPO()
	{
                return (String)mvarFields.get("CTIPO").getValue(false);
	}

	public void ReSet_CTIPO(String sValue)
	{
		mvarFields.get("CTIPO").setValue(sValue);
	}



    public void Set_CTIPO(String sValue)
    {
    	mvarFields.get("CTIPO").setValue(sValue);
    }



	public String NOME()
	{
                return (String)mvarFields.get("NOME").getValue(false);
	}

	public void ReSet_NOME(String sValue)
	{
		mvarFields.get("NOME").setValue(sValue);
	}



    public void Set_NOME(String sValue)
    {
    	mvarFields.get("NOME").setValue(sValue);
    }



	public String CAE()
	{
                return (String)mvarFields.get("CAE").getValue(false);
	}

	public void ReSet_CAE(String sValue)
	{
		mvarFields.get("CAE").setValue(sValue);
	}



    public void Set_CAE(String sValue)
    {
    	mvarFields.get("CAE").setValue(sValue);
    }



	public String NUIT()
	{
                return (String)mvarFields.get("NUIT").getValue(false);
	}

	public void ReSet_NUIT(String sValue)
	{
		mvarFields.get("NUIT").setValue(sValue);
	}



    public void Set_NUIT(String sValue)
    {
    	mvarFields.get("NUIT").setValue(sValue);
    }



	public String CURSOR()
	{
                return (String)mvarFields.get("CURSOR").getValue(false);
	}

	public void ReSet_CURSOR(String sValue)
	{
		mvarFields.get("CURSOR").setValue(sValue);
	}



    public void Set_CURSOR(String sValue)
    {
    	mvarFields.get("CURSOR").setValue(sValue);
    }



    public String Get_D_ORDEM(int iIndex)
    {
	return (String) mvarFields.get("D_ORDEM" + iIndex).getValue(false);
    }
    
    public void Set_D_ORDEM(String sValue, int iIndex)
    {
    	mvarFields.get("D_ORDEM" + iIndex).setValue(sValue);
    }



    public String Get_D_ALINEA(int iIndex)
    {
	return (String) mvarFields.get("D_ALINEA" + iIndex).getValue(false);
    }
    
    public void Set_D_ALINEA(String sValue, int iIndex)
    {
    	mvarFields.get("D_ALINEA" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCRICAO(int iIndex)
    {
	return (String) mvarFields.get("D_DESCRICAO" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCRICAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCRICAO" + iIndex).setValue(sValue);
    }



    public String Get_D_TIPO(int iIndex)
    {
	return (String) mvarFields.get("D_TIPO" + iIndex).getValue(false);
    }
    
    public void Set_D_TIPO(String sValue, int iIndex)
    {
    	mvarFields.get("D_TIPO" + iIndex).setValue(sValue);
    }



    public String Get_D_LABELCOL1(int iIndex)
    {
	return (String) mvarFields.get("D_LABELCOL1" + iIndex).getValue(false);
    }
    
    public void Set_D_LABELCOL1(String sValue, int iIndex)
    {
    	mvarFields.get("D_LABELCOL1" + iIndex).setValue(sValue);
    }



    public String Get_D_COL1VISIVEL(int iIndex)
    {
	return (String) mvarFields.get("D_COL1VISIVEL" + iIndex).getValue(false);
    }
    
    public void Set_D_COL1VISIVEL(String sValue, int iIndex)
    {
    	mvarFields.get("D_COL1VISIVEL" + iIndex).setValue(sValue);
    }



    public String Get_D_VALCOL1(int iIndex)
    {
	return (String) mvarFields.get("D_VALCOL1" + iIndex).getValue(false);
    }
    
    public void Set_D_VALCOL1(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALCOL1" + iIndex).setValue(sValue);
    }



    public String Get_D_LABELCOL2(int iIndex)
    {
	return (String) mvarFields.get("D_LABELCOL2" + iIndex).getValue(false);
    }
    
    public void Set_D_LABELCOL2(String sValue, int iIndex)
    {
    	mvarFields.get("D_LABELCOL2" + iIndex).setValue(sValue);
    }



    public String Get_D_COL2VISIVEL(int iIndex)
    {
	return (String) mvarFields.get("D_COL2VISIVEL" + iIndex).getValue(false);
    }
    
    public void Set_D_COL2VISIVEL(String sValue, int iIndex)
    {
    	mvarFields.get("D_COL2VISIVEL" + iIndex).setValue(sValue);
    }



    public String Get_D_VALCOL2(int iIndex)
    {
	return (String) mvarFields.get("D_VALCOL2" + iIndex).getValue(false);
    }
    
    public void Set_D_VALCOL2(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALCOL2" + iIndex).setValue(sValue);
    }



    public String Get_D_LABELCOL3(int iIndex)
    {
	return (String) mvarFields.get("D_LABELCOL3" + iIndex).getValue(false);
    }
    
    public void Set_D_LABELCOL3(String sValue, int iIndex)
    {
    	mvarFields.get("D_LABELCOL3" + iIndex).setValue(sValue);
    }



    public String Get_D_COL3VISIVEL(int iIndex)
    {
	return (String) mvarFields.get("D_COL3VISIVEL" + iIndex).getValue(false);
    }
    
    public void Set_D_COL3VISIVEL(String sValue, int iIndex)
    {
    	mvarFields.get("D_COL3VISIVEL" + iIndex).setValue(sValue);
    }



    public String Get_D_VALCOL3(int iIndex)
    {
	return (String) mvarFields.get("D_VALCOL3" + iIndex).getValue(false);
    }
    
    public void Set_D_VALCOL3(String sValue, int iIndex)
    {
    	mvarFields.get("D_VALCOL3" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 54;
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

	    if(VERSAO_ERROR().HasError())
	    {
	        cCol.add(VERSAO_ERROR());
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

	    sXML.append("<IDTIPOIND_PAG>" + IDTIPOIND_PAG() + "</IDTIPOIND_PAG>");

	    sXML.append("<ORDEM_PAG>" + ORDEM_PAG() + "</ORDEM_PAG>");

	    sXML.append("<CIF>" + CIF() + "</CIF>");

	    sXML.append("<EXERCICIO>" + EXERCICIO() + "</EXERCICIO>");

	    sXML.append("<VERSAO>" + VERSAO() + "</VERSAO>");

	    sXML.append("<CTIPO>" + CTIPO() + "</CTIPO>");

	    sXML.append("<NOME>" + NOME() + "</NOME>");

	    sXML.append("<CAE>" + CAE() + "</CAE>");

	    sXML.append("<NUIT>" + NUIT() + "</NUIT>");

	    sXML.append("<CURSOR>" + CURSOR() + "</CURSOR>");

	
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
	    		sXML.append("<D_ORDEM><![CDATA[" + (String)mvarFields.get("D_ORDEM" + iCount).getValue(false) + "]]></D_ORDEM>");

	    		sXML.append("<D_ALINEA><![CDATA[" + (String)mvarFields.get("D_ALINEA" + iCount).getValue(false) + "]]></D_ALINEA>");

	    		sXML.append("<D_DESCRICAO><![CDATA[" + (String)mvarFields.get("D_DESCRICAO" + iCount).getValue(false) + "]]></D_DESCRICAO>");

	    		sXML.append("<D_TIPO><![CDATA[" + (String)mvarFields.get("D_TIPO" + iCount).getValue(false) + "]]></D_TIPO>");

	    		sXML.append("<D_LABELCOL1><![CDATA[" + (String)mvarFields.get("D_LABELCOL1" + iCount).getValue(false) + "]]></D_LABELCOL1>");

	    		sXML.append("<D_COL1VISIVEL><![CDATA[" + (String)mvarFields.get("D_COL1VISIVEL" + iCount).getValue(false) + "]]></D_COL1VISIVEL>");

	    		sXML.append("<D_VALCOL1><![CDATA[" + (String)mvarFields.get("D_VALCOL1" + iCount).getValue(false) + "]]></D_VALCOL1>");

	    		sXML.append("<D_LABELCOL2><![CDATA[" + (String)mvarFields.get("D_LABELCOL2" + iCount).getValue(false) + "]]></D_LABELCOL2>");

	    		sXML.append("<D_COL2VISIVEL><![CDATA[" + (String)mvarFields.get("D_COL2VISIVEL" + iCount).getValue(false) + "]]></D_COL2VISIVEL>");

	    		sXML.append("<D_VALCOL2><![CDATA[" + (String)mvarFields.get("D_VALCOL2" + iCount).getValue(false) + "]]></D_VALCOL2>");

	    		sXML.append("<D_LABELCOL3><![CDATA[" + (String)mvarFields.get("D_LABELCOL3" + iCount).getValue(false) + "]]></D_LABELCOL3>");

	    		sXML.append("<D_COL3VISIVEL><![CDATA[" + (String)mvarFields.get("D_COL3VISIVEL" + iCount).getValue(false) + "]]></D_COL3VISIVEL>");

	    		sXML.append("<D_VALCOL3><![CDATA[" + (String)mvarFields.get("D_VALCOL3" + iCount).getValue(false) + "]]></D_VALCOL3>");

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

