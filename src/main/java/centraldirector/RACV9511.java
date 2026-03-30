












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

public class RACV9511
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV9511(SubFormatENum cSep)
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
        mvarFields.put("IDAUDIT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDAUDIT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDAUDIT-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("EXERCICIO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAORVA-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAORVA-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAORVA-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAORVA-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAODF-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAODF-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("VERSAODF-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("VERSAODF-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("XNUC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVEELECT-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVEELECT-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVEELECT-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVEELECT-DESC", cMyType);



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
        
        mvarFields.put("IDAUDIT", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAORVA", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAODF", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVEELECT", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NCAMPO_PAG", cMyType);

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


	public ErrorItem IDAUDIT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDAUDIT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDAUDIT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDAUDIT", (String) mvarFields.get("IDAUDIT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDAUDIT-MSG").getValue(false)), (String) mvarFields.get("IDAUDIT-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDAUDIT()
	{
                return (String) mvarFields.get("IDAUDIT").getValue(false);
	}

	public void ReSet_IDAUDIT(String sValue)
	{
		mvarFields.get("IDAUDIT").setValue(sValue);
	}


    public void Set_IDAUDIT(String sValue)
    {
    	mvarFields.get("IDAUDIT").setValue(sValue);
    }
    
    public void Set_IDAUDIT_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDAUDIT-S").setValue(sAux);
    	mvarFields.get("IDAUDIT-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDAUDIT-MSG").setValue(sMessage);
		mvarFields.get("IDAUDIT-DESC").setValue(sErrorDescription);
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


	public ErrorItem VERSAORVA_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("VERSAORVA-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("VERSAORVA-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("VERSAORVA", (String) mvarFields.get("VERSAORVA-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("VERSAORVA-MSG").getValue(false)), (String) mvarFields.get("VERSAORVA-DESC").getValue(false), "");

                return cError;
	}
	
	public String VERSAORVA()
	{
                return (String) mvarFields.get("VERSAORVA").getValue(false);
	}

	public void ReSet_VERSAORVA(String sValue)
	{
		mvarFields.get("VERSAORVA").setValue(sValue);
	}


    public void Set_VERSAORVA(String sValue)
    {
    	mvarFields.get("VERSAORVA").setValue(sValue);
    }
    
    public void Set_VERSAORVA_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("VERSAORVA-S").setValue(sAux);
    	mvarFields.get("VERSAORVA-CAPLIC").setValue(sAplication);
    	mvarFields.get("VERSAORVA-MSG").setValue(sMessage);
		mvarFields.get("VERSAORVA-DESC").setValue(sErrorDescription);
    }


	public ErrorItem VERSAODF_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("VERSAODF-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("VERSAODF-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("VERSAODF", (String) mvarFields.get("VERSAODF-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("VERSAODF-MSG").getValue(false)), (String) mvarFields.get("VERSAODF-DESC").getValue(false), "");

                return cError;
	}
	
	public String VERSAODF()
	{
                return (String) mvarFields.get("VERSAODF").getValue(false);
	}

	public void ReSet_VERSAODF(String sValue)
	{
		mvarFields.get("VERSAODF").setValue(sValue);
	}


    public void Set_VERSAODF(String sValue)
    {
    	mvarFields.get("VERSAODF").setValue(sValue);
    }
    
    public void Set_VERSAODF_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("VERSAODF-S").setValue(sAux);
    	mvarFields.get("VERSAODF-CAPLIC").setValue(sAplication);
    	mvarFields.get("VERSAODF-MSG").setValue(sMessage);
		mvarFields.get("VERSAODF-DESC").setValue(sErrorDescription);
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


	public ErrorItem CHAVEELECT_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVEELECT-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVEELECT-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVEELECT", (String) mvarFields.get("CHAVEELECT-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVEELECT-MSG").getValue(false)), (String) mvarFields.get("CHAVEELECT-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVEELECT()
	{
                return (String) mvarFields.get("CHAVEELECT").getValue(false);
	}

	public void ReSet_CHAVEELECT(String sValue)
	{
		mvarFields.get("CHAVEELECT").setValue(sValue);
	}


    public void Set_CHAVEELECT(String sValue)
    {
    	mvarFields.get("CHAVEELECT").setValue(sValue);
    }
    
    public void Set_CHAVEELECT_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CHAVEELECT-S").setValue(sAux);
    	mvarFields.get("CHAVEELECT-CAPLIC").setValue(sAplication);
    	mvarFields.get("CHAVEELECT-MSG").setValue(sMessage);
		mvarFields.get("CHAVEELECT-DESC").setValue(sErrorDescription);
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

	    if(IDAUDIT_ERROR().HasError())
	    {
	        cCol.add(IDAUDIT_ERROR());
	    }

	    if(IDGR_ERROR().HasError())
	    {
	        cCol.add(IDGR_ERROR());
	    }

	    if(EXERCICIO_ERROR().HasError())
	    {
	        cCol.add(EXERCICIO_ERROR());
	    }

	    if(VERSAORVA_ERROR().HasError())
	    {
	        cCol.add(VERSAORVA_ERROR());
	    }

	    if(VERSAODF_ERROR().HasError())
	    {
	        cCol.add(VERSAODF_ERROR());
	    }

	    if(XNUC_ERROR().HasError())
	    {
	        cCol.add(XNUC_ERROR());
	    }

	    if(CHAVEELECT_ERROR().HasError())
	    {
	        cCol.add(CHAVEELECT_ERROR());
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

	    sXML.append("<IDAUDIT>" + IDAUDIT() + "</IDAUDIT>");

	    sXML.append("<IDGR>" + IDGR() + "</IDGR>");

	    sXML.append("<EXERCICIO>" + EXERCICIO() + "</EXERCICIO>");

	    sXML.append("<VERSAORVA>" + VERSAORVA() + "</VERSAORVA>");

	    sXML.append("<VERSAODF>" + VERSAODF() + "</VERSAODF>");

	    sXML.append("<XNUC>" + XNUC() + "</XNUC>");

	    sXML.append("<CHAVEELECT>" + CHAVEELECT() + "</CHAVEELECT>");

	    sXML.append("<NCAMPO_PAG>" + NCAMPO_PAG() + "</NCAMPO_PAG>");

	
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

