

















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

public class RACV9591
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV9591(SubFormatENum cSep)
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
        mvarFields.put("XNUC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("XNUC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GrupoAccoes-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TipoAccoes-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TipoAccoes-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TipoAccoes-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TipoAccoes-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT_PAG-DESC", cMyType);













        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GrupoAccoes", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TipoAccoes", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMIN", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTACCAOMAX", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDAUDIT_PAG", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 30; iCount++)
{
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDAUDIT" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CIF" + iCount, cMyType);
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_EXERCICIO" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAORVA" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_VERSAODF" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDGR" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTHORA" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTHORA_RD" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUC" + iCount, cMyType);
            cMyType = new MyType(130, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ACCAO" + iCount, cMyType);
            cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CHAVEELECT" + iCount, cMyType);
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


	public ErrorItem XNUC_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("XNUC-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("XNUC-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("XNUC", (String) mvarFields.get("XNUC-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("XNUC-MSG").getValue(false)), (String) mvarFields.get("XNUC-DESC").getValue(false), "");

                return cError;
	}
	
	public String XNUC()
	{
                return (String) mvarFields.get("XNUC").getValue(false);
	}

	public void ReSet_XNUC(String sValue)
	{
		mvarFields.get("XNUC").setValue(sValue);
	}


    public void Set_XNUC(String sValue)
    {
    	mvarFields.get("XNUC").setValue(sValue);
    }
    
    public void Set_XNUC_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("XNUC-S").setValue(sAux);
    	mvarFields.get("XNUC-CAPLIC").setValue(sAplication);
    	mvarFields.get("XNUC-MSG").setValue(sMessage);
		mvarFields.get("XNUC-DESC").setValue(sErrorDescription);
    }


	public ErrorItem GrupoAccoes_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("GrupoAccoes-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("GrupoAccoes-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("GrupoAccoes", (String) mvarFields.get("GrupoAccoes-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("GrupoAccoes-MSG").getValue(false)), (String) mvarFields.get("GrupoAccoes-DESC").getValue(false), "");

                return cError;
	}
	
	public String GrupoAccoes()
	{
                return (String) mvarFields.get("GrupoAccoes").getValue(false);
	}

	public void ReSet_GrupoAccoes(String sValue)
	{
		mvarFields.get("GrupoAccoes").setValue(sValue);
	}


    public void Set_GrupoAccoes(String sValue)
    {
    	mvarFields.get("GrupoAccoes").setValue(sValue);
    }
    
    public void Set_GrupoAccoes_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("GrupoAccoes-S").setValue(sAux);
    	mvarFields.get("GrupoAccoes-CAPLIC").setValue(sAplication);
    	mvarFields.get("GrupoAccoes-MSG").setValue(sMessage);
		mvarFields.get("GrupoAccoes-DESC").setValue(sErrorDescription);
    }


	public ErrorItem TipoAccoes_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TipoAccoes-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TipoAccoes-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TipoAccoes", (String) mvarFields.get("TipoAccoes-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TipoAccoes-MSG").getValue(false)), (String) mvarFields.get("TipoAccoes-DESC").getValue(false), "");

                return cError;
	}
	
	public String TipoAccoes()
	{
                return (String) mvarFields.get("TipoAccoes").getValue(false);
	}

	public void ReSet_TipoAccoes(String sValue)
	{
		mvarFields.get("TipoAccoes").setValue(sValue);
	}


    public void Set_TipoAccoes(String sValue)
    {
    	mvarFields.get("TipoAccoes").setValue(sValue);
    }
    
    public void Set_TipoAccoes_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("TipoAccoes-S").setValue(sAux);
    	mvarFields.get("TipoAccoes-CAPLIC").setValue(sAplication);
    	mvarFields.get("TipoAccoes-MSG").setValue(sMessage);
		mvarFields.get("TipoAccoes-DESC").setValue(sErrorDescription);
    }


	public ErrorItem DTACCAOMIN_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTACCAOMIN-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTACCAOMIN-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTACCAOMIN", (String) mvarFields.get("DTACCAOMIN-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTACCAOMIN-MSG").getValue(false)), (String) mvarFields.get("DTACCAOMIN-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTACCAOMIN()
	{
                return (String) mvarFields.get("DTACCAOMIN").getValue(false);
	}

	public void ReSet_DTACCAOMIN(String sValue)
	{
		mvarFields.get("DTACCAOMIN").setValue(sValue);
	}


    public void Set_DTACCAOMIN(String sValue)
    {
    	mvarFields.get("DTACCAOMIN").setValue(sValue);
    }
    
    public void Set_DTACCAOMIN_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTACCAOMIN-S").setValue(sAux);
    	mvarFields.get("DTACCAOMIN-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTACCAOMIN-MSG").setValue(sMessage);
		mvarFields.get("DTACCAOMIN-DESC").setValue(sErrorDescription);
    }


	public ErrorItem DTACCAOMAX_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTACCAOMAX-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTACCAOMAX-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTACCAOMAX", (String) mvarFields.get("DTACCAOMAX-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTACCAOMAX-MSG").getValue(false)), (String) mvarFields.get("DTACCAOMAX-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTACCAOMAX()
	{
                return (String) mvarFields.get("DTACCAOMAX").getValue(false);
	}

	public void ReSet_DTACCAOMAX(String sValue)
	{
		mvarFields.get("DTACCAOMAX").setValue(sValue);
	}


    public void Set_DTACCAOMAX(String sValue)
    {
    	mvarFields.get("DTACCAOMAX").setValue(sValue);
    }
    
    public void Set_DTACCAOMAX_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTACCAOMAX-S").setValue(sAux);
    	mvarFields.get("DTACCAOMAX-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTACCAOMAX-MSG").setValue(sMessage);
		mvarFields.get("DTACCAOMAX-DESC").setValue(sErrorDescription);
    }


	public ErrorItem IDAUDIT_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDAUDIT_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDAUDIT_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDAUDIT_PAG", (String) mvarFields.get("IDAUDIT_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDAUDIT_PAG-MSG").getValue(false)), (String) mvarFields.get("IDAUDIT_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDAUDIT_PAG()
	{
                return (String) mvarFields.get("IDAUDIT_PAG").getValue(false);
	}

	public void ReSet_IDAUDIT_PAG(String sValue)
	{
		mvarFields.get("IDAUDIT_PAG").setValue(sValue);
	}


    public void Set_IDAUDIT_PAG(String sValue)
    {
    	mvarFields.get("IDAUDIT_PAG").setValue(sValue);
    }
    
    public void Set_IDAUDIT_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDAUDIT_PAG-S").setValue(sAux);
    	mvarFields.get("IDAUDIT_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDAUDIT_PAG-MSG").setValue(sMessage);
		mvarFields.get("IDAUDIT_PAG-DESC").setValue(sErrorDescription);
    }



    public String Get_D_IDAUDIT(int iIndex)
    {
	return (String) mvarFields.get("D_IDAUDIT" + iIndex).getValue(false);
    }
    
    public void Set_D_IDAUDIT(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDAUDIT" + iIndex).setValue(sValue);
    }



    public String Get_D_CIF(int iIndex)
    {
	return (String) mvarFields.get("D_CIF" + iIndex).getValue(false);
    }
    
    public void Set_D_CIF(String sValue, int iIndex)
    {
    	mvarFields.get("D_CIF" + iIndex).setValue(sValue);
    }



    public String Get_D_EXERCICIO(int iIndex)
    {
	return (String) mvarFields.get("D_EXERCICIO" + iIndex).getValue(false);
    }
    
    public void Set_D_EXERCICIO(String sValue, int iIndex)
    {
    	mvarFields.get("D_EXERCICIO" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAORVA(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAORVA" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAORVA(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAORVA" + iIndex).setValue(sValue);
    }



    public String Get_D_VERSAODF(int iIndex)
    {
	return (String) mvarFields.get("D_VERSAODF" + iIndex).getValue(false);
    }
    
    public void Set_D_VERSAODF(String sValue, int iIndex)
    {
    	mvarFields.get("D_VERSAODF" + iIndex).setValue(sValue);
    }



    public String Get_D_IDGR(int iIndex)
    {
	return (String) mvarFields.get("D_IDGR" + iIndex).getValue(false);
    }
    
    public void Set_D_IDGR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDGR" + iIndex).setValue(sValue);
    }



    public String Get_D_DTHORA(int iIndex)
    {
	return (String) mvarFields.get("D_DTHORA" + iIndex).getValue(false);
    }
    
    public void Set_D_DTHORA(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTHORA" + iIndex).setValue(sValue);
    }



    public String Get_D_DTHORA_RD(int iIndex)
    {
	return (String) mvarFields.get("D_DTHORA_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_DTHORA_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTHORA_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUC(int iIndex)
    {
	return (String) mvarFields.get("D_XNUC" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUC(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUC" + iIndex).setValue(sValue);
    }



    public String Get_D_ACCAO(int iIndex)
    {
	return (String) mvarFields.get("D_ACCAO" + iIndex).getValue(false);
    }
    
    public void Set_D_ACCAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_ACCAO" + iIndex).setValue(sValue);
    }



    public String Get_D_CHAVEELECT(int iIndex)
    {
	return (String) mvarFields.get("D_CHAVEELECT" + iIndex).getValue(false);
    }
    
    public void Set_D_CHAVEELECT(String sValue, int iIndex)
    {
    	mvarFields.get("D_CHAVEELECT" + iIndex).setValue(sValue);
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

	    if(XNUC_ERROR().HasError())
	    {
	        cCol.add(XNUC_ERROR());
	    }

	    if(GrupoAccoes_ERROR().HasError())
	    {
	        cCol.add(GrupoAccoes_ERROR());
	    }

	    if(TipoAccoes_ERROR().HasError())
	    {
	        cCol.add(TipoAccoes_ERROR());
	    }

	    if(DTACCAOMIN_ERROR().HasError())
	    {
	        cCol.add(DTACCAOMIN_ERROR());
	    }

	    if(DTACCAOMAX_ERROR().HasError())
	    {
	        cCol.add(DTACCAOMAX_ERROR());
	    }

	    if(IDAUDIT_PAG_ERROR().HasError())
	    {
	        cCol.add(IDAUDIT_PAG_ERROR());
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

	    sXML.append("<XNUC>" + XNUC() + "</XNUC>");

	    sXML.append("<GrupoAccoes>" + GrupoAccoes() + "</GrupoAccoes>");

	    sXML.append("<TipoAccoes>" + TipoAccoes() + "</TipoAccoes>");

	    sXML.append("<DTACCAOMIN>" + DTACCAOMIN() + "</DTACCAOMIN>");

	    sXML.append("<DTACCAOMAX>" + DTACCAOMAX() + "</DTACCAOMAX>");

	    sXML.append("<IDAUDIT_PAG>" + IDAUDIT_PAG() + "</IDAUDIT_PAG>");

	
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
	    		sXML.append("<D_IDAUDIT><![CDATA[" + (String)mvarFields.get("D_IDAUDIT" + iCount).getValue(false) + "]]></D_IDAUDIT>");

	    		sXML.append("<D_CIF><![CDATA[" + (String)mvarFields.get("D_CIF" + iCount).getValue(false) + "]]></D_CIF>");

	    		sXML.append("<D_EXERCICIO><![CDATA[" + (String)mvarFields.get("D_EXERCICIO" + iCount).getValue(false) + "]]></D_EXERCICIO>");

	    		sXML.append("<D_VERSAORVA><![CDATA[" + (String)mvarFields.get("D_VERSAORVA" + iCount).getValue(false) + "]]></D_VERSAORVA>");

	    		sXML.append("<D_VERSAODF><![CDATA[" + (String)mvarFields.get("D_VERSAODF" + iCount).getValue(false) + "]]></D_VERSAODF>");

	    		sXML.append("<D_IDGR><![CDATA[" + (String)mvarFields.get("D_IDGR" + iCount).getValue(false) + "]]></D_IDGR>");

	    		sXML.append("<D_DTHORA><![CDATA[" + (String)mvarFields.get("D_DTHORA" + iCount).getValue(false) + "]]></D_DTHORA>");

	    		sXML.append("<D_DTHORA_RD><![CDATA[" + (String)mvarFields.get("D_DTHORA_RD" + iCount).getValue(false) + "]]></D_DTHORA_RD>");

	    		sXML.append("<D_XNUC><![CDATA[" + (String)mvarFields.get("D_XNUC" + iCount).getValue(false) + "]]></D_XNUC>");

	    		sXML.append("<D_ACCAO><![CDATA[" + (String)mvarFields.get("D_ACCAO" + iCount).getValue(false) + "]]></D_ACCAO>");

	    		sXML.append("<D_CHAVEELECT><![CDATA[" + (String)mvarFields.get("D_CHAVEELECT" + iCount).getValue(false) + "]]></D_CHAVEELECT>");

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

