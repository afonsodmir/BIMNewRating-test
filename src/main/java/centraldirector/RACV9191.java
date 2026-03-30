
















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

public class RACV9191
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV9191(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
    	mvarFields = new LinkedHashMap<String, MyType>();



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTINICIO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTINICIO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTINICIO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTINICIO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTFIM-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTFIM-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DTFIM-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTFIM-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDMAPA-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDMAPA-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDMAPA-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDMAPA-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DESCMAPA-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DESCMAPA-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("DESCMAPA-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DESCMAPA-DESC", cMyType);














        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDPEDIDO_PAG", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTINICIO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTFIM", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDMAPA", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DESCMAPA", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 20; iCount++)
{
            cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
            
            mvarFields.put("D_IDPEDIDO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CUSERID" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DPEDIDO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ESTADO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DFICHEIRO" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_NFICHEIRO" + iCount, cMyType);
            cMyType = new MyType(200, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GLINK" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CIFNOME" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_MODELO" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_DTINIPESQ" + iCount, cMyType);
            cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_XNUC" + iCount, cMyType);
            cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_GRPACCOES" + iCount, cMyType);
        }

    }



	public String IDPEDIDO_PAG()
	{
                return (String)mvarFields.get("IDPEDIDO_PAG").getValue(false);
	}

	public void ReSet_IDPEDIDO_PAG(String sValue)
	{
		mvarFields.get("IDPEDIDO_PAG").setValue(sValue);
	}



    public void Set_IDPEDIDO_PAG(String sValue)
    {
    	mvarFields.get("IDPEDIDO_PAG").setValue(sValue);
    }


	public ErrorItem DTINICIO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTINICIO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTINICIO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTINICIO", (String) mvarFields.get("DTINICIO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTINICIO-MSG").getValue(false)), (String) mvarFields.get("DTINICIO-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTINICIO()
	{
                return (String) mvarFields.get("DTINICIO").getValue(false);
	}

	public void ReSet_DTINICIO(String sValue)
	{
		mvarFields.get("DTINICIO").setValue(sValue);
	}


    public void Set_DTINICIO(String sValue)
    {
    	mvarFields.get("DTINICIO").setValue(sValue);
    }
    
    public void Set_DTINICIO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTINICIO-S").setValue(sAux);
    	mvarFields.get("DTINICIO-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTINICIO-MSG").setValue(sMessage);
		mvarFields.get("DTINICIO-DESC").setValue(sErrorDescription);
    }


	public ErrorItem DTFIM_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DTFIM-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DTFIM-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DTFIM", (String) mvarFields.get("DTFIM-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DTFIM-MSG").getValue(false)), (String) mvarFields.get("DTFIM-DESC").getValue(false), "");

                return cError;
	}
	
	public String DTFIM()
	{
                return (String) mvarFields.get("DTFIM").getValue(false);
	}

	public void ReSet_DTFIM(String sValue)
	{
		mvarFields.get("DTFIM").setValue(sValue);
	}


    public void Set_DTFIM(String sValue)
    {
    	mvarFields.get("DTFIM").setValue(sValue);
    }
    
    public void Set_DTFIM_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DTFIM-S").setValue(sAux);
    	mvarFields.get("DTFIM-CAPLIC").setValue(sAplication);
    	mvarFields.get("DTFIM-MSG").setValue(sMessage);
		mvarFields.get("DTFIM-DESC").setValue(sErrorDescription);
    }


	public ErrorItem IDMAPA_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("IDMAPA-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("IDMAPA-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("IDMAPA", (String) mvarFields.get("IDMAPA-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("IDMAPA-MSG").getValue(false)), (String) mvarFields.get("IDMAPA-DESC").getValue(false), "");

                return cError;
	}
	
	public String IDMAPA()
	{
                return (String) mvarFields.get("IDMAPA").getValue(false);
	}

	public void ReSet_IDMAPA(String sValue)
	{
		mvarFields.get("IDMAPA").setValue(sValue);
	}


    public void Set_IDMAPA(String sValue)
    {
    	mvarFields.get("IDMAPA").setValue(sValue);
    }
    
    public void Set_IDMAPA_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("IDMAPA-S").setValue(sAux);
    	mvarFields.get("IDMAPA-CAPLIC").setValue(sAplication);
    	mvarFields.get("IDMAPA-MSG").setValue(sMessage);
		mvarFields.get("IDMAPA-DESC").setValue(sErrorDescription);
    }


	public ErrorItem DESCMAPA_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("DESCMAPA-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("DESCMAPA-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("DESCMAPA", (String) mvarFields.get("DESCMAPA-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("DESCMAPA-MSG").getValue(false)), (String) mvarFields.get("DESCMAPA-DESC").getValue(false), "");

                return cError;
	}
	
	public String DESCMAPA()
	{
                return (String) mvarFields.get("DESCMAPA").getValue(false);
	}

	public void ReSet_DESCMAPA(String sValue)
	{
		mvarFields.get("DESCMAPA").setValue(sValue);
	}


    public void Set_DESCMAPA(String sValue)
    {
    	mvarFields.get("DESCMAPA").setValue(sValue);
    }
    
    public void Set_DESCMAPA_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("DESCMAPA-S").setValue(sAux);
    	mvarFields.get("DESCMAPA-CAPLIC").setValue(sAplication);
    	mvarFields.get("DESCMAPA-MSG").setValue(sMessage);
		mvarFields.get("DESCMAPA-DESC").setValue(sErrorDescription);
    }



    public String Get_D_IDPEDIDO(int iIndex)
    {
	return (String) mvarFields.get("D_IDPEDIDO" + iIndex).getValue(false);
    }
    
    public void Set_D_IDPEDIDO(String sValue, int iIndex)
    {
    	mvarFields.get("D_IDPEDIDO" + iIndex).setValue(sValue);
    }



    public String Get_D_CUSERID(int iIndex)
    {
	return (String) mvarFields.get("D_CUSERID" + iIndex).getValue(false);
    }
    
    public void Set_D_CUSERID(String sValue, int iIndex)
    {
    	mvarFields.get("D_CUSERID" + iIndex).setValue(sValue);
    }



    public String Get_D_DPEDIDO(int iIndex)
    {
	return (String) mvarFields.get("D_DPEDIDO" + iIndex).getValue(false);
    }
    
    public void Set_D_DPEDIDO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DPEDIDO" + iIndex).setValue(sValue);
    }



    public String Get_D_ESTADO(int iIndex)
    {
	return (String) mvarFields.get("D_ESTADO" + iIndex).getValue(false);
    }
    
    public void Set_D_ESTADO(String sValue, int iIndex)
    {
    	mvarFields.get("D_ESTADO" + iIndex).setValue(sValue);
    }



    public String Get_D_DFICHEIRO(int iIndex)
    {
	return (String) mvarFields.get("D_DFICHEIRO" + iIndex).getValue(false);
    }
    
    public void Set_D_DFICHEIRO(String sValue, int iIndex)
    {
    	mvarFields.get("D_DFICHEIRO" + iIndex).setValue(sValue);
    }



    public String Get_D_NFICHEIRO(int iIndex)
    {
	return (String) mvarFields.get("D_NFICHEIRO" + iIndex).getValue(false);
    }
    
    public void Set_D_NFICHEIRO(String sValue, int iIndex)
    {
    	mvarFields.get("D_NFICHEIRO" + iIndex).setValue(sValue);
    }



    public String Get_D_GLINK(int iIndex)
    {
	return (String) mvarFields.get("D_GLINK" + iIndex).getValue(false);
    }
    
    public void Set_D_GLINK(String sValue, int iIndex)
    {
    	mvarFields.get("D_GLINK" + iIndex).setValue(sValue);
    }



    public String Get_D_CIFNOME(int iIndex)
    {
	return (String) mvarFields.get("D_CIFNOME" + iIndex).getValue(false);
    }
    
    public void Set_D_CIFNOME(String sValue, int iIndex)
    {
    	mvarFields.get("D_CIFNOME" + iIndex).setValue(sValue);
    }



    public String Get_D_MODELO(int iIndex)
    {
	return (String) mvarFields.get("D_MODELO" + iIndex).getValue(false);
    }
    
    public void Set_D_MODELO(String sValue, int iIndex)
    {
    	mvarFields.get("D_MODELO" + iIndex).setValue(sValue);
    }



    public String Get_D_DTINIPESQ(int iIndex)
    {
	return (String) mvarFields.get("D_DTINIPESQ" + iIndex).getValue(false);
    }
    
    public void Set_D_DTINIPESQ(String sValue, int iIndex)
    {
    	mvarFields.get("D_DTINIPESQ" + iIndex).setValue(sValue);
    }



    public String Get_D_XNUC(int iIndex)
    {
	return (String) mvarFields.get("D_XNUC" + iIndex).getValue(false);
    }
    
    public void Set_D_XNUC(String sValue, int iIndex)
    {
    	mvarFields.get("D_XNUC" + iIndex).setValue(sValue);
    }



    public String Get_D_GRPACCOES(int iIndex)
    {
	return (String) mvarFields.get("D_GRPACCOES" + iIndex).getValue(false);
    }
    
    public void Set_D_GRPACCOES(String sValue, int iIndex)
    {
    	mvarFields.get("D_GRPACCOES" + iIndex).setValue(sValue);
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


	    if(DTINICIO_ERROR().HasError())
	    {
	        cCol.add(DTINICIO_ERROR());
	    }

	    if(DTFIM_ERROR().HasError())
	    {
	        cCol.add(DTFIM_ERROR());
	    }

	    if(IDMAPA_ERROR().HasError())
	    {
	        cCol.add(IDMAPA_ERROR());
	    }

	    if(DESCMAPA_ERROR().HasError())
	    {
	        cCol.add(DESCMAPA_ERROR());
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

	    sXML.append("<IDPEDIDO_PAG>" + IDPEDIDO_PAG() + "</IDPEDIDO_PAG>");

	    sXML.append("<DTINICIO>" + DTINICIO() + "</DTINICIO>");

	    sXML.append("<DTFIM>" + DTFIM() + "</DTFIM>");

	    sXML.append("<IDMAPA>" + IDMAPA() + "</IDMAPA>");

	    sXML.append("<DESCMAPA>" + DESCMAPA() + "</DESCMAPA>");

	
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
	    		sXML.append("<D_IDPEDIDO><![CDATA[" + (String)mvarFields.get("D_IDPEDIDO" + iCount).getValue(false) + "]]></D_IDPEDIDO>");

	    		sXML.append("<D_CUSERID><![CDATA[" + (String)mvarFields.get("D_CUSERID" + iCount).getValue(false) + "]]></D_CUSERID>");

	    		sXML.append("<D_DPEDIDO><![CDATA[" + (String)mvarFields.get("D_DPEDIDO" + iCount).getValue(false) + "]]></D_DPEDIDO>");

	    		sXML.append("<D_ESTADO><![CDATA[" + (String)mvarFields.get("D_ESTADO" + iCount).getValue(false) + "]]></D_ESTADO>");

	    		sXML.append("<D_DFICHEIRO><![CDATA[" + (String)mvarFields.get("D_DFICHEIRO" + iCount).getValue(false) + "]]></D_DFICHEIRO>");

	    		sXML.append("<D_NFICHEIRO><![CDATA[" + (String)mvarFields.get("D_NFICHEIRO" + iCount).getValue(false) + "]]></D_NFICHEIRO>");

	    		sXML.append("<D_GLINK><![CDATA[" + (String)mvarFields.get("D_GLINK" + iCount).getValue(false) + "]]></D_GLINK>");

	    		sXML.append("<D_CIFNOME><![CDATA[" + (String)mvarFields.get("D_CIFNOME" + iCount).getValue(false) + "]]></D_CIFNOME>");

	    		sXML.append("<D_MODELO><![CDATA[" + (String)mvarFields.get("D_MODELO" + iCount).getValue(false) + "]]></D_MODELO>");

	    		sXML.append("<D_DTINIPESQ><![CDATA[" + (String)mvarFields.get("D_DTINIPESQ" + iCount).getValue(false) + "]]></D_DTINIPESQ>");

	    		sXML.append("<D_XNUC><![CDATA[" + (String)mvarFields.get("D_XNUC" + iCount).getValue(false) + "]]></D_XNUC>");

	    		sXML.append("<D_GRPACCOES><![CDATA[" + (String)mvarFields.get("D_GRPACCOES" + iCount).getValue(false) + "]]></D_GRPACCOES>");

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

