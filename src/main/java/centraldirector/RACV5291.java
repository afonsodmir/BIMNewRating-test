




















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

public class RACV5291
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV5291(SubFormatENum cSep)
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



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDCOMENT_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDCOMENT_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDCOMENT_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDCOMENT_PAG-DESC", cMyType);



















        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(7, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDCOMENT_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 12; iCount++)
{
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDCOMENT" + iCount, cMyType);
            cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NOME_ORIGINAL" + iCount, cMyType);
            cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NOME_SERVIDOR" + iCount, cMyType);
            cMyType = new MyType(255, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NOME_DIGITA" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_USER_BALCAO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_CPROCESSO" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_HTIMEST" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDTIPODOC" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GTIPODOC" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_INDOBRIG" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IBOTUPLOAD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IBOTUPLOAD_RD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IBOTADICIONAR" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IBOTADICIONAR_RD" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IBOTELIMINAR" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_IBOTELIMINAR_RD" + iCount, cMyType);
            cMyType = new MyType(30, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCESTADO" + iCount, cMyType);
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


	public ErrorItem IDCOMENT_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDCOMENT_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDCOMENT_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDCOMENT_PAG", (String) mvarFields.get("IDCOMENT_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDCOMENT_PAG-MSG").getValue(false)), (String) mvarFields.get("IDCOMENT_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDCOMENT_PAG()
	{
                return (String) mvarFields.get("IDCOMENT_PAG").getValue(false);
	}

	public void ReSet_IDCOMENT_PAG(String sValue)
	{
		mvarFields.get("IDCOMENT_PAG").setValue(sValue);
	}


    public void Set_IDCOMENT_PAG(String sValue)
    {
    	mvarFields.get("IDCOMENT_PAG").setValue(sValue);
    }
    
    public void Set_IDCOMENT_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDCOMENT_PAG-S").setValue(sAux);
    	mvarFields.get("IDCOMENT_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDCOMENT_PAG-MSG").setValue(sMessage);
		mvarFields.get("IDCOMENT_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_IDCOMENT(int iIndex)
    {
	return (String) mvarFields.get("D_IDCOMENT" + iIndex).getValue(false);
    }
    
    public void Set_D_IDCOMENT(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDCOMENT" + iIndex).setValue(sValue);
    }



    public String Get_D_NOME_ORIGINAL(int iIndex)
    {
	return (String) mvarFields.get("D_NOME_ORIGINAL" + iIndex).getValue(false);
    }
    
    public void Set_D_NOME_ORIGINAL(String sValue, int iIndex)
    {
    	mvarFields.get("D_NOME_ORIGINAL" + iIndex).setValue(sValue);
    }



    public String Get_D_NOME_SERVIDOR(int iIndex)
    {
	return (String) mvarFields.get("D_NOME_SERVIDOR" + iIndex).getValue(false);
    }
    
    public void Set_D_NOME_SERVIDOR(String sValue, int iIndex)
    {
    	mvarFields.get("D_NOME_SERVIDOR" + iIndex).setValue(sValue);
    }



    public String Get_D_NOME_DIGITA(int iIndex)
    {
	return (String) mvarFields.get("D_NOME_DIGITA" + iIndex).getValue(false);
    }
    
    public void Set_D_NOME_DIGITA(String sValue, int iIndex)
    {
    	mvarFields.get("D_NOME_DIGITA" + iIndex).setValue(sValue);
    }



    public String Get_D_USER_BALCAO(int iIndex)
    {
	return (String) mvarFields.get("D_USER_BALCAO" + iIndex).getValue(false);
    }
    
    public void Set_D_USER_BALCAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_USER_BALCAO" + iIndex).setValue(sValue);
    }



    public String Get_D_CPROCESSO(int iIndex)
    {
	return (String) mvarFields.get("D_CPROCESSO" + iIndex).getValue(false);
    }
    
    public void Set_D_CPROCESSO(String sValue, int iIndex)
    {
    	mvarFields.get("D_CPROCESSO" + iIndex).setValue(sValue);
    }



    public String Get_D_HTIMEST(int iIndex)
    {
	return (String) mvarFields.get("D_HTIMEST" + iIndex).getValue(false);
    }
    
    public void Set_D_HTIMEST(String sValue, int iIndex)
    {
    	mvarFields.get("D_HTIMEST" + iIndex).setValue(sValue);
    }



    public String Get_D_IDTIPODOC(int iIndex)
    {
	return (String) mvarFields.get("D_IDTIPODOC" + iIndex).getValue(false);
    }
    
    public void Set_D_IDTIPODOC(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDTIPODOC" + iIndex).setValue(sValue);
    }



    public String Get_D_GTIPODOC(int iIndex)
    {
	return (String) mvarFields.get("D_GTIPODOC" + iIndex).getValue(false);
    }
    
    public void Set_D_GTIPODOC(String sValue, int iIndex)
    {
    	mvarFields.get("D_GTIPODOC" + iIndex).setValue(sValue);
    }



    public String Get_D_INDOBRIG(int iIndex)
    {
	return (String) mvarFields.get("D_INDOBRIG" + iIndex).getValue(false);
    }
    
    public void Set_D_INDOBRIG(String sValue, int iIndex)
    {
    	mvarFields.get("D_INDOBRIG" + iIndex).setValue(sValue);
    }



    public String Get_D_IBOTUPLOAD(int iIndex)
    {
	return (String) mvarFields.get("D_IBOTUPLOAD" + iIndex).getValue(false);
    }
    
    public void Set_D_IBOTUPLOAD(String sValue, int iIndex)
    {
    	mvarFields.get("D_IBOTUPLOAD" + iIndex).setValue(sValue);
    }



    public String Get_D_IBOTUPLOAD_RD(int iIndex)
    {
	return (String) mvarFields.get("D_IBOTUPLOAD_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_IBOTUPLOAD_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_IBOTUPLOAD_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_IBOTADICIONAR(int iIndex)
    {
	return (String) mvarFields.get("D_IBOTADICIONAR" + iIndex).getValue(false);
    }
    
    public void Set_D_IBOTADICIONAR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IBOTADICIONAR" + iIndex).setValue(sValue);
    }



    public String Get_D_IBOTADICIONAR_RD(int iIndex)
    {
	return (String) mvarFields.get("D_IBOTADICIONAR_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_IBOTADICIONAR_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_IBOTADICIONAR_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_IBOTELIMINAR(int iIndex)
    {
	return (String) mvarFields.get("D_IBOTELIMINAR" + iIndex).getValue(false);
    }
    
    public void Set_D_IBOTELIMINAR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IBOTELIMINAR" + iIndex).setValue(sValue);
    }



    public String Get_D_IBOTELIMINAR_RD(int iIndex)
    {
	return (String) mvarFields.get("D_IBOTELIMINAR_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_IBOTELIMINAR_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_IBOTELIMINAR_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCESTADO(int iIndex)
    {
	return (String) mvarFields.get("D_DESCESTADO" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCESTADO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCESTADO" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 12;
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

	    if(IDCOMENT_PAG_ERROR().HasError())
	    {
	        cCol.add(IDCOMENT_PAG_ERROR());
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

	    sXML.append("<EXERCICIO>" + EXERCICIO() + "</EXERCICIO>");

	    sXML.append("<VERSAO>" + VERSAO() + "</VERSAO>");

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

	    		sXML.append("<D_NOME_ORIGINAL><![CDATA[" + (String)mvarFields.get("D_NOME_ORIGINAL" + iCount).getValue(false) + "]]></D_NOME_ORIGINAL>");

	    		sXML.append("<D_NOME_SERVIDOR><![CDATA[" + (String)mvarFields.get("D_NOME_SERVIDOR" + iCount).getValue(false) + "]]></D_NOME_SERVIDOR>");

	    		sXML.append("<D_NOME_DIGITA><![CDATA[" + (String)mvarFields.get("D_NOME_DIGITA" + iCount).getValue(false) + "]]></D_NOME_DIGITA>");

	    		sXML.append("<D_USER_BALCAO><![CDATA[" + (String)mvarFields.get("D_USER_BALCAO" + iCount).getValue(false) + "]]></D_USER_BALCAO>");

	    		sXML.append("<D_CPROCESSO><![CDATA[" + (String)mvarFields.get("D_CPROCESSO" + iCount).getValue(false) + "]]></D_CPROCESSO>");

	    		sXML.append("<D_HTIMEST><![CDATA[" + (String)mvarFields.get("D_HTIMEST" + iCount).getValue(false) + "]]></D_HTIMEST>");

	    		sXML.append("<D_IDTIPODOC><![CDATA[" + (String)mvarFields.get("D_IDTIPODOC" + iCount).getValue(false) + "]]></D_IDTIPODOC>");

	    		sXML.append("<D_GTIPODOC><![CDATA[" + (String)mvarFields.get("D_GTIPODOC" + iCount).getValue(false) + "]]></D_GTIPODOC>");

	    		sXML.append("<D_INDOBRIG><![CDATA[" + (String)mvarFields.get("D_INDOBRIG" + iCount).getValue(false) + "]]></D_INDOBRIG>");

	    		sXML.append("<D_IBOTUPLOAD><![CDATA[" + (String)mvarFields.get("D_IBOTUPLOAD" + iCount).getValue(false) + "]]></D_IBOTUPLOAD>");

	    		sXML.append("<D_IBOTUPLOAD_RD><![CDATA[" + (String)mvarFields.get("D_IBOTUPLOAD_RD" + iCount).getValue(false) + "]]></D_IBOTUPLOAD_RD>");

	    		sXML.append("<D_IBOTADICIONAR><![CDATA[" + (String)mvarFields.get("D_IBOTADICIONAR" + iCount).getValue(false) + "]]></D_IBOTADICIONAR>");

	    		sXML.append("<D_IBOTADICIONAR_RD><![CDATA[" + (String)mvarFields.get("D_IBOTADICIONAR_RD" + iCount).getValue(false) + "]]></D_IBOTADICIONAR_RD>");

	    		sXML.append("<D_IBOTELIMINAR><![CDATA[" + (String)mvarFields.get("D_IBOTELIMINAR" + iCount).getValue(false) + "]]></D_IBOTELIMINAR>");

	    		sXML.append("<D_IBOTELIMINAR_RD><![CDATA[" + (String)mvarFields.get("D_IBOTELIMINAR_RD" + iCount).getValue(false) + "]]></D_IBOTELIMINAR_RD>");

	    		sXML.append("<D_DESCESTADO><![CDATA[" + (String)mvarFields.get("D_DESCESTADO" + iCount).getValue(false) + "]]></D_DESCESTADO>");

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

