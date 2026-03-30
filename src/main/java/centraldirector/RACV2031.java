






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

public class RACV2031
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV2031(SubFormatENum cSep)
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
        mvarFields.put("IDGR-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("IDGR-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDGR-DESC", cMyType);







        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(5, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("IDGR", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("VOLUMEDEP", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("VALORTOTDP", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("SALDOMEDM", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("SALDOMEDT", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("SALDOMEDS", cMyType);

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



	public String VOLUMEDEP() {
		
		String sValue = (String)mvarFields.get("VOLUMEDEP").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_VOLUMEDEP(String sValue) {
		mvarFields.get("VOLUMEDEP").setValue(sValue);
	}



    public void Set_VOLUMEDEP(String sValue)
    {
    	mvarFields.get("VOLUMEDEP").setValue(sValue);
    }



	public String VALORTOTDP() {
		
		String sValue = (String)mvarFields.get("VALORTOTDP").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_VALORTOTDP(String sValue) {
		mvarFields.get("VALORTOTDP").setValue(sValue);
	}



    public void Set_VALORTOTDP(String sValue)
    {
    	mvarFields.get("VALORTOTDP").setValue(sValue);
    }



	public String SALDOMEDM() {
		
		String sValue = (String)mvarFields.get("SALDOMEDM").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_SALDOMEDM(String sValue) {
		mvarFields.get("SALDOMEDM").setValue(sValue);
	}



    public void Set_SALDOMEDM(String sValue)
    {
    	mvarFields.get("SALDOMEDM").setValue(sValue);
    }



	public String SALDOMEDT() {
		
		String sValue = (String)mvarFields.get("SALDOMEDT").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_SALDOMEDT(String sValue) {
		mvarFields.get("SALDOMEDT").setValue(sValue);
	}



    public void Set_SALDOMEDT(String sValue)
    {
    	mvarFields.get("SALDOMEDT").setValue(sValue);
    }



	public String SALDOMEDS() {
		
		String sValue = (String)mvarFields.get("SALDOMEDS").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_SALDOMEDS(String sValue) {
		mvarFields.get("SALDOMEDS").setValue(sValue);
	}



    public void Set_SALDOMEDS(String sValue)
    {
    	mvarFields.get("SALDOMEDS").setValue(sValue);
    }


        
    public int MaxOccurrences()
    {
       return 1;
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

	    if(IDGR_ERROR().HasError())
	    {
	        cCol.add(IDGR_ERROR());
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

	    sXML.append("<IDGR>" + IDGR() + "</IDGR>");

	    sXML.append("<VOLUMEDEP>" + VOLUMEDEP() + "</VOLUMEDEP>");

	    sXML.append("<VALORTOTDP>" + VALORTOTDP() + "</VALORTOTDP>");

	    sXML.append("<SALDOMEDM>" + SALDOMEDM() + "</SALDOMEDM>");

	    sXML.append("<SALDOMEDT>" + SALDOMEDT() + "</SALDOMEDT>");

	    sXML.append("<SALDOMEDS>" + SALDOMEDS() + "</SALDOMEDS>");

	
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

