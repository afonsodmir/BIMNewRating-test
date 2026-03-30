























































































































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

public class RACV7051
{
    private boolean mvarOccursSet;
    private String mvarOccursXML;
    private LinkedHashMap<String, MyType> mvarFields;

    public LinkedHashMap<String, MyType> Fields()
    {
        return mvarFields;
    }

    public RACV7051(SubFormatENum cSep)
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
        mvarFields.put("CAE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("CAE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CAE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TEMPLATE-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TEMPLATE-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("TEMPLATE-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TEMPLATE-DESC", cMyType);



        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ESTADO-S",cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ESTADO-CAPLIC", cMyType);

        cMyType = new MyType(4, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        mvarFields.put("ESTADO-MSG", cMyType);
		
		cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("ESTADO-DESC", cMyType);




















































































































        cMyType = new MyType(50, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("CIF", cMyType);

        cMyType = new MyType(15, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("EXERCICIO", cMyType);

        cMyType = new MyType(3, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("VERSAO", cMyType);

        cMyType = new MyType(10, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("CAE", cMyType);

        cMyType = new MyType(60, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("TEMPLATE", cMyType);

        cMyType = new MyType(20, TypeENum.Numeric, FormatENum.Pad_Left, SubFormatENum.None);
        
        mvarFields.put("ESTADO", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA000", cMyType);

        cMyType = new MyType(5, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA001", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA002", cMyType);

        cMyType = new MyType(4, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA003", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA008", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA009", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA010", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA011", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA012", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA013", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA014", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA015", cMyType);

        cMyType = new MyType(2, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA016", cMyType);

        cMyType = new MyType(6, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA017", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA018", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA019", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA020", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA021", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA022", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA023", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA024", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA025", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA026", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA027", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA028", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA029", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA030", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA031", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA032", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA033", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA034", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA035", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA036", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA037", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA038", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA039", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA040", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA041", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA042", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA043", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA044", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA045", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA046", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA047", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA048", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA049", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA050", cMyType);

        cMyType = new MyType(1000, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA051", cMyType);

        cMyType = new MyType(1000, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA052", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA053", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA054", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA055", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA056", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA057", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA058", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA059", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA060", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA061", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA062", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA063", cMyType);

        cMyType = new MyType(18, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA064", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA065", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA066", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA067", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA068", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA069", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA070", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA071", cMyType);

        cMyType = new MyType(1000, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA072", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA073", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA074", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA075", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA078", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA079", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA082", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA083", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA084", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA085", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA086", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA087", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA088", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA089", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA090", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA091", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA092", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA093", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA094", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA095", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA096", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA097", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA098", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA099", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA100", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA101", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA102", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA103", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA104", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA105", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA106", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA107", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA108", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA109", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA110", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA111", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA112", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA113", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA114", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA115", cMyType);

        cMyType = new MyType(1000, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA116", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA117", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA118", cMyType);

        cMyType = new MyType(100, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA119", cMyType);

        cMyType = new MyType(10, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA120", cMyType);

        cMyType = new MyType(1, TypeENum.Alpha, FormatENum.Pad_Right, SubFormatENum.None);
        mvarFields.put("RVA121", cMyType);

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


	public ErrorItem CAE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("CAE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("CAE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("CAE", (String) mvarFields.get("CAE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("CAE-MSG").getValue(false)), (String) mvarFields.get("CAE-DESC").getValue(false), "");

                return cError;
	}
	
	public String CAE()
	{
                return (String) mvarFields.get("CAE").getValue(false);
	}

	public void ReSet_CAE(String sValue)
	{
		mvarFields.get("CAE").setValue(sValue);
	}


    public void Set_CAE(String sValue)
    {
    	mvarFields.get("CAE").setValue(sValue);
    }
    
    public void Set_CAE_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("CAE-S").setValue(sAux);
    	mvarFields.get("CAE-CAPLIC").setValue(sAplication);
    	mvarFields.get("CAE-MSG").setValue(sMessage);
		mvarFields.get("CAE-DESC").setValue(sErrorDescription);
    }


	public ErrorItem TEMPLATE_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("TEMPLATE-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("TEMPLATE-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("TEMPLATE", (String) mvarFields.get("TEMPLATE-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("TEMPLATE-MSG").getValue(false)), (String) mvarFields.get("TEMPLATE-DESC").getValue(false), "");

                return cError;
	}
	
	public String TEMPLATE()
	{
                return (String) mvarFields.get("TEMPLATE").getValue(false);
	}

	public void ReSet_TEMPLATE(String sValue)
	{
		mvarFields.get("TEMPLATE").setValue(sValue);
	}


    public void Set_TEMPLATE(String sValue)
    {
    	mvarFields.get("TEMPLATE").setValue(sValue);
    }
    
    public void Set_TEMPLATE_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("TEMPLATE-S").setValue(sAux);
    	mvarFields.get("TEMPLATE-CAPLIC").setValue(sAplication);
    	mvarFields.get("TEMPLATE-MSG").setValue(sMessage);
		mvarFields.get("TEMPLATE-DESC").setValue(sErrorDescription);
    }


	public ErrorItem ESTADO_ERROR()
	{
		ErrorItem cError;
		String sAux;
		if (((String)mvarFields.get("ESTADO-CAPLIC").getValue(false)).trim().equals(""))
		{ 
                   sAux ="RA";
		}
		else
		{
                   sAux = (String) mvarFields.get("ESTADO-CAPLIC").getValue(false);
		}
                cError = new ErrorItem("ESTADO", (String) mvarFields.get("ESTADO-S").getValue(false), sAux, Convert.str2int((String)mvarFields.get("ESTADO-MSG").getValue(false)), (String) mvarFields.get("ESTADO-DESC").getValue(false), "");

                return cError;
	}
	
	public String ESTADO()
	{
                return (String) mvarFields.get("ESTADO").getValue(false);
	}

	public void ReSet_ESTADO(String sValue)
	{
		mvarFields.get("ESTADO").setValue(sValue);
	}


    public void Set_ESTADO(String sValue)
    {
    	mvarFields.get("ESTADO").setValue(sValue);
    }
    
    public void Set_ESTADO_Error(boolean bStatus, String sAplication, String sMessage, String sErrorDescription)
    {
    	String sAux = bStatus ? "1" : "0";
    	
    	mvarFields.get("ESTADO-S").setValue(sAux);
    	mvarFields.get("ESTADO-CAPLIC").setValue(sAplication);
    	mvarFields.get("ESTADO-MSG").setValue(sMessage);
		mvarFields.get("ESTADO-DESC").setValue(sErrorDescription);
    }



	public String RVA000()
	{
                return (String)mvarFields.get("RVA000").getValue(false);
	}

	public void ReSet_RVA000(String sValue)
	{
		mvarFields.get("RVA000").setValue(sValue);
	}



    public void Set_RVA000(String sValue)
    {
    	mvarFields.get("RVA000").setValue(sValue);
    }



	public String RVA001()
	{
                return (String)mvarFields.get("RVA001").getValue(false);
	}

	public void ReSet_RVA001(String sValue)
	{
		mvarFields.get("RVA001").setValue(sValue);
	}



    public void Set_RVA001(String sValue)
    {
    	mvarFields.get("RVA001").setValue(sValue);
    }



	public String RVA002()
	{
                return (String)mvarFields.get("RVA002").getValue(false);
	}

	public void ReSet_RVA002(String sValue)
	{
		mvarFields.get("RVA002").setValue(sValue);
	}



    public void Set_RVA002(String sValue)
    {
    	mvarFields.get("RVA002").setValue(sValue);
    }



	public String RVA003()
	{
                return (String)mvarFields.get("RVA003").getValue(false);
	}

	public void ReSet_RVA003(String sValue)
	{
		mvarFields.get("RVA003").setValue(sValue);
	}



    public void Set_RVA003(String sValue)
    {
    	mvarFields.get("RVA003").setValue(sValue);
    }



	public String RVA008()
	{
                return (String)mvarFields.get("RVA008").getValue(false);
	}

	public void ReSet_RVA008(String sValue)
	{
		mvarFields.get("RVA008").setValue(sValue);
	}



    public void Set_RVA008(String sValue)
    {
    	mvarFields.get("RVA008").setValue(sValue);
    }



	public String RVA009()
	{
                return (String)mvarFields.get("RVA009").getValue(false);
	}

	public void ReSet_RVA009(String sValue)
	{
		mvarFields.get("RVA009").setValue(sValue);
	}



    public void Set_RVA009(String sValue)
    {
    	mvarFields.get("RVA009").setValue(sValue);
    }



	public String RVA010()
	{
                return (String)mvarFields.get("RVA010").getValue(false);
	}

	public void ReSet_RVA010(String sValue)
	{
		mvarFields.get("RVA010").setValue(sValue);
	}



    public void Set_RVA010(String sValue)
    {
    	mvarFields.get("RVA010").setValue(sValue);
    }



	public String RVA011()
	{
                return (String)mvarFields.get("RVA011").getValue(false);
	}

	public void ReSet_RVA011(String sValue)
	{
		mvarFields.get("RVA011").setValue(sValue);
	}



    public void Set_RVA011(String sValue)
    {
    	mvarFields.get("RVA011").setValue(sValue);
    }



	public String RVA012()
	{
                return (String)mvarFields.get("RVA012").getValue(false);
	}

	public void ReSet_RVA012(String sValue)
	{
		mvarFields.get("RVA012").setValue(sValue);
	}



    public void Set_RVA012(String sValue)
    {
    	mvarFields.get("RVA012").setValue(sValue);
    }



	public String RVA013()
	{
                return (String)mvarFields.get("RVA013").getValue(false);
	}

	public void ReSet_RVA013(String sValue)
	{
		mvarFields.get("RVA013").setValue(sValue);
	}



    public void Set_RVA013(String sValue)
    {
    	mvarFields.get("RVA013").setValue(sValue);
    }



	public String RVA014()
	{
                return (String)mvarFields.get("RVA014").getValue(false);
	}

	public void ReSet_RVA014(String sValue)
	{
		mvarFields.get("RVA014").setValue(sValue);
	}



    public void Set_RVA014(String sValue)
    {
    	mvarFields.get("RVA014").setValue(sValue);
    }



	public String RVA015()
	{
                return (String)mvarFields.get("RVA015").getValue(false);
	}

	public void ReSet_RVA015(String sValue)
	{
		mvarFields.get("RVA015").setValue(sValue);
	}



    public void Set_RVA015(String sValue)
    {
    	mvarFields.get("RVA015").setValue(sValue);
    }



	public String RVA016()
	{
                return (String)mvarFields.get("RVA016").getValue(false);
	}

	public void ReSet_RVA016(String sValue)
	{
		mvarFields.get("RVA016").setValue(sValue);
	}



    public void Set_RVA016(String sValue)
    {
    	mvarFields.get("RVA016").setValue(sValue);
    }



	public String RVA017()
	{
                return (String)mvarFields.get("RVA017").getValue(false);
	}

	public void ReSet_RVA017(String sValue)
	{
		mvarFields.get("RVA017").setValue(sValue);
	}



    public void Set_RVA017(String sValue)
    {
    	mvarFields.get("RVA017").setValue(sValue);
    }



	public String RVA018()
	{
                return (String)mvarFields.get("RVA018").getValue(false);
	}

	public void ReSet_RVA018(String sValue)
	{
		mvarFields.get("RVA018").setValue(sValue);
	}



    public void Set_RVA018(String sValue)
    {
    	mvarFields.get("RVA018").setValue(sValue);
    }



	public String RVA019()
	{
                return (String)mvarFields.get("RVA019").getValue(false);
	}

	public void ReSet_RVA019(String sValue)
	{
		mvarFields.get("RVA019").setValue(sValue);
	}



    public void Set_RVA019(String sValue)
    {
    	mvarFields.get("RVA019").setValue(sValue);
    }



	public String RVA020()
	{
                return (String)mvarFields.get("RVA020").getValue(false);
	}

	public void ReSet_RVA020(String sValue)
	{
		mvarFields.get("RVA020").setValue(sValue);
	}



    public void Set_RVA020(String sValue)
    {
    	mvarFields.get("RVA020").setValue(sValue);
    }



	public String RVA021()
	{
                return (String)mvarFields.get("RVA021").getValue(false);
	}

	public void ReSet_RVA021(String sValue)
	{
		mvarFields.get("RVA021").setValue(sValue);
	}



    public void Set_RVA021(String sValue)
    {
    	mvarFields.get("RVA021").setValue(sValue);
    }



	public String RVA022()
	{
                return (String)mvarFields.get("RVA022").getValue(false);
	}

	public void ReSet_RVA022(String sValue)
	{
		mvarFields.get("RVA022").setValue(sValue);
	}



    public void Set_RVA022(String sValue)
    {
    	mvarFields.get("RVA022").setValue(sValue);
    }



	public String RVA023()
	{
                return (String)mvarFields.get("RVA023").getValue(false);
	}

	public void ReSet_RVA023(String sValue)
	{
		mvarFields.get("RVA023").setValue(sValue);
	}



    public void Set_RVA023(String sValue)
    {
    	mvarFields.get("RVA023").setValue(sValue);
    }



	public String RVA024()
	{
                return (String)mvarFields.get("RVA024").getValue(false);
	}

	public void ReSet_RVA024(String sValue)
	{
		mvarFields.get("RVA024").setValue(sValue);
	}



    public void Set_RVA024(String sValue)
    {
    	mvarFields.get("RVA024").setValue(sValue);
    }



	public String RVA025()
	{
                return (String)mvarFields.get("RVA025").getValue(false);
	}

	public void ReSet_RVA025(String sValue)
	{
		mvarFields.get("RVA025").setValue(sValue);
	}



    public void Set_RVA025(String sValue)
    {
    	mvarFields.get("RVA025").setValue(sValue);
    }



	public String RVA026()
	{
                return (String)mvarFields.get("RVA026").getValue(false);
	}

	public void ReSet_RVA026(String sValue)
	{
		mvarFields.get("RVA026").setValue(sValue);
	}



    public void Set_RVA026(String sValue)
    {
    	mvarFields.get("RVA026").setValue(sValue);
    }



	public String RVA027()
	{
                return (String)mvarFields.get("RVA027").getValue(false);
	}

	public void ReSet_RVA027(String sValue)
	{
		mvarFields.get("RVA027").setValue(sValue);
	}



    public void Set_RVA027(String sValue)
    {
    	mvarFields.get("RVA027").setValue(sValue);
    }



	public String RVA028()
	{
                return (String)mvarFields.get("RVA028").getValue(false);
	}

	public void ReSet_RVA028(String sValue)
	{
		mvarFields.get("RVA028").setValue(sValue);
	}



    public void Set_RVA028(String sValue)
    {
    	mvarFields.get("RVA028").setValue(sValue);
    }



	public String RVA029()
	{
                return (String)mvarFields.get("RVA029").getValue(false);
	}

	public void ReSet_RVA029(String sValue)
	{
		mvarFields.get("RVA029").setValue(sValue);
	}



    public void Set_RVA029(String sValue)
    {
    	mvarFields.get("RVA029").setValue(sValue);
    }



	public String RVA030()
	{
                return (String)mvarFields.get("RVA030").getValue(false);
	}

	public void ReSet_RVA030(String sValue)
	{
		mvarFields.get("RVA030").setValue(sValue);
	}



    public void Set_RVA030(String sValue)
    {
    	mvarFields.get("RVA030").setValue(sValue);
    }



	public String RVA031()
	{
                return (String)mvarFields.get("RVA031").getValue(false);
	}

	public void ReSet_RVA031(String sValue)
	{
		mvarFields.get("RVA031").setValue(sValue);
	}



    public void Set_RVA031(String sValue)
    {
    	mvarFields.get("RVA031").setValue(sValue);
    }



	public String RVA032()
	{
                return (String)mvarFields.get("RVA032").getValue(false);
	}

	public void ReSet_RVA032(String sValue)
	{
		mvarFields.get("RVA032").setValue(sValue);
	}



    public void Set_RVA032(String sValue)
    {
    	mvarFields.get("RVA032").setValue(sValue);
    }



	public String RVA033()
	{
                return (String)mvarFields.get("RVA033").getValue(false);
	}

	public void ReSet_RVA033(String sValue)
	{
		mvarFields.get("RVA033").setValue(sValue);
	}



    public void Set_RVA033(String sValue)
    {
    	mvarFields.get("RVA033").setValue(sValue);
    }



	public String RVA034()
	{
                return (String)mvarFields.get("RVA034").getValue(false);
	}

	public void ReSet_RVA034(String sValue)
	{
		mvarFields.get("RVA034").setValue(sValue);
	}



    public void Set_RVA034(String sValue)
    {
    	mvarFields.get("RVA034").setValue(sValue);
    }



	public String RVA035()
	{
                return (String)mvarFields.get("RVA035").getValue(false);
	}

	public void ReSet_RVA035(String sValue)
	{
		mvarFields.get("RVA035").setValue(sValue);
	}



    public void Set_RVA035(String sValue)
    {
    	mvarFields.get("RVA035").setValue(sValue);
    }



	public String RVA036()
	{
                return (String)mvarFields.get("RVA036").getValue(false);
	}

	public void ReSet_RVA036(String sValue)
	{
		mvarFields.get("RVA036").setValue(sValue);
	}



    public void Set_RVA036(String sValue)
    {
    	mvarFields.get("RVA036").setValue(sValue);
    }



	public String RVA037()
	{
                return (String)mvarFields.get("RVA037").getValue(false);
	}

	public void ReSet_RVA037(String sValue)
	{
		mvarFields.get("RVA037").setValue(sValue);
	}



    public void Set_RVA037(String sValue)
    {
    	mvarFields.get("RVA037").setValue(sValue);
    }



	public String RVA038()
	{
                return (String)mvarFields.get("RVA038").getValue(false);
	}

	public void ReSet_RVA038(String sValue)
	{
		mvarFields.get("RVA038").setValue(sValue);
	}



    public void Set_RVA038(String sValue)
    {
    	mvarFields.get("RVA038").setValue(sValue);
    }



	public String RVA039()
	{
                return (String)mvarFields.get("RVA039").getValue(false);
	}

	public void ReSet_RVA039(String sValue)
	{
		mvarFields.get("RVA039").setValue(sValue);
	}



    public void Set_RVA039(String sValue)
    {
    	mvarFields.get("RVA039").setValue(sValue);
    }



	public String RVA040()
	{
                return (String)mvarFields.get("RVA040").getValue(false);
	}

	public void ReSet_RVA040(String sValue)
	{
		mvarFields.get("RVA040").setValue(sValue);
	}



    public void Set_RVA040(String sValue)
    {
    	mvarFields.get("RVA040").setValue(sValue);
    }



	public String RVA041()
	{
                return (String)mvarFields.get("RVA041").getValue(false);
	}

	public void ReSet_RVA041(String sValue)
	{
		mvarFields.get("RVA041").setValue(sValue);
	}



    public void Set_RVA041(String sValue)
    {
    	mvarFields.get("RVA041").setValue(sValue);
    }



	public String RVA042()
	{
                return (String)mvarFields.get("RVA042").getValue(false);
	}

	public void ReSet_RVA042(String sValue)
	{
		mvarFields.get("RVA042").setValue(sValue);
	}



    public void Set_RVA042(String sValue)
    {
    	mvarFields.get("RVA042").setValue(sValue);
    }



	public String RVA043()
	{
                return (String)mvarFields.get("RVA043").getValue(false);
	}

	public void ReSet_RVA043(String sValue)
	{
		mvarFields.get("RVA043").setValue(sValue);
	}



    public void Set_RVA043(String sValue)
    {
    	mvarFields.get("RVA043").setValue(sValue);
    }



	public String RVA044()
	{
                return (String)mvarFields.get("RVA044").getValue(false);
	}

	public void ReSet_RVA044(String sValue)
	{
		mvarFields.get("RVA044").setValue(sValue);
	}



    public void Set_RVA044(String sValue)
    {
    	mvarFields.get("RVA044").setValue(sValue);
    }



	public String RVA045()
	{
                return (String)mvarFields.get("RVA045").getValue(false);
	}

	public void ReSet_RVA045(String sValue)
	{
		mvarFields.get("RVA045").setValue(sValue);
	}



    public void Set_RVA045(String sValue)
    {
    	mvarFields.get("RVA045").setValue(sValue);
    }



	public String RVA046()
	{
                return (String)mvarFields.get("RVA046").getValue(false);
	}

	public void ReSet_RVA046(String sValue)
	{
		mvarFields.get("RVA046").setValue(sValue);
	}



    public void Set_RVA046(String sValue)
    {
    	mvarFields.get("RVA046").setValue(sValue);
    }



	public String RVA047()
	{
                return (String)mvarFields.get("RVA047").getValue(false);
	}

	public void ReSet_RVA047(String sValue)
	{
		mvarFields.get("RVA047").setValue(sValue);
	}



    public void Set_RVA047(String sValue)
    {
    	mvarFields.get("RVA047").setValue(sValue);
    }



	public String RVA048()
	{
                return (String)mvarFields.get("RVA048").getValue(false);
	}

	public void ReSet_RVA048(String sValue)
	{
		mvarFields.get("RVA048").setValue(sValue);
	}



    public void Set_RVA048(String sValue)
    {
    	mvarFields.get("RVA048").setValue(sValue);
    }



	public String RVA049()
	{
                return (String)mvarFields.get("RVA049").getValue(false);
	}

	public void ReSet_RVA049(String sValue)
	{
		mvarFields.get("RVA049").setValue(sValue);
	}



    public void Set_RVA049(String sValue)
    {
    	mvarFields.get("RVA049").setValue(sValue);
    }



	public String RVA050()
	{
                return (String)mvarFields.get("RVA050").getValue(false);
	}

	public void ReSet_RVA050(String sValue)
	{
		mvarFields.get("RVA050").setValue(sValue);
	}



    public void Set_RVA050(String sValue)
    {
    	mvarFields.get("RVA050").setValue(sValue);
    }



	public String RVA051()
	{
                return (String)mvarFields.get("RVA051").getValue(false);
	}

	public void ReSet_RVA051(String sValue)
	{
		mvarFields.get("RVA051").setValue(sValue);
	}



    public void Set_RVA051(String sValue)
    {
    	mvarFields.get("RVA051").setValue(sValue);
    }



	public String RVA052()
	{
                return (String)mvarFields.get("RVA052").getValue(false);
	}

	public void ReSet_RVA052(String sValue)
	{
		mvarFields.get("RVA052").setValue(sValue);
	}



    public void Set_RVA052(String sValue)
    {
    	mvarFields.get("RVA052").setValue(sValue);
    }



	public String RVA053()
	{
                return (String)mvarFields.get("RVA053").getValue(false);
	}

	public void ReSet_RVA053(String sValue)
	{
		mvarFields.get("RVA053").setValue(sValue);
	}



    public void Set_RVA053(String sValue)
    {
    	mvarFields.get("RVA053").setValue(sValue);
    }



	public String RVA054()
	{
                return (String)mvarFields.get("RVA054").getValue(false);
	}

	public void ReSet_RVA054(String sValue)
	{
		mvarFields.get("RVA054").setValue(sValue);
	}



    public void Set_RVA054(String sValue)
    {
    	mvarFields.get("RVA054").setValue(sValue);
    }



	public String RVA055()
	{
                return (String)mvarFields.get("RVA055").getValue(false);
	}

	public void ReSet_RVA055(String sValue)
	{
		mvarFields.get("RVA055").setValue(sValue);
	}



    public void Set_RVA055(String sValue)
    {
    	mvarFields.get("RVA055").setValue(sValue);
    }



	public String RVA056()
	{
                return (String)mvarFields.get("RVA056").getValue(false);
	}

	public void ReSet_RVA056(String sValue)
	{
		mvarFields.get("RVA056").setValue(sValue);
	}



    public void Set_RVA056(String sValue)
    {
    	mvarFields.get("RVA056").setValue(sValue);
    }



	public String RVA057()
	{
                return (String)mvarFields.get("RVA057").getValue(false);
	}

	public void ReSet_RVA057(String sValue)
	{
		mvarFields.get("RVA057").setValue(sValue);
	}



    public void Set_RVA057(String sValue)
    {
    	mvarFields.get("RVA057").setValue(sValue);
    }



	public String RVA058()
	{
                return (String)mvarFields.get("RVA058").getValue(false);
	}

	public void ReSet_RVA058(String sValue)
	{
		mvarFields.get("RVA058").setValue(sValue);
	}



    public void Set_RVA058(String sValue)
    {
    	mvarFields.get("RVA058").setValue(sValue);
    }



	public String RVA059()
	{
                return (String)mvarFields.get("RVA059").getValue(false);
	}

	public void ReSet_RVA059(String sValue)
	{
		mvarFields.get("RVA059").setValue(sValue);
	}



    public void Set_RVA059(String sValue)
    {
    	mvarFields.get("RVA059").setValue(sValue);
    }



	public String RVA060()
	{
                return (String)mvarFields.get("RVA060").getValue(false);
	}

	public void ReSet_RVA060(String sValue)
	{
		mvarFields.get("RVA060").setValue(sValue);
	}



    public void Set_RVA060(String sValue)
    {
    	mvarFields.get("RVA060").setValue(sValue);
    }



	public String RVA061()
	{
                return (String)mvarFields.get("RVA061").getValue(false);
	}

	public void ReSet_RVA061(String sValue)
	{
		mvarFields.get("RVA061").setValue(sValue);
	}



    public void Set_RVA061(String sValue)
    {
    	mvarFields.get("RVA061").setValue(sValue);
    }



	public String RVA062()
	{
                return (String)mvarFields.get("RVA062").getValue(false);
	}

	public void ReSet_RVA062(String sValue)
	{
		mvarFields.get("RVA062").setValue(sValue);
	}



    public void Set_RVA062(String sValue)
    {
    	mvarFields.get("RVA062").setValue(sValue);
    }



	public String RVA063()
	{
                return (String)mvarFields.get("RVA063").getValue(false);
	}

	public void ReSet_RVA063(String sValue)
	{
		mvarFields.get("RVA063").setValue(sValue);
	}



    public void Set_RVA063(String sValue)
    {
    	mvarFields.get("RVA063").setValue(sValue);
    }



	public String RVA064()
	{
                return (String)mvarFields.get("RVA064").getValue(false);
	}

	public void ReSet_RVA064(String sValue)
	{
		mvarFields.get("RVA064").setValue(sValue);
	}



    public void Set_RVA064(String sValue)
    {
    	mvarFields.get("RVA064").setValue(sValue);
    }



	public String RVA065()
	{
                return (String)mvarFields.get("RVA065").getValue(false);
	}

	public void ReSet_RVA065(String sValue)
	{
		mvarFields.get("RVA065").setValue(sValue);
	}



    public void Set_RVA065(String sValue)
    {
    	mvarFields.get("RVA065").setValue(sValue);
    }



	public String RVA066()
	{
                return (String)mvarFields.get("RVA066").getValue(false);
	}

	public void ReSet_RVA066(String sValue)
	{
		mvarFields.get("RVA066").setValue(sValue);
	}



    public void Set_RVA066(String sValue)
    {
    	mvarFields.get("RVA066").setValue(sValue);
    }



	public String RVA067()
	{
                return (String)mvarFields.get("RVA067").getValue(false);
	}

	public void ReSet_RVA067(String sValue)
	{
		mvarFields.get("RVA067").setValue(sValue);
	}



    public void Set_RVA067(String sValue)
    {
    	mvarFields.get("RVA067").setValue(sValue);
    }



	public String RVA068()
	{
                return (String)mvarFields.get("RVA068").getValue(false);
	}

	public void ReSet_RVA068(String sValue)
	{
		mvarFields.get("RVA068").setValue(sValue);
	}



    public void Set_RVA068(String sValue)
    {
    	mvarFields.get("RVA068").setValue(sValue);
    }



	public String RVA069()
	{
                return (String)mvarFields.get("RVA069").getValue(false);
	}

	public void ReSet_RVA069(String sValue)
	{
		mvarFields.get("RVA069").setValue(sValue);
	}



    public void Set_RVA069(String sValue)
    {
    	mvarFields.get("RVA069").setValue(sValue);
    }



	public String RVA070()
	{
                return (String)mvarFields.get("RVA070").getValue(false);
	}

	public void ReSet_RVA070(String sValue)
	{
		mvarFields.get("RVA070").setValue(sValue);
	}



    public void Set_RVA070(String sValue)
    {
    	mvarFields.get("RVA070").setValue(sValue);
    }



	public String RVA071()
	{
                return (String)mvarFields.get("RVA071").getValue(false);
	}

	public void ReSet_RVA071(String sValue)
	{
		mvarFields.get("RVA071").setValue(sValue);
	}



    public void Set_RVA071(String sValue)
    {
    	mvarFields.get("RVA071").setValue(sValue);
    }



	public String RVA072()
	{
                return (String)mvarFields.get("RVA072").getValue(false);
	}

	public void ReSet_RVA072(String sValue)
	{
		mvarFields.get("RVA072").setValue(sValue);
	}



    public void Set_RVA072(String sValue)
    {
    	mvarFields.get("RVA072").setValue(sValue);
    }



	public String RVA073()
	{
                return (String)mvarFields.get("RVA073").getValue(false);
	}

	public void ReSet_RVA073(String sValue)
	{
		mvarFields.get("RVA073").setValue(sValue);
	}



    public void Set_RVA073(String sValue)
    {
    	mvarFields.get("RVA073").setValue(sValue);
    }



	public String RVA074()
	{
                return (String)mvarFields.get("RVA074").getValue(false);
	}

	public void ReSet_RVA074(String sValue)
	{
		mvarFields.get("RVA074").setValue(sValue);
	}



    public void Set_RVA074(String sValue)
    {
    	mvarFields.get("RVA074").setValue(sValue);
    }



	public String RVA075()
	{
                return (String)mvarFields.get("RVA075").getValue(false);
	}

	public void ReSet_RVA075(String sValue)
	{
		mvarFields.get("RVA075").setValue(sValue);
	}



    public void Set_RVA075(String sValue)
    {
    	mvarFields.get("RVA075").setValue(sValue);
    }



	public String RVA078()
	{
                return (String)mvarFields.get("RVA078").getValue(false);
	}

	public void ReSet_RVA078(String sValue)
	{
		mvarFields.get("RVA078").setValue(sValue);
	}



    public void Set_RVA078(String sValue)
    {
    	mvarFields.get("RVA078").setValue(sValue);
    }



	public String RVA079()
	{
                return (String)mvarFields.get("RVA079").getValue(false);
	}

	public void ReSet_RVA079(String sValue)
	{
		mvarFields.get("RVA079").setValue(sValue);
	}



    public void Set_RVA079(String sValue)
    {
    	mvarFields.get("RVA079").setValue(sValue);
    }



	public String RVA082()
	{
                return (String)mvarFields.get("RVA082").getValue(false);
	}

	public void ReSet_RVA082(String sValue)
	{
		mvarFields.get("RVA082").setValue(sValue);
	}



    public void Set_RVA082(String sValue)
    {
    	mvarFields.get("RVA082").setValue(sValue);
    }



	public String RVA083()
	{
                return (String)mvarFields.get("RVA083").getValue(false);
	}

	public void ReSet_RVA083(String sValue)
	{
		mvarFields.get("RVA083").setValue(sValue);
	}



    public void Set_RVA083(String sValue)
    {
    	mvarFields.get("RVA083").setValue(sValue);
    }



	public String RVA084()
	{
                return (String)mvarFields.get("RVA084").getValue(false);
	}

	public void ReSet_RVA084(String sValue)
	{
		mvarFields.get("RVA084").setValue(sValue);
	}



    public void Set_RVA084(String sValue)
    {
    	mvarFields.get("RVA084").setValue(sValue);
    }



	public String RVA085()
	{
                return (String)mvarFields.get("RVA085").getValue(false);
	}

	public void ReSet_RVA085(String sValue)
	{
		mvarFields.get("RVA085").setValue(sValue);
	}



    public void Set_RVA085(String sValue)
    {
    	mvarFields.get("RVA085").setValue(sValue);
    }



	public String RVA086()
	{
                return (String)mvarFields.get("RVA086").getValue(false);
	}

	public void ReSet_RVA086(String sValue)
	{
		mvarFields.get("RVA086").setValue(sValue);
	}



    public void Set_RVA086(String sValue)
    {
    	mvarFields.get("RVA086").setValue(sValue);
    }



	public String RVA087()
	{
                return (String)mvarFields.get("RVA087").getValue(false);
	}

	public void ReSet_RVA087(String sValue)
	{
		mvarFields.get("RVA087").setValue(sValue);
	}



    public void Set_RVA087(String sValue)
    {
    	mvarFields.get("RVA087").setValue(sValue);
    }



	public String RVA088()
	{
                return (String)mvarFields.get("RVA088").getValue(false);
	}

	public void ReSet_RVA088(String sValue)
	{
		mvarFields.get("RVA088").setValue(sValue);
	}



    public void Set_RVA088(String sValue)
    {
    	mvarFields.get("RVA088").setValue(sValue);
    }



	public String RVA089()
	{
                return (String)mvarFields.get("RVA089").getValue(false);
	}

	public void ReSet_RVA089(String sValue)
	{
		mvarFields.get("RVA089").setValue(sValue);
	}



    public void Set_RVA089(String sValue)
    {
    	mvarFields.get("RVA089").setValue(sValue);
    }



	public String RVA090()
	{
                return (String)mvarFields.get("RVA090").getValue(false);
	}

	public void ReSet_RVA090(String sValue)
	{
		mvarFields.get("RVA090").setValue(sValue);
	}



    public void Set_RVA090(String sValue)
    {
    	mvarFields.get("RVA090").setValue(sValue);
    }



	public String RVA091()
	{
                return (String)mvarFields.get("RVA091").getValue(false);
	}

	public void ReSet_RVA091(String sValue)
	{
		mvarFields.get("RVA091").setValue(sValue);
	}



    public void Set_RVA091(String sValue)
    {
    	mvarFields.get("RVA091").setValue(sValue);
    }



	public String RVA092()
	{
                return (String)mvarFields.get("RVA092").getValue(false);
	}

	public void ReSet_RVA092(String sValue)
	{
		mvarFields.get("RVA092").setValue(sValue);
	}



    public void Set_RVA092(String sValue)
    {
    	mvarFields.get("RVA092").setValue(sValue);
    }



	public String RVA093()
	{
                return (String)mvarFields.get("RVA093").getValue(false);
	}

	public void ReSet_RVA093(String sValue)
	{
		mvarFields.get("RVA093").setValue(sValue);
	}



    public void Set_RVA093(String sValue)
    {
    	mvarFields.get("RVA093").setValue(sValue);
    }



	public String RVA094()
	{
                return (String)mvarFields.get("RVA094").getValue(false);
	}

	public void ReSet_RVA094(String sValue)
	{
		mvarFields.get("RVA094").setValue(sValue);
	}



    public void Set_RVA094(String sValue)
    {
    	mvarFields.get("RVA094").setValue(sValue);
    }



	public String RVA095()
	{
                return (String)mvarFields.get("RVA095").getValue(false);
	}

	public void ReSet_RVA095(String sValue)
	{
		mvarFields.get("RVA095").setValue(sValue);
	}



    public void Set_RVA095(String sValue)
    {
    	mvarFields.get("RVA095").setValue(sValue);
    }



	public String RVA096()
	{
                return (String)mvarFields.get("RVA096").getValue(false);
	}

	public void ReSet_RVA096(String sValue)
	{
		mvarFields.get("RVA096").setValue(sValue);
	}



    public void Set_RVA096(String sValue)
    {
    	mvarFields.get("RVA096").setValue(sValue);
    }



	public String RVA097()
	{
                return (String)mvarFields.get("RVA097").getValue(false);
	}

	public void ReSet_RVA097(String sValue)
	{
		mvarFields.get("RVA097").setValue(sValue);
	}



    public void Set_RVA097(String sValue)
    {
    	mvarFields.get("RVA097").setValue(sValue);
    }



	public String RVA098()
	{
                return (String)mvarFields.get("RVA098").getValue(false);
	}

	public void ReSet_RVA098(String sValue)
	{
		mvarFields.get("RVA098").setValue(sValue);
	}



    public void Set_RVA098(String sValue)
    {
    	mvarFields.get("RVA098").setValue(sValue);
    }



	public String RVA099()
	{
                return (String)mvarFields.get("RVA099").getValue(false);
	}

	public void ReSet_RVA099(String sValue)
	{
		mvarFields.get("RVA099").setValue(sValue);
	}



    public void Set_RVA099(String sValue)
    {
    	mvarFields.get("RVA099").setValue(sValue);
    }



	public String RVA100()
	{
                return (String)mvarFields.get("RVA100").getValue(false);
	}

	public void ReSet_RVA100(String sValue)
	{
		mvarFields.get("RVA100").setValue(sValue);
	}



    public void Set_RVA100(String sValue)
    {
    	mvarFields.get("RVA100").setValue(sValue);
    }



	public String RVA101()
	{
                return (String)mvarFields.get("RVA101").getValue(false);
	}

	public void ReSet_RVA101(String sValue)
	{
		mvarFields.get("RVA101").setValue(sValue);
	}



    public void Set_RVA101(String sValue)
    {
    	mvarFields.get("RVA101").setValue(sValue);
    }



	public String RVA102()
	{
                return (String)mvarFields.get("RVA102").getValue(false);
	}

	public void ReSet_RVA102(String sValue)
	{
		mvarFields.get("RVA102").setValue(sValue);
	}



    public void Set_RVA102(String sValue)
    {
    	mvarFields.get("RVA102").setValue(sValue);
    }



	public String RVA103()
	{
                return (String)mvarFields.get("RVA103").getValue(false);
	}

	public void ReSet_RVA103(String sValue)
	{
		mvarFields.get("RVA103").setValue(sValue);
	}



    public void Set_RVA103(String sValue)
    {
    	mvarFields.get("RVA103").setValue(sValue);
    }



	public String RVA104()
	{
                return (String)mvarFields.get("RVA104").getValue(false);
	}

	public void ReSet_RVA104(String sValue)
	{
		mvarFields.get("RVA104").setValue(sValue);
	}



    public void Set_RVA104(String sValue)
    {
    	mvarFields.get("RVA104").setValue(sValue);
    }



	public String RVA105()
	{
                return (String)mvarFields.get("RVA105").getValue(false);
	}

	public void ReSet_RVA105(String sValue)
	{
		mvarFields.get("RVA105").setValue(sValue);
	}



    public void Set_RVA105(String sValue)
    {
    	mvarFields.get("RVA105").setValue(sValue);
    }



	public String RVA106()
	{
                return (String)mvarFields.get("RVA106").getValue(false);
	}

	public void ReSet_RVA106(String sValue)
	{
		mvarFields.get("RVA106").setValue(sValue);
	}



    public void Set_RVA106(String sValue)
    {
    	mvarFields.get("RVA106").setValue(sValue);
    }



	public String RVA107()
	{
                return (String)mvarFields.get("RVA107").getValue(false);
	}

	public void ReSet_RVA107(String sValue)
	{
		mvarFields.get("RVA107").setValue(sValue);
	}



    public void Set_RVA107(String sValue)
    {
    	mvarFields.get("RVA107").setValue(sValue);
    }



	public String RVA108()
	{
                return (String)mvarFields.get("RVA108").getValue(false);
	}

	public void ReSet_RVA108(String sValue)
	{
		mvarFields.get("RVA108").setValue(sValue);
	}



    public void Set_RVA108(String sValue)
    {
    	mvarFields.get("RVA108").setValue(sValue);
    }



	public String RVA109()
	{
                return (String)mvarFields.get("RVA109").getValue(false);
	}

	public void ReSet_RVA109(String sValue)
	{
		mvarFields.get("RVA109").setValue(sValue);
	}



    public void Set_RVA109(String sValue)
    {
    	mvarFields.get("RVA109").setValue(sValue);
    }



	public String RVA110()
	{
                return (String)mvarFields.get("RVA110").getValue(false);
	}

	public void ReSet_RVA110(String sValue)
	{
		mvarFields.get("RVA110").setValue(sValue);
	}



    public void Set_RVA110(String sValue)
    {
    	mvarFields.get("RVA110").setValue(sValue);
    }



	public String RVA111()
	{
                return (String)mvarFields.get("RVA111").getValue(false);
	}

	public void ReSet_RVA111(String sValue)
	{
		mvarFields.get("RVA111").setValue(sValue);
	}



    public void Set_RVA111(String sValue)
    {
    	mvarFields.get("RVA111").setValue(sValue);
    }



	public String RVA112()
	{
                return (String)mvarFields.get("RVA112").getValue(false);
	}

	public void ReSet_RVA112(String sValue)
	{
		mvarFields.get("RVA112").setValue(sValue);
	}



    public void Set_RVA112(String sValue)
    {
    	mvarFields.get("RVA112").setValue(sValue);
    }



	public String RVA113()
	{
                return (String)mvarFields.get("RVA113").getValue(false);
	}

	public void ReSet_RVA113(String sValue)
	{
		mvarFields.get("RVA113").setValue(sValue);
	}



    public void Set_RVA113(String sValue)
    {
    	mvarFields.get("RVA113").setValue(sValue);
    }



	public String RVA114()
	{
                return (String)mvarFields.get("RVA114").getValue(false);
	}

	public void ReSet_RVA114(String sValue)
	{
		mvarFields.get("RVA114").setValue(sValue);
	}



    public void Set_RVA114(String sValue)
    {
    	mvarFields.get("RVA114").setValue(sValue);
    }



	public String RVA115()
	{
                return (String)mvarFields.get("RVA115").getValue(false);
	}

	public void ReSet_RVA115(String sValue)
	{
		mvarFields.get("RVA115").setValue(sValue);
	}



    public void Set_RVA115(String sValue)
    {
    	mvarFields.get("RVA115").setValue(sValue);
    }



	public String RVA116()
	{
                return (String)mvarFields.get("RVA116").getValue(false);
	}

	public void ReSet_RVA116(String sValue)
	{
		mvarFields.get("RVA116").setValue(sValue);
	}



    public void Set_RVA116(String sValue)
    {
    	mvarFields.get("RVA116").setValue(sValue);
    }



	public String RVA117()
	{
                return (String)mvarFields.get("RVA117").getValue(false);
	}

	public void ReSet_RVA117(String sValue)
	{
		mvarFields.get("RVA117").setValue(sValue);
	}



    public void Set_RVA117(String sValue)
    {
    	mvarFields.get("RVA117").setValue(sValue);
    }



	public String RVA118()
	{
                return (String)mvarFields.get("RVA118").getValue(false);
	}

	public void ReSet_RVA118(String sValue)
	{
		mvarFields.get("RVA118").setValue(sValue);
	}



    public void Set_RVA118(String sValue)
    {
    	mvarFields.get("RVA118").setValue(sValue);
    }



	public String RVA119()
	{
                return (String)mvarFields.get("RVA119").getValue(false);
	}

	public void ReSet_RVA119(String sValue)
	{
		mvarFields.get("RVA119").setValue(sValue);
	}



    public void Set_RVA119(String sValue)
    {
    	mvarFields.get("RVA119").setValue(sValue);
    }



	public String RVA120()
	{
                return (String)mvarFields.get("RVA120").getValue(false);
	}

	public void ReSet_RVA120(String sValue)
	{
		mvarFields.get("RVA120").setValue(sValue);
	}



    public void Set_RVA120(String sValue)
    {
    	mvarFields.get("RVA120").setValue(sValue);
    }



	public String RVA121()
	{
                return (String)mvarFields.get("RVA121").getValue(false);
	}

	public void ReSet_RVA121(String sValue)
	{
		mvarFields.get("RVA121").setValue(sValue);
	}



    public void Set_RVA121(String sValue)
    {
    	mvarFields.get("RVA121").setValue(sValue);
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

	    if(CAE_ERROR().HasError())
	    {
	        cCol.add(CAE_ERROR());
	    }

	    if(TEMPLATE_ERROR().HasError())
	    {
	        cCol.add(TEMPLATE_ERROR());
	    }

	    if(ESTADO_ERROR().HasError())
	    {
	        cCol.add(ESTADO_ERROR());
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

	    sXML.append("<CAE>" + CAE() + "</CAE>");

	    sXML.append("<TEMPLATE>" + TEMPLATE() + "</TEMPLATE>");

	    sXML.append("<ESTADO>" + ESTADO() + "</ESTADO>");

	    sXML.append("<RVA000>" + RVA000() + "</RVA000>");

	    sXML.append("<RVA001>" + RVA001() + "</RVA001>");

	    sXML.append("<RVA002>" + RVA002() + "</RVA002>");

	    sXML.append("<RVA003>" + RVA003() + "</RVA003>");

	    sXML.append("<RVA008>" + RVA008() + "</RVA008>");

	    sXML.append("<RVA009>" + RVA009() + "</RVA009>");

	    sXML.append("<RVA010>" + RVA010() + "</RVA010>");

	    sXML.append("<RVA011>" + RVA011() + "</RVA011>");

	    sXML.append("<RVA012>" + RVA012() + "</RVA012>");

	    sXML.append("<RVA013>" + RVA013() + "</RVA013>");

	    sXML.append("<RVA014>" + RVA014() + "</RVA014>");

	    sXML.append("<RVA015>" + RVA015() + "</RVA015>");

	    sXML.append("<RVA016>" + RVA016() + "</RVA016>");

	    sXML.append("<RVA017>" + RVA017() + "</RVA017>");

	    sXML.append("<RVA018>" + RVA018() + "</RVA018>");

	    sXML.append("<RVA019>" + RVA019() + "</RVA019>");

	    sXML.append("<RVA020>" + RVA020() + "</RVA020>");

	    sXML.append("<RVA021>" + RVA021() + "</RVA021>");

	    sXML.append("<RVA022>" + RVA022() + "</RVA022>");

	    sXML.append("<RVA023>" + RVA023() + "</RVA023>");

	    sXML.append("<RVA024>" + RVA024() + "</RVA024>");

	    sXML.append("<RVA025>" + RVA025() + "</RVA025>");

	    sXML.append("<RVA026>" + RVA026() + "</RVA026>");

	    sXML.append("<RVA027>" + RVA027() + "</RVA027>");

	    sXML.append("<RVA028>" + RVA028() + "</RVA028>");

	    sXML.append("<RVA029>" + RVA029() + "</RVA029>");

	    sXML.append("<RVA030>" + RVA030() + "</RVA030>");

	    sXML.append("<RVA031>" + RVA031() + "</RVA031>");

	    sXML.append("<RVA032>" + RVA032() + "</RVA032>");

	    sXML.append("<RVA033>" + RVA033() + "</RVA033>");

	    sXML.append("<RVA034>" + RVA034() + "</RVA034>");

	    sXML.append("<RVA035>" + RVA035() + "</RVA035>");

	    sXML.append("<RVA036>" + RVA036() + "</RVA036>");

	    sXML.append("<RVA037>" + RVA037() + "</RVA037>");

	    sXML.append("<RVA038>" + RVA038() + "</RVA038>");

	    sXML.append("<RVA039>" + RVA039() + "</RVA039>");

	    sXML.append("<RVA040>" + RVA040() + "</RVA040>");

	    sXML.append("<RVA041>" + RVA041() + "</RVA041>");

	    sXML.append("<RVA042>" + RVA042() + "</RVA042>");

	    sXML.append("<RVA043>" + RVA043() + "</RVA043>");

	    sXML.append("<RVA044>" + RVA044() + "</RVA044>");

	    sXML.append("<RVA045>" + RVA045() + "</RVA045>");

	    sXML.append("<RVA046>" + RVA046() + "</RVA046>");

	    sXML.append("<RVA047>" + RVA047() + "</RVA047>");

	    sXML.append("<RVA048>" + RVA048() + "</RVA048>");

	    sXML.append("<RVA049>" + RVA049() + "</RVA049>");

	    sXML.append("<RVA050>" + RVA050() + "</RVA050>");

	    sXML.append("<RVA051>" + RVA051() + "</RVA051>");

	    sXML.append("<RVA052>" + RVA052() + "</RVA052>");

	    sXML.append("<RVA053>" + RVA053() + "</RVA053>");

	    sXML.append("<RVA054>" + RVA054() + "</RVA054>");

	    sXML.append("<RVA055>" + RVA055() + "</RVA055>");

	    sXML.append("<RVA056>" + RVA056() + "</RVA056>");

	    sXML.append("<RVA057>" + RVA057() + "</RVA057>");

	    sXML.append("<RVA058>" + RVA058() + "</RVA058>");

	    sXML.append("<RVA059>" + RVA059() + "</RVA059>");

	    sXML.append("<RVA060>" + RVA060() + "</RVA060>");

	    sXML.append("<RVA061>" + RVA061() + "</RVA061>");

	    sXML.append("<RVA062>" + RVA062() + "</RVA062>");

	    sXML.append("<RVA063>" + RVA063() + "</RVA063>");

	    sXML.append("<RVA064>" + RVA064() + "</RVA064>");

	    sXML.append("<RVA065>" + RVA065() + "</RVA065>");

	    sXML.append("<RVA066>" + RVA066() + "</RVA066>");

	    sXML.append("<RVA067>" + RVA067() + "</RVA067>");

	    sXML.append("<RVA068>" + RVA068() + "</RVA068>");

	    sXML.append("<RVA069>" + RVA069() + "</RVA069>");

	    sXML.append("<RVA070>" + RVA070() + "</RVA070>");

	    sXML.append("<RVA071>" + RVA071() + "</RVA071>");

	    sXML.append("<RVA072>" + RVA072() + "</RVA072>");

	    sXML.append("<RVA073>" + RVA073() + "</RVA073>");

	    sXML.append("<RVA074>" + RVA074() + "</RVA074>");

	    sXML.append("<RVA075>" + RVA075() + "</RVA075>");

	    sXML.append("<RVA078>" + RVA078() + "</RVA078>");

	    sXML.append("<RVA079>" + RVA079() + "</RVA079>");

	    sXML.append("<RVA082>" + RVA082() + "</RVA082>");

	    sXML.append("<RVA083>" + RVA083() + "</RVA083>");

	    sXML.append("<RVA084>" + RVA084() + "</RVA084>");

	    sXML.append("<RVA085>" + RVA085() + "</RVA085>");

	    sXML.append("<RVA086>" + RVA086() + "</RVA086>");

	    sXML.append("<RVA087>" + RVA087() + "</RVA087>");

	    sXML.append("<RVA088>" + RVA088() + "</RVA088>");

	    sXML.append("<RVA089>" + RVA089() + "</RVA089>");

	    sXML.append("<RVA090>" + RVA090() + "</RVA090>");

	    sXML.append("<RVA091>" + RVA091() + "</RVA091>");

	    sXML.append("<RVA092>" + RVA092() + "</RVA092>");

	    sXML.append("<RVA093>" + RVA093() + "</RVA093>");

	    sXML.append("<RVA094>" + RVA094() + "</RVA094>");

	    sXML.append("<RVA095>" + RVA095() + "</RVA095>");

	    sXML.append("<RVA096>" + RVA096() + "</RVA096>");

	    sXML.append("<RVA097>" + RVA097() + "</RVA097>");

	    sXML.append("<RVA098>" + RVA098() + "</RVA098>");

	    sXML.append("<RVA099>" + RVA099() + "</RVA099>");

	    sXML.append("<RVA100>" + RVA100() + "</RVA100>");

	    sXML.append("<RVA101>" + RVA101() + "</RVA101>");

	    sXML.append("<RVA102>" + RVA102() + "</RVA102>");

	    sXML.append("<RVA103>" + RVA103() + "</RVA103>");

	    sXML.append("<RVA104>" + RVA104() + "</RVA104>");

	    sXML.append("<RVA105>" + RVA105() + "</RVA105>");

	    sXML.append("<RVA106>" + RVA106() + "</RVA106>");

	    sXML.append("<RVA107>" + RVA107() + "</RVA107>");

	    sXML.append("<RVA108>" + RVA108() + "</RVA108>");

	    sXML.append("<RVA109>" + RVA109() + "</RVA109>");

	    sXML.append("<RVA110>" + RVA110() + "</RVA110>");

	    sXML.append("<RVA111>" + RVA111() + "</RVA111>");

	    sXML.append("<RVA112>" + RVA112() + "</RVA112>");

	    sXML.append("<RVA113>" + RVA113() + "</RVA113>");

	    sXML.append("<RVA114>" + RVA114() + "</RVA114>");

	    sXML.append("<RVA115>" + RVA115() + "</RVA115>");

	    sXML.append("<RVA116>" + RVA116() + "</RVA116>");

	    sXML.append("<RVA117>" + RVA117() + "</RVA117>");

	    sXML.append("<RVA118>" + RVA118() + "</RVA118>");

	    sXML.append("<RVA119>" + RVA119() + "</RVA119>");

	    sXML.append("<RVA120>" + RVA120() + "</RVA120>");

	    sXML.append("<RVA121>" + RVA121() + "</RVA121>");

	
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

