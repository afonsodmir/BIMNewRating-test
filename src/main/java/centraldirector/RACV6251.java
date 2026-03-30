































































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

public class RACV6251
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV6251(SubFormatENum cSep)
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































































        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTFECHO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTAPROV", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR001", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR002", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR003", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR004", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR005", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR006", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR007", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR008", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR009", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR010", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR011", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR012", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR013", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR014", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR015", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR016", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR017", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR018", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR019", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR020", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR021", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR022", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR023", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR024", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR025", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR026", cMyType);

        cMyType = new MyType(20, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IDR027", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR028", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR029", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR030", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR031", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR032", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR033", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR034", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR035", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR036", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR037", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR038", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR039", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR040", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR041", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR042", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR043", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR044", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR045", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR046", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR047", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR048", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR049", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR050", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR051", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR052", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR053", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR054", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR055", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR056", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR057", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR058", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        cMyType.setWithSignal(true);
        cMyType.setWithSignal(true);
        mvarFields.put("IDR059", cMyType);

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



	public String DTFECHO()
	{
                return (String)mvarFields.get("DTFECHO").getValue(false);
	}

	public void ReSet_DTFECHO(String sValue)
	{
		mvarFields.get("DTFECHO").setValue(sValue);
	}



    public void Set_DTFECHO(String sValue)
    {
    	mvarFields.get("DTFECHO").setValue(sValue);
    }



	public String DTAPROV()
	{
                return (String)mvarFields.get("DTAPROV").getValue(false);
	}

	public void ReSet_DTAPROV(String sValue)
	{
		mvarFields.get("DTAPROV").setValue(sValue);
	}



    public void Set_DTAPROV(String sValue)
    {
    	mvarFields.get("DTAPROV").setValue(sValue);
    }



	public String IDR001() {
		
		String sValue = (String)mvarFields.get("IDR001").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR001(String sValue) {
		mvarFields.get("IDR001").setValue(sValue);
	}



    public void Set_IDR001(String sValue)
    {
    	mvarFields.get("IDR001").setValue(sValue);
    }



	public String IDR002() {
		
		String sValue = (String)mvarFields.get("IDR002").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR002(String sValue) {
		mvarFields.get("IDR002").setValue(sValue);
	}



    public void Set_IDR002(String sValue)
    {
    	mvarFields.get("IDR002").setValue(sValue);
    }



	public String IDR003() {
		
		String sValue = (String)mvarFields.get("IDR003").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR003(String sValue) {
		mvarFields.get("IDR003").setValue(sValue);
	}



    public void Set_IDR003(String sValue)
    {
    	mvarFields.get("IDR003").setValue(sValue);
    }



	public String IDR004() {
		
		String sValue = (String)mvarFields.get("IDR004").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR004(String sValue) {
		mvarFields.get("IDR004").setValue(sValue);
	}



    public void Set_IDR004(String sValue)
    {
    	mvarFields.get("IDR004").setValue(sValue);
    }



	public String IDR005() {
		
		String sValue = (String)mvarFields.get("IDR005").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR005(String sValue) {
		mvarFields.get("IDR005").setValue(sValue);
	}



    public void Set_IDR005(String sValue)
    {
    	mvarFields.get("IDR005").setValue(sValue);
    }



	public String IDR006() {
		
		String sValue = (String)mvarFields.get("IDR006").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR006(String sValue) {
		mvarFields.get("IDR006").setValue(sValue);
	}



    public void Set_IDR006(String sValue)
    {
    	mvarFields.get("IDR006").setValue(sValue);
    }



	public String IDR007() {
		
		String sValue = (String)mvarFields.get("IDR007").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR007(String sValue) {
		mvarFields.get("IDR007").setValue(sValue);
	}



    public void Set_IDR007(String sValue)
    {
    	mvarFields.get("IDR007").setValue(sValue);
    }



	public String IDR008() {
		
		String sValue = (String)mvarFields.get("IDR008").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR008(String sValue) {
		mvarFields.get("IDR008").setValue(sValue);
	}



    public void Set_IDR008(String sValue)
    {
    	mvarFields.get("IDR008").setValue(sValue);
    }



	public String IDR009() {
		
		String sValue = (String)mvarFields.get("IDR009").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR009(String sValue) {
		mvarFields.get("IDR009").setValue(sValue);
	}



    public void Set_IDR009(String sValue)
    {
    	mvarFields.get("IDR009").setValue(sValue);
    }



	public String IDR010() {
		
		String sValue = (String)mvarFields.get("IDR010").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR010(String sValue) {
		mvarFields.get("IDR010").setValue(sValue);
	}



    public void Set_IDR010(String sValue)
    {
    	mvarFields.get("IDR010").setValue(sValue);
    }



	public String IDR011() {
		
		String sValue = (String)mvarFields.get("IDR011").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR011(String sValue) {
		mvarFields.get("IDR011").setValue(sValue);
	}



    public void Set_IDR011(String sValue)
    {
    	mvarFields.get("IDR011").setValue(sValue);
    }



	public String IDR012() {
		
		String sValue = (String)mvarFields.get("IDR012").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR012(String sValue) {
		mvarFields.get("IDR012").setValue(sValue);
	}



    public void Set_IDR012(String sValue)
    {
    	mvarFields.get("IDR012").setValue(sValue);
    }



	public String IDR013() {
		
		String sValue = (String)mvarFields.get("IDR013").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR013(String sValue) {
		mvarFields.get("IDR013").setValue(sValue);
	}



    public void Set_IDR013(String sValue)
    {
    	mvarFields.get("IDR013").setValue(sValue);
    }



	public String IDR014() {
		
		String sValue = (String)mvarFields.get("IDR014").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR014(String sValue) {
		mvarFields.get("IDR014").setValue(sValue);
	}



    public void Set_IDR014(String sValue)
    {
    	mvarFields.get("IDR014").setValue(sValue);
    }



	public String IDR015() {
		
		String sValue = (String)mvarFields.get("IDR015").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR015(String sValue) {
		mvarFields.get("IDR015").setValue(sValue);
	}



    public void Set_IDR015(String sValue)
    {
    	mvarFields.get("IDR015").setValue(sValue);
    }



	public String IDR016() {
		
		String sValue = (String)mvarFields.get("IDR016").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR016(String sValue) {
		mvarFields.get("IDR016").setValue(sValue);
	}



    public void Set_IDR016(String sValue)
    {
    	mvarFields.get("IDR016").setValue(sValue);
    }



	public String IDR017() {
		
		String sValue = (String)mvarFields.get("IDR017").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR017(String sValue) {
		mvarFields.get("IDR017").setValue(sValue);
	}



    public void Set_IDR017(String sValue)
    {
    	mvarFields.get("IDR017").setValue(sValue);
    }



	public String IDR018() {
		
		String sValue = (String)mvarFields.get("IDR018").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR018(String sValue) {
		mvarFields.get("IDR018").setValue(sValue);
	}



    public void Set_IDR018(String sValue)
    {
    	mvarFields.get("IDR018").setValue(sValue);
    }



	public String IDR019() {
		
		String sValue = (String)mvarFields.get("IDR019").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR019(String sValue) {
		mvarFields.get("IDR019").setValue(sValue);
	}



    public void Set_IDR019(String sValue)
    {
    	mvarFields.get("IDR019").setValue(sValue);
    }



	public String IDR020() {
		
		String sValue = (String)mvarFields.get("IDR020").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR020(String sValue) {
		mvarFields.get("IDR020").setValue(sValue);
	}



    public void Set_IDR020(String sValue)
    {
    	mvarFields.get("IDR020").setValue(sValue);
    }



	public String IDR021() {
		
		String sValue = (String)mvarFields.get("IDR021").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR021(String sValue) {
		mvarFields.get("IDR021").setValue(sValue);
	}



    public void Set_IDR021(String sValue)
    {
    	mvarFields.get("IDR021").setValue(sValue);
    }



	public String IDR022() {
		
		String sValue = (String)mvarFields.get("IDR022").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR022(String sValue) {
		mvarFields.get("IDR022").setValue(sValue);
	}



    public void Set_IDR022(String sValue)
    {
    	mvarFields.get("IDR022").setValue(sValue);
    }



	public String IDR023() {
		
		String sValue = (String)mvarFields.get("IDR023").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR023(String sValue) {
		mvarFields.get("IDR023").setValue(sValue);
	}



    public void Set_IDR023(String sValue)
    {
    	mvarFields.get("IDR023").setValue(sValue);
    }



	public String IDR024() {
		
		String sValue = (String)mvarFields.get("IDR024").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR024(String sValue) {
		mvarFields.get("IDR024").setValue(sValue);
	}



    public void Set_IDR024(String sValue)
    {
    	mvarFields.get("IDR024").setValue(sValue);
    }



	public String IDR025() {
		
		String sValue = (String)mvarFields.get("IDR025").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR025(String sValue) {
		mvarFields.get("IDR025").setValue(sValue);
	}



    public void Set_IDR025(String sValue)
    {
    	mvarFields.get("IDR025").setValue(sValue);
    }



	public String IDR026() {
		
		String sValue = (String)mvarFields.get("IDR026").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR026(String sValue) {
		mvarFields.get("IDR026").setValue(sValue);
	}



    public void Set_IDR026(String sValue)
    {
    	mvarFields.get("IDR026").setValue(sValue);
    }



	public String IDR027()
	{
                return (String)mvarFields.get("IDR027").getValue(false);
	}

	public void ReSet_IDR027(String sValue)
	{
		mvarFields.get("IDR027").setValue(sValue);
	}



    public void Set_IDR027(String sValue)
    {
    	mvarFields.get("IDR027").setValue(sValue);
    }



	public String IDR028() {
		
		String sValue = (String)mvarFields.get("IDR028").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR028(String sValue) {
		mvarFields.get("IDR028").setValue(sValue);
	}



    public void Set_IDR028(String sValue)
    {
    	mvarFields.get("IDR028").setValue(sValue);
    }



	public String IDR029() {
		
		String sValue = (String)mvarFields.get("IDR029").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR029(String sValue) {
		mvarFields.get("IDR029").setValue(sValue);
	}



    public void Set_IDR029(String sValue)
    {
    	mvarFields.get("IDR029").setValue(sValue);
    }



	public String IDR030() {
		
		String sValue = (String)mvarFields.get("IDR030").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR030(String sValue) {
		mvarFields.get("IDR030").setValue(sValue);
	}



    public void Set_IDR030(String sValue)
    {
    	mvarFields.get("IDR030").setValue(sValue);
    }



	public String IDR031() {
		
		String sValue = (String)mvarFields.get("IDR031").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR031(String sValue) {
		mvarFields.get("IDR031").setValue(sValue);
	}



    public void Set_IDR031(String sValue)
    {
    	mvarFields.get("IDR031").setValue(sValue);
    }



	public String IDR032() {
		
		String sValue = (String)mvarFields.get("IDR032").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR032(String sValue) {
		mvarFields.get("IDR032").setValue(sValue);
	}



    public void Set_IDR032(String sValue)
    {
    	mvarFields.get("IDR032").setValue(sValue);
    }



	public String IDR033() {
		
		String sValue = (String)mvarFields.get("IDR033").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR033(String sValue) {
		mvarFields.get("IDR033").setValue(sValue);
	}



    public void Set_IDR033(String sValue)
    {
    	mvarFields.get("IDR033").setValue(sValue);
    }



	public String IDR034() {
		
		String sValue = (String)mvarFields.get("IDR034").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR034(String sValue) {
		mvarFields.get("IDR034").setValue(sValue);
	}



    public void Set_IDR034(String sValue)
    {
    	mvarFields.get("IDR034").setValue(sValue);
    }



	public String IDR035() {
		
		String sValue = (String)mvarFields.get("IDR035").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR035(String sValue) {
		mvarFields.get("IDR035").setValue(sValue);
	}



    public void Set_IDR035(String sValue)
    {
    	mvarFields.get("IDR035").setValue(sValue);
    }



	public String IDR036() {
		
		String sValue = (String)mvarFields.get("IDR036").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR036(String sValue) {
		mvarFields.get("IDR036").setValue(sValue);
	}



    public void Set_IDR036(String sValue)
    {
    	mvarFields.get("IDR036").setValue(sValue);
    }



	public String IDR037() {
		
		String sValue = (String)mvarFields.get("IDR037").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR037(String sValue) {
		mvarFields.get("IDR037").setValue(sValue);
	}



    public void Set_IDR037(String sValue)
    {
    	mvarFields.get("IDR037").setValue(sValue);
    }



	public String IDR038() {
		
		String sValue = (String)mvarFields.get("IDR038").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR038(String sValue) {
		mvarFields.get("IDR038").setValue(sValue);
	}



    public void Set_IDR038(String sValue)
    {
    	mvarFields.get("IDR038").setValue(sValue);
    }



	public String IDR039() {
		
		String sValue = (String)mvarFields.get("IDR039").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR039(String sValue) {
		mvarFields.get("IDR039").setValue(sValue);
	}



    public void Set_IDR039(String sValue)
    {
    	mvarFields.get("IDR039").setValue(sValue);
    }



	public String IDR040() {
		
		String sValue = (String)mvarFields.get("IDR040").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR040(String sValue) {
		mvarFields.get("IDR040").setValue(sValue);
	}



    public void Set_IDR040(String sValue)
    {
    	mvarFields.get("IDR040").setValue(sValue);
    }



	public String IDR041() {
		
		String sValue = (String)mvarFields.get("IDR041").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR041(String sValue) {
		mvarFields.get("IDR041").setValue(sValue);
	}



    public void Set_IDR041(String sValue)
    {
    	mvarFields.get("IDR041").setValue(sValue);
    }



	public String IDR042() {
		
		String sValue = (String)mvarFields.get("IDR042").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR042(String sValue) {
		mvarFields.get("IDR042").setValue(sValue);
	}



    public void Set_IDR042(String sValue)
    {
    	mvarFields.get("IDR042").setValue(sValue);
    }



	public String IDR043() {
		
		String sValue = (String)mvarFields.get("IDR043").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR043(String sValue) {
		mvarFields.get("IDR043").setValue(sValue);
	}



    public void Set_IDR043(String sValue)
    {
    	mvarFields.get("IDR043").setValue(sValue);
    }



	public String IDR044() {
		
		String sValue = (String)mvarFields.get("IDR044").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR044(String sValue) {
		mvarFields.get("IDR044").setValue(sValue);
	}



    public void Set_IDR044(String sValue)
    {
    	mvarFields.get("IDR044").setValue(sValue);
    }



	public String IDR045() {
		
		String sValue = (String)mvarFields.get("IDR045").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR045(String sValue) {
		mvarFields.get("IDR045").setValue(sValue);
	}



    public void Set_IDR045(String sValue)
    {
    	mvarFields.get("IDR045").setValue(sValue);
    }



	public String IDR046() {
		
		String sValue = (String)mvarFields.get("IDR046").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR046(String sValue) {
		mvarFields.get("IDR046").setValue(sValue);
	}



    public void Set_IDR046(String sValue)
    {
    	mvarFields.get("IDR046").setValue(sValue);
    }



	public String IDR047() {
		
		String sValue = (String)mvarFields.get("IDR047").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR047(String sValue) {
		mvarFields.get("IDR047").setValue(sValue);
	}



    public void Set_IDR047(String sValue)
    {
    	mvarFields.get("IDR047").setValue(sValue);
    }



	public String IDR048() {
		
		String sValue = (String)mvarFields.get("IDR048").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR048(String sValue) {
		mvarFields.get("IDR048").setValue(sValue);
	}



    public void Set_IDR048(String sValue)
    {
    	mvarFields.get("IDR048").setValue(sValue);
    }



	public String IDR049() {
		
		String sValue = (String)mvarFields.get("IDR049").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR049(String sValue) {
		mvarFields.get("IDR049").setValue(sValue);
	}



    public void Set_IDR049(String sValue)
    {
    	mvarFields.get("IDR049").setValue(sValue);
    }



	public String IDR050() {
		
		String sValue = (String)mvarFields.get("IDR050").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR050(String sValue) {
		mvarFields.get("IDR050").setValue(sValue);
	}



    public void Set_IDR050(String sValue)
    {
    	mvarFields.get("IDR050").setValue(sValue);
    }



	public String IDR051() {
		
		String sValue = (String)mvarFields.get("IDR051").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR051(String sValue) {
		mvarFields.get("IDR051").setValue(sValue);
	}



    public void Set_IDR051(String sValue)
    {
    	mvarFields.get("IDR051").setValue(sValue);
    }



	public String IDR052() {
		
		String sValue = (String)mvarFields.get("IDR052").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR052(String sValue) {
		mvarFields.get("IDR052").setValue(sValue);
	}



    public void Set_IDR052(String sValue)
    {
    	mvarFields.get("IDR052").setValue(sValue);
    }



	public String IDR053() {
		
		String sValue = (String)mvarFields.get("IDR053").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR053(String sValue) {
		mvarFields.get("IDR053").setValue(sValue);
	}



    public void Set_IDR053(String sValue)
    {
    	mvarFields.get("IDR053").setValue(sValue);
    }



	public String IDR054() {
		
		String sValue = (String)mvarFields.get("IDR054").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR054(String sValue) {
		mvarFields.get("IDR054").setValue(sValue);
	}



    public void Set_IDR054(String sValue)
    {
    	mvarFields.get("IDR054").setValue(sValue);
    }



	public String IDR055() {
		
		String sValue = (String)mvarFields.get("IDR055").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR055(String sValue) {
		mvarFields.get("IDR055").setValue(sValue);
	}



    public void Set_IDR055(String sValue)
    {
    	mvarFields.get("IDR055").setValue(sValue);
    }



	public String IDR056() {
		
		String sValue = (String)mvarFields.get("IDR056").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR056(String sValue) {
		mvarFields.get("IDR056").setValue(sValue);
	}



    public void Set_IDR056(String sValue)
    {
    	mvarFields.get("IDR056").setValue(sValue);
    }



	public String IDR057() {
		
		String sValue = (String)mvarFields.get("IDR057").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR057(String sValue) {
		mvarFields.get("IDR057").setValue(sValue);
	}



    public void Set_IDR057(String sValue)
    {
    	mvarFields.get("IDR057").setValue(sValue);
    }



	public String IDR058() {
		
		String sValue = (String)mvarFields.get("IDR058").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR058(String sValue) {
		mvarFields.get("IDR058").setValue(sValue);
	}



    public void Set_IDR058(String sValue)
    {
    	mvarFields.get("IDR058").setValue(sValue);
    }



	public String IDR059() {
		
		String sValue = (String)mvarFields.get("IDR059").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_IDR059(String sValue) {
		mvarFields.get("IDR059").setValue(sValue);
	}



    public void Set_IDR059(String sValue)
    {
    	mvarFields.get("IDR059").setValue(sValue);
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

	    sXML.append("<CIF>" + CIF() + "</CIF>");

	    sXML.append("<EXERCICIO>" + EXERCICIO() + "</EXERCICIO>");

	    sXML.append("<VERSAO>" + VERSAO() + "</VERSAO>");

	    sXML.append("<DTFECHO>" + DTFECHO() + "</DTFECHO>");

	    sXML.append("<DTAPROV>" + DTAPROV() + "</DTAPROV>");

	    sXML.append("<IDR001>" + IDR001() + "</IDR001>");

	    sXML.append("<IDR002>" + IDR002() + "</IDR002>");

	    sXML.append("<IDR003>" + IDR003() + "</IDR003>");

	    sXML.append("<IDR004>" + IDR004() + "</IDR004>");

	    sXML.append("<IDR005>" + IDR005() + "</IDR005>");

	    sXML.append("<IDR006>" + IDR006() + "</IDR006>");

	    sXML.append("<IDR007>" + IDR007() + "</IDR007>");

	    sXML.append("<IDR008>" + IDR008() + "</IDR008>");

	    sXML.append("<IDR009>" + IDR009() + "</IDR009>");

	    sXML.append("<IDR010>" + IDR010() + "</IDR010>");

	    sXML.append("<IDR011>" + IDR011() + "</IDR011>");

	    sXML.append("<IDR012>" + IDR012() + "</IDR012>");

	    sXML.append("<IDR013>" + IDR013() + "</IDR013>");

	    sXML.append("<IDR014>" + IDR014() + "</IDR014>");

	    sXML.append("<IDR015>" + IDR015() + "</IDR015>");

	    sXML.append("<IDR016>" + IDR016() + "</IDR016>");

	    sXML.append("<IDR017>" + IDR017() + "</IDR017>");

	    sXML.append("<IDR018>" + IDR018() + "</IDR018>");

	    sXML.append("<IDR019>" + IDR019() + "</IDR019>");

	    sXML.append("<IDR020>" + IDR020() + "</IDR020>");

	    sXML.append("<IDR021>" + IDR021() + "</IDR021>");

	    sXML.append("<IDR022>" + IDR022() + "</IDR022>");

	    sXML.append("<IDR023>" + IDR023() + "</IDR023>");

	    sXML.append("<IDR024>" + IDR024() + "</IDR024>");

	    sXML.append("<IDR025>" + IDR025() + "</IDR025>");

	    sXML.append("<IDR026>" + IDR026() + "</IDR026>");

	    sXML.append("<IDR027>" + IDR027() + "</IDR027>");

	    sXML.append("<IDR028>" + IDR028() + "</IDR028>");

	    sXML.append("<IDR029>" + IDR029() + "</IDR029>");

	    sXML.append("<IDR030>" + IDR030() + "</IDR030>");

	    sXML.append("<IDR031>" + IDR031() + "</IDR031>");

	    sXML.append("<IDR032>" + IDR032() + "</IDR032>");

	    sXML.append("<IDR033>" + IDR033() + "</IDR033>");

	    sXML.append("<IDR034>" + IDR034() + "</IDR034>");

	    sXML.append("<IDR035>" + IDR035() + "</IDR035>");

	    sXML.append("<IDR036>" + IDR036() + "</IDR036>");

	    sXML.append("<IDR037>" + IDR037() + "</IDR037>");

	    sXML.append("<IDR038>" + IDR038() + "</IDR038>");

	    sXML.append("<IDR039>" + IDR039() + "</IDR039>");

	    sXML.append("<IDR040>" + IDR040() + "</IDR040>");

	    sXML.append("<IDR041>" + IDR041() + "</IDR041>");

	    sXML.append("<IDR042>" + IDR042() + "</IDR042>");

	    sXML.append("<IDR043>" + IDR043() + "</IDR043>");

	    sXML.append("<IDR044>" + IDR044() + "</IDR044>");

	    sXML.append("<IDR045>" + IDR045() + "</IDR045>");

	    sXML.append("<IDR046>" + IDR046() + "</IDR046>");

	    sXML.append("<IDR047>" + IDR047() + "</IDR047>");

	    sXML.append("<IDR048>" + IDR048() + "</IDR048>");

	    sXML.append("<IDR049>" + IDR049() + "</IDR049>");

	    sXML.append("<IDR050>" + IDR050() + "</IDR050>");

	    sXML.append("<IDR051>" + IDR051() + "</IDR051>");

	    sXML.append("<IDR052>" + IDR052() + "</IDR052>");

	    sXML.append("<IDR053>" + IDR053() + "</IDR053>");

	    sXML.append("<IDR054>" + IDR054() + "</IDR054>");

	    sXML.append("<IDR055>" + IDR055() + "</IDR055>");

	    sXML.append("<IDR056>" + IDR056() + "</IDR056>");

	    sXML.append("<IDR057>" + IDR057() + "</IDR057>");

	    sXML.append("<IDR058>" + IDR058() + "</IDR058>");

	    sXML.append("<IDR059>" + IDR059() + "</IDR059>");

	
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

