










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

public class RACV1091
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV1091(SubFormatENum cSep)
    {
    	MyType cMyType;
    	mvarOccursSet = false;
    	mvarFields = new LinkedHashMap<String, MyType>();


        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAPLIC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("COPCAO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("COPCAO-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("XNUC-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE1-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE2-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE3-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE4-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CHAVE5-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5-DESC", cMyType);





        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAPLIC", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("COPCAO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUC", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE1", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE2", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE3", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE4", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHAVE5", cMyType);

    int iCount;

    for(iCount = 1; iCount <= 100; iCount++)
{
            cMyType = new MyType(3, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CBOTAO" + iCount, cMyType);
            cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_ESTADO" + iCount, cMyType);
            cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
            mvarFields.put("D_CREDIRECT" + iCount, cMyType);
        }

    }


	public ErrorItem CAPLIC_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAPLIC-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAPLIC-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAPLIC", (String) mvarFields.get("CAPLIC-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAPLIC-MSG").getValue(false)), (String) mvarFields.get("CAPLIC-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAPLIC()
	{
                return (String) mvarFields.get("CAPLIC").getValue(false);
	}

	public void ReSet_CAPLIC(String sValue)
	{
		mvarFields.get("CAPLIC").setValue(sValue);
	}


    public void Set_CAPLIC(String sValue)
    {
    	mvarFields.get("CAPLIC").setValue(sValue);
    }
    
    public void Set_CAPLIC_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CAPLIC-S").setValue(sAux);
    	mvarFields.get("CAPLIC-CAPLIC").setValue(sAplication);
    	mvarFields.get("CAPLIC-MSG").setValue(sMessage);
		mvarFields.get("CAPLIC-DESC").setValue(sErrorDescription);
    }


	public ErrorItem COPCAO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("COPCAO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("COPCAO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("COPCAO", (String) mvarFields.get("COPCAO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("COPCAO-MSG").getValue(false)), (String) mvarFields.get("COPCAO-DESC").getValue(false), "");

                return cError;
	}
	
	public String COPCAO()
	{
                return (String) mvarFields.get("COPCAO").getValue(false);
	}

	public void ReSet_COPCAO(String sValue)
	{
		mvarFields.get("COPCAO").setValue(sValue);
	}


    public void Set_COPCAO(String sValue)
    {
    	mvarFields.get("COPCAO").setValue(sValue);
    }
    
    public void Set_COPCAO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("COPCAO-S").setValue(sAux);
    	mvarFields.get("COPCAO-CAPLIC").setValue(sAplication);
    	mvarFields.get("COPCAO-MSG").setValue(sMessage);
		mvarFields.get("COPCAO-DESC").setValue(sErrorDescription);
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


	public ErrorItem CHAVE1_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE1-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE1-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE1", (String) mvarFields.get("CHAVE1-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE1-MSG").getValue(false)), (String) mvarFields.get("CHAVE1-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE1()
	{
                return (String) mvarFields.get("CHAVE1").getValue(false);
	}

	public void ReSet_CHAVE1(String sValue)
	{
		mvarFields.get("CHAVE1").setValue(sValue);
	}


    public void Set_CHAVE1(String sValue)
    {
    	mvarFields.get("CHAVE1").setValue(sValue);
    }
    
    public void Set_CHAVE1_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CHAVE1-S").setValue(sAux);
    	mvarFields.get("CHAVE1-CAPLIC").setValue(sAplication);
    	mvarFields.get("CHAVE1-MSG").setValue(sMessage);
		mvarFields.get("CHAVE1-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CHAVE2_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE2-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE2-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE2", (String) mvarFields.get("CHAVE2-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE2-MSG").getValue(false)), (String) mvarFields.get("CHAVE2-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE2()
	{
                return (String) mvarFields.get("CHAVE2").getValue(false);
	}

	public void ReSet_CHAVE2(String sValue)
	{
		mvarFields.get("CHAVE2").setValue(sValue);
	}


    public void Set_CHAVE2(String sValue)
    {
    	mvarFields.get("CHAVE2").setValue(sValue);
    }
    
    public void Set_CHAVE2_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CHAVE2-S").setValue(sAux);
    	mvarFields.get("CHAVE2-CAPLIC").setValue(sAplication);
    	mvarFields.get("CHAVE2-MSG").setValue(sMessage);
		mvarFields.get("CHAVE2-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CHAVE3_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE3-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE3-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE3", (String) mvarFields.get("CHAVE3-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE3-MSG").getValue(false)), (String) mvarFields.get("CHAVE3-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE3()
	{
                return (String) mvarFields.get("CHAVE3").getValue(false);
	}

	public void ReSet_CHAVE3(String sValue)
	{
		mvarFields.get("CHAVE3").setValue(sValue);
	}


    public void Set_CHAVE3(String sValue)
    {
    	mvarFields.get("CHAVE3").setValue(sValue);
    }
    
    public void Set_CHAVE3_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CHAVE3-S").setValue(sAux);
    	mvarFields.get("CHAVE3-CAPLIC").setValue(sAplication);
    	mvarFields.get("CHAVE3-MSG").setValue(sMessage);
		mvarFields.get("CHAVE3-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CHAVE4_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE4-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE4-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE4", (String) mvarFields.get("CHAVE4-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE4-MSG").getValue(false)), (String) mvarFields.get("CHAVE4-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE4()
	{
                return (String) mvarFields.get("CHAVE4").getValue(false);
	}

	public void ReSet_CHAVE4(String sValue)
	{
		mvarFields.get("CHAVE4").setValue(sValue);
	}


    public void Set_CHAVE4(String sValue)
    {
    	mvarFields.get("CHAVE4").setValue(sValue);
    }
    
    public void Set_CHAVE4_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CHAVE4-S").setValue(sAux);
    	mvarFields.get("CHAVE4-CAPLIC").setValue(sAplication);
    	mvarFields.get("CHAVE4-MSG").setValue(sMessage);
		mvarFields.get("CHAVE4-DESC").setValue(sErrorDescription);
    }


	public ErrorItem CHAVE5_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CHAVE5-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CHAVE5-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CHAVE5", (String) mvarFields.get("CHAVE5-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CHAVE5-MSG").getValue(false)), (String) mvarFields.get("CHAVE5-DESC").getValue(false), "");

                return cError;
	}
	
	public String CHAVE5()
	{
                return (String) mvarFields.get("CHAVE5").getValue(false);
	}

	public void ReSet_CHAVE5(String sValue)
	{
		mvarFields.get("CHAVE5").setValue(sValue);
	}


    public void Set_CHAVE5(String sValue)
    {
    	mvarFields.get("CHAVE5").setValue(sValue);
    }
    
    public void Set_CHAVE5_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CHAVE5-S").setValue(sAux);
    	mvarFields.get("CHAVE5-CAPLIC").setValue(sAplication);
    	mvarFields.get("CHAVE5-MSG").setValue(sMessage);
		mvarFields.get("CHAVE5-DESC").setValue(sErrorDescription);
    }



    public String Get_D_CBOTAO(int iIndex)
    {
	return (String) mvarFields.get("D_CBOTAO" + iIndex).getValue(false);
    }
    
    public void Set_D_CBOTAO(String sValue, int iIndex)
    {
    	mvarFields.get("D_CBOTAO" + iIndex).setValue(sValue);
    }



    public String Get_D_ESTADO(int iIndex)
    {
	return (String) mvarFields.get("D_ESTADO" + iIndex).getValue(false);
    }
    
    public void Set_D_ESTADO(String sValue, int iIndex)
    {
    	mvarFields.get("D_ESTADO" + iIndex).setValue(sValue);
    }



    public String Get_D_CREDIRECT(int iIndex)
    {
	return (String) mvarFields.get("D_CREDIRECT" + iIndex).getValue(false);
    }
    
    public void Set_D_CREDIRECT(String sValue, int iIndex)
    {
    	mvarFields.get("D_CREDIRECT" + iIndex).setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 100;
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

	    if(CAPLIC_ERROR().HasError())
	    {
	        cCol.add(CAPLIC_ERROR());
	    }

	    if(COPCAO_ERROR().HasError())
	    {
	        cCol.add(COPCAO_ERROR());
	    }

	    if(XNUC_ERROR().HasError())
	    {
	        cCol.add(XNUC_ERROR());
	    }

	    if(CHAVE1_ERROR().HasError())
	    {
	        cCol.add(CHAVE1_ERROR());
	    }

	    if(CHAVE2_ERROR().HasError())
	    {
	        cCol.add(CHAVE2_ERROR());
	    }

	    if(CHAVE3_ERROR().HasError())
	    {
	        cCol.add(CHAVE3_ERROR());
	    }

	    if(CHAVE4_ERROR().HasError())
	    {
	        cCol.add(CHAVE4_ERROR());
	    }

	    if(CHAVE5_ERROR().HasError())
	    {
	        cCol.add(CHAVE5_ERROR());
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

	    sXML.append("<CAPLIC>" + CAPLIC() + "</CAPLIC>");

	    sXML.append("<COPCAO>" + COPCAO() + "</COPCAO>");

	    sXML.append("<XNUC>" + XNUC() + "</XNUC>");

	    sXML.append("<CHAVE1>" + CHAVE1() + "</CHAVE1>");

	    sXML.append("<CHAVE2>" + CHAVE2() + "</CHAVE2>");

	    sXML.append("<CHAVE3>" + CHAVE3() + "</CHAVE3>");

	    sXML.append("<CHAVE4>" + CHAVE4() + "</CHAVE4>");

	    sXML.append("<CHAVE5>" + CHAVE5() + "</CHAVE5>");

	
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
	    		sXML.append("<D_CBOTAO><![CDATA[" + (String)mvarFields.get("D_CBOTAO" + iCount).getValue(false) + "]]></D_CBOTAO>");

	    		sXML.append("<D_ESTADO><![CDATA[" + (String)mvarFields.get("D_ESTADO" + iCount).getValue(false) + "]]></D_ESTADO>");

	    		sXML.append("<D_CREDIRECT><![CDATA[" + (String)mvarFields.get("D_CREDIRECT" + iCount).getValue(false) + "]]></D_CREDIRECT>");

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

