













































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

public class RACV2011
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV2011(SubFormatENum cSep)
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















































        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GRUPOECON", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEGMICBS", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SEGMRAT", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTSEGMENTO", cMyType);

        cMyType = new MyType(16, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VOLVENDAS", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CLASSIFIC", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("NUIT", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTCAE", cMyType);

        cMyType = new MyType(60, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("SECTOR", cMyType);

        cMyType = new MyType(55, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUCASSIG", cMyType);

        cMyType = new MyType(40, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("GMODRAT", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTMODRAT", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GR", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTGR", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GRREVISTO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTGRREVISTO", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUCREVISAO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GRFINAL", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTGRFINAL", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUCAPROV", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTULTDEST", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTULTDCLI", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTRVA", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUCRVA", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTFECHOBAL", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUCFECHOBAL", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTAPROVBAL", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("XNUCAROVBAL", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("IREDIRECT", cMyType);

        cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CREDIRECT", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR01", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR02", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR03", cMyType);

        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CHVREDIR04", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTABERTURA", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("Galerta", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("RP", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("DTALTRP", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ANO1", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ANO2", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ANO3", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GR1", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GR2", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("GR3", cMyType);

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



	public String GRUPOECON()
	{
                return (String)mvarFields.get("GRUPOECON").getValue(false);
	}

	public void ReSet_GRUPOECON(String sValue)
	{
		mvarFields.get("GRUPOECON").setValue(sValue);
	}



    public void Set_GRUPOECON(String sValue)
    {
    	mvarFields.get("GRUPOECON").setValue(sValue);
    }



	public String SEGMICBS()
	{
                return (String)mvarFields.get("SEGMICBS").getValue(false);
	}

	public void ReSet_SEGMICBS(String sValue)
	{
		mvarFields.get("SEGMICBS").setValue(sValue);
	}



    public void Set_SEGMICBS(String sValue)
    {
    	mvarFields.get("SEGMICBS").setValue(sValue);
    }



	public String SEGMRAT()
	{
                return (String)mvarFields.get("SEGMRAT").getValue(false);
	}

	public void ReSet_SEGMRAT(String sValue)
	{
		mvarFields.get("SEGMRAT").setValue(sValue);
	}



    public void Set_SEGMRAT(String sValue)
    {
    	mvarFields.get("SEGMRAT").setValue(sValue);
    }



	public String DTSEGMENTO()
	{
                return (String)mvarFields.get("DTSEGMENTO").getValue(false);
	}

	public void ReSet_DTSEGMENTO(String sValue)
	{
		mvarFields.get("DTSEGMENTO").setValue(sValue);
	}



    public void Set_DTSEGMENTO(String sValue)
    {
    	mvarFields.get("DTSEGMENTO").setValue(sValue);
    }



	public String VOLVENDAS() {
		
		String sValue = (String)mvarFields.get("VOLVENDAS").getValue(false);

		
		return sValue.replace(" ", "");
	}

	public void ReSet_VOLVENDAS(String sValue) {
		mvarFields.get("VOLVENDAS").setValue(sValue);
	}



    public void Set_VOLVENDAS(String sValue)
    {
    	mvarFields.get("VOLVENDAS").setValue(sValue);
    }



	public String CLASSIFIC()
	{
                return (String)mvarFields.get("CLASSIFIC").getValue(false);
	}

	public void ReSet_CLASSIFIC(String sValue)
	{
		mvarFields.get("CLASSIFIC").setValue(sValue);
	}



    public void Set_CLASSIFIC(String sValue)
    {
    	mvarFields.get("CLASSIFIC").setValue(sValue);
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



	public String DTCAE()
	{
                return (String)mvarFields.get("DTCAE").getValue(false);
	}

	public void ReSet_DTCAE(String sValue)
	{
		mvarFields.get("DTCAE").setValue(sValue);
	}



    public void Set_DTCAE(String sValue)
    {
    	mvarFields.get("DTCAE").setValue(sValue);
    }



	public String SECTOR()
	{
                return (String)mvarFields.get("SECTOR").getValue(false);
	}

	public void ReSet_SECTOR(String sValue)
	{
		mvarFields.get("SECTOR").setValue(sValue);
	}



    public void Set_SECTOR(String sValue)
    {
    	mvarFields.get("SECTOR").setValue(sValue);
    }



	public String XNUCASSIG()
	{
                return (String)mvarFields.get("XNUCASSIG").getValue(false);
	}

	public void ReSet_XNUCASSIG(String sValue)
	{
		mvarFields.get("XNUCASSIG").setValue(sValue);
	}



    public void Set_XNUCASSIG(String sValue)
    {
    	mvarFields.get("XNUCASSIG").setValue(sValue);
    }



	public String GMODRAT()
	{
                return (String)mvarFields.get("GMODRAT").getValue(false);
	}

	public void ReSet_GMODRAT(String sValue)
	{
		mvarFields.get("GMODRAT").setValue(sValue);
	}



    public void Set_GMODRAT(String sValue)
    {
    	mvarFields.get("GMODRAT").setValue(sValue);
    }



	public String DTMODRAT()
	{
                return (String)mvarFields.get("DTMODRAT").getValue(false);
	}

	public void ReSet_DTMODRAT(String sValue)
	{
		mvarFields.get("DTMODRAT").setValue(sValue);
	}



    public void Set_DTMODRAT(String sValue)
    {
    	mvarFields.get("DTMODRAT").setValue(sValue);
    }



	public String GR()
	{
                return (String)mvarFields.get("GR").getValue(false);
	}

	public void ReSet_GR(String sValue)
	{
		mvarFields.get("GR").setValue(sValue);
	}



    public void Set_GR(String sValue)
    {
    	mvarFields.get("GR").setValue(sValue);
    }



	public String DTGR()
	{
                return (String)mvarFields.get("DTGR").getValue(false);
	}

	public void ReSet_DTGR(String sValue)
	{
		mvarFields.get("DTGR").setValue(sValue);
	}



    public void Set_DTGR(String sValue)
    {
    	mvarFields.get("DTGR").setValue(sValue);
    }



	public String GRREVISTO()
	{
                return (String)mvarFields.get("GRREVISTO").getValue(false);
	}

	public void ReSet_GRREVISTO(String sValue)
	{
		mvarFields.get("GRREVISTO").setValue(sValue);
	}



    public void Set_GRREVISTO(String sValue)
    {
    	mvarFields.get("GRREVISTO").setValue(sValue);
    }



	public String DTGRREVISTO()
	{
                return (String)mvarFields.get("DTGRREVISTO").getValue(false);
	}

	public void ReSet_DTGRREVISTO(String sValue)
	{
		mvarFields.get("DTGRREVISTO").setValue(sValue);
	}



    public void Set_DTGRREVISTO(String sValue)
    {
    	mvarFields.get("DTGRREVISTO").setValue(sValue);
    }



	public String XNUCREVISAO()
	{
                return (String)mvarFields.get("XNUCREVISAO").getValue(false);
	}

	public void ReSet_XNUCREVISAO(String sValue)
	{
		mvarFields.get("XNUCREVISAO").setValue(sValue);
	}



    public void Set_XNUCREVISAO(String sValue)
    {
    	mvarFields.get("XNUCREVISAO").setValue(sValue);
    }



	public String GRFINAL()
	{
                return (String)mvarFields.get("GRFINAL").getValue(false);
	}

	public void ReSet_GRFINAL(String sValue)
	{
		mvarFields.get("GRFINAL").setValue(sValue);
	}



    public void Set_GRFINAL(String sValue)
    {
    	mvarFields.get("GRFINAL").setValue(sValue);
    }



	public String DTGRFINAL()
	{
                return (String)mvarFields.get("DTGRFINAL").getValue(false);
	}

	public void ReSet_DTGRFINAL(String sValue)
	{
		mvarFields.get("DTGRFINAL").setValue(sValue);
	}



    public void Set_DTGRFINAL(String sValue)
    {
    	mvarFields.get("DTGRFINAL").setValue(sValue);
    }



	public String XNUCAPROV()
	{
                return (String)mvarFields.get("XNUCAPROV").getValue(false);
	}

	public void ReSet_XNUCAPROV(String sValue)
	{
		mvarFields.get("XNUCAPROV").setValue(sValue);
	}



    public void Set_XNUCAPROV(String sValue)
    {
    	mvarFields.get("XNUCAPROV").setValue(sValue);
    }



	public String DTULTDEST()
	{
                return (String)mvarFields.get("DTULTDEST").getValue(false);
	}

	public void ReSet_DTULTDEST(String sValue)
	{
		mvarFields.get("DTULTDEST").setValue(sValue);
	}



    public void Set_DTULTDEST(String sValue)
    {
    	mvarFields.get("DTULTDEST").setValue(sValue);
    }



	public String DTULTDCLI()
	{
                return (String)mvarFields.get("DTULTDCLI").getValue(false);
	}

	public void ReSet_DTULTDCLI(String sValue)
	{
		mvarFields.get("DTULTDCLI").setValue(sValue);
	}



    public void Set_DTULTDCLI(String sValue)
    {
    	mvarFields.get("DTULTDCLI").setValue(sValue);
    }



	public String DTRVA()
	{
                return (String)mvarFields.get("DTRVA").getValue(false);
	}

	public void ReSet_DTRVA(String sValue)
	{
		mvarFields.get("DTRVA").setValue(sValue);
	}



    public void Set_DTRVA(String sValue)
    {
    	mvarFields.get("DTRVA").setValue(sValue);
    }



	public String XNUCRVA()
	{
                return (String)mvarFields.get("XNUCRVA").getValue(false);
	}

	public void ReSet_XNUCRVA(String sValue)
	{
		mvarFields.get("XNUCRVA").setValue(sValue);
	}



    public void Set_XNUCRVA(String sValue)
    {
    	mvarFields.get("XNUCRVA").setValue(sValue);
    }



	public String DTFECHOBAL()
	{
                return (String)mvarFields.get("DTFECHOBAL").getValue(false);
	}

	public void ReSet_DTFECHOBAL(String sValue)
	{
		mvarFields.get("DTFECHOBAL").setValue(sValue);
	}



    public void Set_DTFECHOBAL(String sValue)
    {
    	mvarFields.get("DTFECHOBAL").setValue(sValue);
    }



	public String XNUCFECHOBAL()
	{
                return (String)mvarFields.get("XNUCFECHOBAL").getValue(false);
	}

	public void ReSet_XNUCFECHOBAL(String sValue)
	{
		mvarFields.get("XNUCFECHOBAL").setValue(sValue);
	}



    public void Set_XNUCFECHOBAL(String sValue)
    {
    	mvarFields.get("XNUCFECHOBAL").setValue(sValue);
    }



	public String DTAPROVBAL()
	{
                return (String)mvarFields.get("DTAPROVBAL").getValue(false);
	}

	public void ReSet_DTAPROVBAL(String sValue)
	{
		mvarFields.get("DTAPROVBAL").setValue(sValue);
	}



    public void Set_DTAPROVBAL(String sValue)
    {
    	mvarFields.get("DTAPROVBAL").setValue(sValue);
    }



	public String XNUCAROVBAL()
	{
                return (String)mvarFields.get("XNUCAROVBAL").getValue(false);
	}

	public void ReSet_XNUCAROVBAL(String sValue)
	{
		mvarFields.get("XNUCAROVBAL").setValue(sValue);
	}



    public void Set_XNUCAROVBAL(String sValue)
    {
    	mvarFields.get("XNUCAROVBAL").setValue(sValue);
    }



	public String IREDIRECT()
	{
                return (String)mvarFields.get("IREDIRECT").getValue(false);
	}

	public void ReSet_IREDIRECT(String sValue)
	{
		mvarFields.get("IREDIRECT").setValue(sValue);
	}



    public void Set_IREDIRECT(String sValue)
    {
    	mvarFields.get("IREDIRECT").setValue(sValue);
    }



	public String CREDIRECT()
	{
                return (String)mvarFields.get("CREDIRECT").getValue(false);
	}

	public void ReSet_CREDIRECT(String sValue)
	{
		mvarFields.get("CREDIRECT").setValue(sValue);
	}



    public void Set_CREDIRECT(String sValue)
    {
    	mvarFields.get("CREDIRECT").setValue(sValue);
    }



	public String CHVREDIR01()
	{
                return (String)mvarFields.get("CHVREDIR01").getValue(false);
	}

	public void ReSet_CHVREDIR01(String sValue)
	{
		mvarFields.get("CHVREDIR01").setValue(sValue);
	}



    public void Set_CHVREDIR01(String sValue)
    {
    	mvarFields.get("CHVREDIR01").setValue(sValue);
    }



	public String CHVREDIR02()
	{
                return (String)mvarFields.get("CHVREDIR02").getValue(false);
	}

	public void ReSet_CHVREDIR02(String sValue)
	{
		mvarFields.get("CHVREDIR02").setValue(sValue);
	}



    public void Set_CHVREDIR02(String sValue)
    {
    	mvarFields.get("CHVREDIR02").setValue(sValue);
    }



	public String CHVREDIR03()
	{
                return (String)mvarFields.get("CHVREDIR03").getValue(false);
	}

	public void ReSet_CHVREDIR03(String sValue)
	{
		mvarFields.get("CHVREDIR03").setValue(sValue);
	}



    public void Set_CHVREDIR03(String sValue)
    {
    	mvarFields.get("CHVREDIR03").setValue(sValue);
    }



	public String CHVREDIR04()
	{
                return (String)mvarFields.get("CHVREDIR04").getValue(false);
	}

	public void ReSet_CHVREDIR04(String sValue)
	{
		mvarFields.get("CHVREDIR04").setValue(sValue);
	}



    public void Set_CHVREDIR04(String sValue)
    {
    	mvarFields.get("CHVREDIR04").setValue(sValue);
    }



	public String DTABERTURA()
	{
                return (String)mvarFields.get("DTABERTURA").getValue(false);
	}

	public void ReSet_DTABERTURA(String sValue)
	{
		mvarFields.get("DTABERTURA").setValue(sValue);
	}



    public void Set_DTABERTURA(String sValue)
    {
    	mvarFields.get("DTABERTURA").setValue(sValue);
    }



	public String Galerta()
	{
                return (String)mvarFields.get("Galerta").getValue(false);
	}

	public void ReSet_Galerta(String sValue)
	{
		mvarFields.get("Galerta").setValue(sValue);
	}



    public void Set_Galerta(String sValue)
    {
    	mvarFields.get("Galerta").setValue(sValue);
    }



	public String RP()
	{
                return (String)mvarFields.get("RP").getValue(false);
	}

	public void ReSet_RP(String sValue)
	{
		mvarFields.get("RP").setValue(sValue);
	}



    public void Set_RP(String sValue)
    {
    	mvarFields.get("RP").setValue(sValue);
    }



	public String DTALTRP()
	{
                return (String)mvarFields.get("DTALTRP").getValue(false);
	}

	public void ReSet_DTALTRP(String sValue)
	{
		mvarFields.get("DTALTRP").setValue(sValue);
	}



    public void Set_DTALTRP(String sValue)
    {
    	mvarFields.get("DTALTRP").setValue(sValue);
    }



	public String ANO1()
	{
                return (String)mvarFields.get("ANO1").getValue(false);
	}

	public void ReSet_ANO1(String sValue)
	{
		mvarFields.get("ANO1").setValue(sValue);
	}



    public void Set_ANO1(String sValue)
    {
    	mvarFields.get("ANO1").setValue(sValue);
    }



	public String ANO2()
	{
                return (String)mvarFields.get("ANO2").getValue(false);
	}

	public void ReSet_ANO2(String sValue)
	{
		mvarFields.get("ANO2").setValue(sValue);
	}



    public void Set_ANO2(String sValue)
    {
    	mvarFields.get("ANO2").setValue(sValue);
    }



	public String ANO3()
	{
                return (String)mvarFields.get("ANO3").getValue(false);
	}

	public void ReSet_ANO3(String sValue)
	{
		mvarFields.get("ANO3").setValue(sValue);
	}



    public void Set_ANO3(String sValue)
    {
    	mvarFields.get("ANO3").setValue(sValue);
    }



	public String GR1()
	{
                return (String)mvarFields.get("GR1").getValue(false);
	}

	public void ReSet_GR1(String sValue)
	{
		mvarFields.get("GR1").setValue(sValue);
	}



    public void Set_GR1(String sValue)
    {
    	mvarFields.get("GR1").setValue(sValue);
    }



	public String GR2()
	{
                return (String)mvarFields.get("GR2").getValue(false);
	}

	public void ReSet_GR2(String sValue)
	{
		mvarFields.get("GR2").setValue(sValue);
	}



    public void Set_GR2(String sValue)
    {
    	mvarFields.get("GR2").setValue(sValue);
    }



	public String GR3()
	{
                return (String)mvarFields.get("GR3").getValue(false);
	}

	public void ReSet_GR3(String sValue)
	{
		mvarFields.get("GR3").setValue(sValue);
	}



    public void Set_GR3(String sValue)
    {
    	mvarFields.get("GR3").setValue(sValue);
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

	    sXML.append("<GRUPOECON>" + GRUPOECON() + "</GRUPOECON>");

	    sXML.append("<SEGMICBS>" + SEGMICBS() + "</SEGMICBS>");

	    sXML.append("<SEGMRAT>" + SEGMRAT() + "</SEGMRAT>");

	    sXML.append("<DTSEGMENTO>" + DTSEGMENTO() + "</DTSEGMENTO>");

	    sXML.append("<VOLVENDAS>" + VOLVENDAS() + "</VOLVENDAS>");

	    sXML.append("<CLASSIFIC>" + CLASSIFIC() + "</CLASSIFIC>");

	    sXML.append("<NUIT>" + NUIT() + "</NUIT>");

	    sXML.append("<CAE>" + CAE() + "</CAE>");

	    sXML.append("<DTCAE>" + DTCAE() + "</DTCAE>");

	    sXML.append("<SECTOR>" + SECTOR() + "</SECTOR>");

	    sXML.append("<XNUCASSIG>" + XNUCASSIG() + "</XNUCASSIG>");

	    sXML.append("<GMODRAT>" + GMODRAT() + "</GMODRAT>");

	    sXML.append("<DTMODRAT>" + DTMODRAT() + "</DTMODRAT>");

	    sXML.append("<GR>" + GR() + "</GR>");

	    sXML.append("<DTGR>" + DTGR() + "</DTGR>");

	    sXML.append("<GRREVISTO>" + GRREVISTO() + "</GRREVISTO>");

	    sXML.append("<DTGRREVISTO>" + DTGRREVISTO() + "</DTGRREVISTO>");

	    sXML.append("<XNUCREVISAO>" + XNUCREVISAO() + "</XNUCREVISAO>");

	    sXML.append("<GRFINAL>" + GRFINAL() + "</GRFINAL>");

	    sXML.append("<DTGRFINAL>" + DTGRFINAL() + "</DTGRFINAL>");

	    sXML.append("<XNUCAPROV>" + XNUCAPROV() + "</XNUCAPROV>");

	    sXML.append("<DTULTDEST>" + DTULTDEST() + "</DTULTDEST>");

	    sXML.append("<DTULTDCLI>" + DTULTDCLI() + "</DTULTDCLI>");

	    sXML.append("<DTRVA>" + DTRVA() + "</DTRVA>");

	    sXML.append("<XNUCRVA>" + XNUCRVA() + "</XNUCRVA>");

	    sXML.append("<DTFECHOBAL>" + DTFECHOBAL() + "</DTFECHOBAL>");

	    sXML.append("<XNUCFECHOBAL>" + XNUCFECHOBAL() + "</XNUCFECHOBAL>");

	    sXML.append("<DTAPROVBAL>" + DTAPROVBAL() + "</DTAPROVBAL>");

	    sXML.append("<XNUCAROVBAL>" + XNUCAROVBAL() + "</XNUCAROVBAL>");

	    sXML.append("<IREDIRECT>" + IREDIRECT() + "</IREDIRECT>");

	    sXML.append("<CREDIRECT>" + CREDIRECT() + "</CREDIRECT>");

	    sXML.append("<CHVREDIR01>" + CHVREDIR01() + "</CHVREDIR01>");

	    sXML.append("<CHVREDIR02>" + CHVREDIR02() + "</CHVREDIR02>");

	    sXML.append("<CHVREDIR03>" + CHVREDIR03() + "</CHVREDIR03>");

	    sXML.append("<CHVREDIR04>" + CHVREDIR04() + "</CHVREDIR04>");

	    sXML.append("<DTABERTURA>" + DTABERTURA() + "</DTABERTURA>");

	    sXML.append("<Galerta>" + Galerta() + "</Galerta>");

	    sXML.append("<RP>" + RP() + "</RP>");

	    sXML.append("<DTALTRP>" + DTALTRP() + "</DTALTRP>");

	    sXML.append("<ANO1>" + ANO1() + "</ANO1>");

	    sXML.append("<ANO2>" + ANO2() + "</ANO2>");

	    sXML.append("<ANO3>" + ANO3() + "</ANO3>");

	    sXML.append("<GR1>" + GR1() + "</GR1>");

	    sXML.append("<GR2>" + GR2() + "</GR2>");

	    sXML.append("<GR3>" + GR3() + "</GR3>");

	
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

