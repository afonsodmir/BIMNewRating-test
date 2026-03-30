

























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

public class RACV4091
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV4091(SubFormatENum cSep)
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
        mvarFields.put("CIF_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CIF_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR_PAG-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEQ_PAG-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TIPOACTIVID-DESC", cMyType);























        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF_PAG", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR_PAG", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("SEQ_PAG", cMyType);

        cMyType = new MyType(2, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("TIPOACTIVID", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 25; iCount++)
{
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDGR" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_SEQ" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CIF" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NOME" + iCount, cMyType);
            cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ACTIVIDADE" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTINICIO" + iCount, cMyType);
            cMyType = new MyType(26, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTFIM" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUCASSIG" + iCount, cMyType);
            cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ESTADO" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDCOMENT" + iCount, cMyType);
            cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SEGMENTO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_CAE" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_SECTOR" + iCount, cMyType);
            cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_GRREVISTO" + iCount, cMyType);
            cMyType = new MyType(35, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCPOPUP" + iCount, cMyType);
            cMyType = new MyType(25, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCBOTAO1" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_BOTAO1_RD" + iCount, cMyType);
            cMyType = new MyType(25, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCBOTAO2" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_BOTAO2_RD" + iCount, cMyType);
            cMyType = new MyType(25, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DESCBOTAO3" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_BOTAO3_RD" + iCount, cMyType);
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


	public ErrorItem SEQ_PAG_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("SEQ_PAG-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("SEQ_PAG-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("SEQ_PAG", (String) mvarFields.get("SEQ_PAG-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("SEQ_PAG-MSG").getValue(false)), (String) mvarFields.get("SEQ_PAG-DESC").getValue(false), "");

                return cError;
	}
	
	public String SEQ_PAG()
	{
                return (String) mvarFields.get("SEQ_PAG").getValue(false);
	}

	public void ReSet_SEQ_PAG(String sValue)
	{
		mvarFields.get("SEQ_PAG").setValue(sValue);
	}


    public void Set_SEQ_PAG(String sValue)
    {
    	mvarFields.get("SEQ_PAG").setValue(sValue);
    }
    
    public void Set_SEQ_PAG_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("SEQ_PAG-S").setValue(sAux);
    	mvarFields.get("SEQ_PAG-CAPLIC").setValue(sAplication);
    	mvarFields.get("SEQ_PAG-MSG").setValue(sMessage);
		mvarFields.get("SEQ_PAG-DESC").setValue(sErrorDescription);
    }


	public ErrorItem TIPOACTIVID_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TIPOACTIVID-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TIPOACTIVID-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TIPOACTIVID", (String) mvarFields.get("TIPOACTIVID-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TIPOACTIVID-MSG").getValue(false)), (String) mvarFields.get("TIPOACTIVID-DESC").getValue(false), "");

                return cError;
	}
	
	public String TIPOACTIVID()
	{
                return (String) mvarFields.get("TIPOACTIVID").getValue(false);
	}

	public void ReSet_TIPOACTIVID(String sValue)
	{
		mvarFields.get("TIPOACTIVID").setValue(sValue);
	}


    public void Set_TIPOACTIVID(String sValue)
    {
    	mvarFields.get("TIPOACTIVID").setValue(sValue);
    }
    
    public void Set_TIPOACTIVID_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("TIPOACTIVID-S").setValue(sAux);
    	mvarFields.get("TIPOACTIVID-CAPLIC").setValue(sAplication);
    	mvarFields.get("TIPOACTIVID-MSG").setValue(sMessage);
		mvarFields.get("TIPOACTIVID-DESC").setValue(sErrorDescription);
    }



    public String Get_D_IDGR(int iIndex)
    {
	return (String) mvarFields.get("D_IDGR" + iIndex).getValue(false);
    }
    
    public void Set_D_IDGR(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDGR" + iIndex).setValue(sValue);
    }



    public String Get_D_SEQ(int iIndex)
    {
	return (String) mvarFields.get("D_SEQ" + iIndex).getValue(false);
    }
    
    public void Set_D_SEQ(String sValue, int iIndex)
    {
    	mvarFields.get("D_SEQ" + iIndex).setValue(sValue);
    }



    public String Get_D_CIF(int iIndex)
    {
	return (String) mvarFields.get("D_CIF" + iIndex).getValue(false);
    }
    
    public void Set_D_CIF(String sValue, int iIndex)
    {
    	mvarFields.get("D_CIF" + iIndex).setValue(sValue);
    }



    public String Get_D_NOME(int iIndex)
    {
	return (String) mvarFields.get("D_NOME" + iIndex).getValue(false);
    }
    
    public void Set_D_NOME(String sValue, int iIndex)
    {
    	mvarFields.get("D_NOME" + iIndex).setValue(sValue);
    }



    public String Get_D_ACTIVIDADE(int iIndex)
    {
	return (String) mvarFields.get("D_ACTIVIDADE" + iIndex).getValue(false);
    }
    
    public void Set_D_ACTIVIDADE(String sValue, int iIndex)
    {
    	mvarFields.get("D_ACTIVIDADE" + iIndex).setValue(sValue);
    }



    public String Get_D_DTINICIO(int iIndex)
    {
	return (String) mvarFields.get("D_DTINICIO" + iIndex).getValue(false);
    }
    
    public void Set_D_DTINICIO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTINICIO" + iIndex).setValue(sValue);
    }



    public String Get_D_DTFIM(int iIndex)
    {
	return (String) mvarFields.get("D_DTFIM" + iIndex).getValue(false);
    }
    
    public void Set_D_DTFIM(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTFIM" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUCASSIG(int iIndex)
    {
	return (String) mvarFields.get("D_XNUCASSIG" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUCASSIG(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUCASSIG" + iIndex).setValue(sValue);
    }



    public String Get_D_ESTADO(int iIndex)
    {
	return (String) mvarFields.get("D_ESTADO" + iIndex).getValue(false);
    }
    
    public void Set_D_ESTADO(String sValue, int iIndex)
    {
    	mvarFields.get("D_ESTADO" + iIndex).setValue(sValue);
    }



    public String Get_D_IDCOMENT(int iIndex)
    {
	return (String) mvarFields.get("D_IDCOMENT" + iIndex).getValue(false);
    }
    
    public void Set_D_IDCOMENT(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDCOMENT" + iIndex).setValue(sValue);
    }



    public String Get_D_SEGMENTO(int iIndex)
    {
	return (String) mvarFields.get("D_SEGMENTO" + iIndex).getValue(false);
    }
    
    public void Set_D_SEGMENTO(String sValue, int iIndex)
    {
    	mvarFields.get("D_SEGMENTO" + iIndex).setValue(sValue);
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



    public String Get_D_GRREVISTO(int iIndex)
    {
	return (String) mvarFields.get("D_GRREVISTO" + iIndex).getValue(false);
    }
    
    public void Set_D_GRREVISTO(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRREVISTO" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCPOPUP(int iIndex)
    {
	return (String) mvarFields.get("D_DESCPOPUP" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCPOPUP(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCPOPUP" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCBOTAO1(int iIndex)
    {
	return (String) mvarFields.get("D_DESCBOTAO1" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCBOTAO1(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCBOTAO1" + iIndex).setValue(sValue);
    }



    public String Get_D_BOTAO1_RD(int iIndex)
    {
	return (String) mvarFields.get("D_BOTAO1_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_BOTAO1_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_BOTAO1_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCBOTAO2(int iIndex)
    {
	return (String) mvarFields.get("D_DESCBOTAO2" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCBOTAO2(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCBOTAO2" + iIndex).setValue(sValue);
    }



    public String Get_D_BOTAO2_RD(int iIndex)
    {
	return (String) mvarFields.get("D_BOTAO2_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_BOTAO2_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_BOTAO2_RD" + iIndex).setValue(sValue);
    }



    public String Get_D_DESCBOTAO3(int iIndex)
    {
	return (String) mvarFields.get("D_DESCBOTAO3" + iIndex).getValue(false);
    }
    
    public void Set_D_DESCBOTAO3(String sValue, int iIndex)
    {
    	mvarFields.get("D_DESCBOTAO3" + iIndex).setValue(sValue);
    }



    public String Get_D_BOTAO3_RD(int iIndex)
    {
	return (String) mvarFields.get("D_BOTAO3_RD" + iIndex).getValue(false);
    }
    
    public void Set_D_BOTAO3_RD(String sValue, int iIndex)
    {
    	mvarFields.get("D_BOTAO3_RD" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 25;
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

	    if(CIF_PAG_ERROR().HasError())
	    {
	        cCol.add(CIF_PAG_ERROR());
	    }

	    if(IDGR_PAG_ERROR().HasError())
	    {
	        cCol.add(IDGR_PAG_ERROR());
	    }

	    if(SEQ_PAG_ERROR().HasError())
	    {
	        cCol.add(SEQ_PAG_ERROR());
	    }

	    if(TIPOACTIVID_ERROR().HasError())
	    {
	        cCol.add(TIPOACTIVID_ERROR());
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

	    sXML.append("<CIF_PAG>" + CIF_PAG() + "</CIF_PAG>");

	    sXML.append("<IDGR_PAG>" + IDGR_PAG() + "</IDGR_PAG>");

	    sXML.append("<SEQ_PAG>" + SEQ_PAG() + "</SEQ_PAG>");

	    sXML.append("<TIPOACTIVID>" + TIPOACTIVID() + "</TIPOACTIVID>");

	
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

	    		sXML.append("<D_SEQ><![CDATA[" + (String)mvarFields.get("D_SEQ" + iCount).getValue(false) + "]]></D_SEQ>");

	    		sXML.append("<D_CIF><![CDATA[" + (String)mvarFields.get("D_CIF" + iCount).getValue(false) + "]]></D_CIF>");

	    		sXML.append("<D_NOME><![CDATA[" + (String)mvarFields.get("D_NOME" + iCount).getValue(false) + "]]></D_NOME>");

	    		sXML.append("<D_ACTIVIDADE><![CDATA[" + (String)mvarFields.get("D_ACTIVIDADE" + iCount).getValue(false) + "]]></D_ACTIVIDADE>");

	    		sXML.append("<D_DTINICIO><![CDATA[" + (String)mvarFields.get("D_DTINICIO" + iCount).getValue(false) + "]]></D_DTINICIO>");

	    		sXML.append("<D_DTFIM><![CDATA[" + (String)mvarFields.get("D_DTFIM" + iCount).getValue(false) + "]]></D_DTFIM>");

	    		sXML.append("<D_XNUCASSIG><![CDATA[" + (String)mvarFields.get("D_XNUCASSIG" + iCount).getValue(false) + "]]></D_XNUCASSIG>");

	    		sXML.append("<D_ESTADO><![CDATA[" + (String)mvarFields.get("D_ESTADO" + iCount).getValue(false) + "]]></D_ESTADO>");

	    		sXML.append("<D_IDCOMENT><![CDATA[" + (String)mvarFields.get("D_IDCOMENT" + iCount).getValue(false) + "]]></D_IDCOMENT>");

	    		sXML.append("<D_SEGMENTO><![CDATA[" + (String)mvarFields.get("D_SEGMENTO" + iCount).getValue(false) + "]]></D_SEGMENTO>");

	    		sXML.append("<D_CAE><![CDATA[" + (String)mvarFields.get("D_CAE" + iCount).getValue(false) + "]]></D_CAE>");

	    		sXML.append("<D_SECTOR><![CDATA[" + (String)mvarFields.get("D_SECTOR" + iCount).getValue(false) + "]]></D_SECTOR>");

	    		sXML.append("<D_GRREVISTO><![CDATA[" + (String)mvarFields.get("D_GRREVISTO" + iCount).getValue(false) + "]]></D_GRREVISTO>");

	    		sXML.append("<D_DESCPOPUP><![CDATA[" + (String)mvarFields.get("D_DESCPOPUP" + iCount).getValue(false) + "]]></D_DESCPOPUP>");

	    		sXML.append("<D_DESCBOTAO1><![CDATA[" + (String)mvarFields.get("D_DESCBOTAO1" + iCount).getValue(false) + "]]></D_DESCBOTAO1>");

	    		sXML.append("<D_BOTAO1_RD><![CDATA[" + (String)mvarFields.get("D_BOTAO1_RD" + iCount).getValue(false) + "]]></D_BOTAO1_RD>");

	    		sXML.append("<D_DESCBOTAO2><![CDATA[" + (String)mvarFields.get("D_DESCBOTAO2" + iCount).getValue(false) + "]]></D_DESCBOTAO2>");

	    		sXML.append("<D_BOTAO2_RD><![CDATA[" + (String)mvarFields.get("D_BOTAO2_RD" + iCount).getValue(false) + "]]></D_BOTAO2_RD>");

	    		sXML.append("<D_DESCBOTAO3><![CDATA[" + (String)mvarFields.get("D_DESCBOTAO3" + iCount).getValue(false) + "]]></D_DESCBOTAO3>");

	    		sXML.append("<D_BOTAO3_RD><![CDATA[" + (String)mvarFields.get("D_BOTAO3_RD" + iCount).getValue(false) + "]]></D_BOTAO3_RD>");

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

