package centraldirector;

import java.util.LinkedHashMap;

import convert.Convert;
import enums.FormatENum;
import enums.SubFormatENum;
import enums.TypeENum;
import functions.ErrorItem;
import functions.MyType;
import functions.CommonFunctions;
import stringutils.StringUtils;

public class RACV7050
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV7050(SubFormatENum cSep)
	{
		
		MyType cMyType;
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



	public String RVA000()
	{
                return (String)mvarFields.get("RVA000").getValue(false);
	}

	public void ReSet_RVA000(String sValue)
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



	public String RVA002()
	{
                return (String)mvarFields.get("RVA002").getValue(false);
	}

	public void ReSet_RVA002(String sValue)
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



	public String RVA008()
	{
                return (String)mvarFields.get("RVA008").getValue(false);
	}

	public void ReSet_RVA008(String sValue)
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



	public String RVA010()
	{
                return (String)mvarFields.get("RVA010").getValue(false);
	}

	public void ReSet_RVA010(String sValue)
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



	public String RVA012()
	{
                return (String)mvarFields.get("RVA012").getValue(false);
	}

	public void ReSet_RVA012(String sValue)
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



	public String RVA014()
	{
                return (String)mvarFields.get("RVA014").getValue(false);
	}

	public void ReSet_RVA014(String sValue)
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



	public String RVA016()
	{
                return (String)mvarFields.get("RVA016").getValue(false);
	}

	public void ReSet_RVA016(String sValue)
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



	public String RVA018()
	{
                return (String)mvarFields.get("RVA018").getValue(false);
	}

	public void ReSet_RVA018(String sValue)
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



	public String RVA020()
	{
                return (String)mvarFields.get("RVA020").getValue(false);
	}

	public void ReSet_RVA020(String sValue)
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



	public String RVA022()
	{
                return (String)mvarFields.get("RVA022").getValue(false);
	}

	public void ReSet_RVA022(String sValue)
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



	public String RVA024()
	{
                return (String)mvarFields.get("RVA024").getValue(false);
	}

	public void ReSet_RVA024(String sValue)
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



	public String RVA026()
	{
                return (String)mvarFields.get("RVA026").getValue(false);
	}

	public void ReSet_RVA026(String sValue)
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



	public String RVA028()
	{
                return (String)mvarFields.get("RVA028").getValue(false);
	}

	public void ReSet_RVA028(String sValue)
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



	public String RVA030()
	{
                return (String)mvarFields.get("RVA030").getValue(false);
	}

	public void ReSet_RVA030(String sValue)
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



	public String RVA032()
	{
                return (String)mvarFields.get("RVA032").getValue(false);
	}

	public void ReSet_RVA032(String sValue)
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



	public String RVA034()
	{
                return (String)mvarFields.get("RVA034").getValue(false);
	}

	public void ReSet_RVA034(String sValue)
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



	public String RVA036()
	{
                return (String)mvarFields.get("RVA036").getValue(false);
	}

	public void ReSet_RVA036(String sValue)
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



	public String RVA038()
	{
                return (String)mvarFields.get("RVA038").getValue(false);
	}

	public void ReSet_RVA038(String sValue)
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



	public String RVA040()
	{
                return (String)mvarFields.get("RVA040").getValue(false);
	}

	public void ReSet_RVA040(String sValue)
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



	public String RVA042()
	{
                return (String)mvarFields.get("RVA042").getValue(false);
	}

	public void ReSet_RVA042(String sValue)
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



	public String RVA044()
	{
                return (String)mvarFields.get("RVA044").getValue(false);
	}

	public void ReSet_RVA044(String sValue)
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



	public String RVA046()
	{
                return (String)mvarFields.get("RVA046").getValue(false);
	}

	public void ReSet_RVA046(String sValue)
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



	public String RVA048()
	{
                return (String)mvarFields.get("RVA048").getValue(false);
	}

	public void ReSet_RVA048(String sValue)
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



	public String RVA050()
	{
                return (String)mvarFields.get("RVA050").getValue(false);
	}

	public void ReSet_RVA050(String sValue)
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



	public String RVA052()
	{
                return (String)mvarFields.get("RVA052").getValue(false);
	}

	public void ReSet_RVA052(String sValue)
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



	public String RVA054()
	{
                return (String)mvarFields.get("RVA054").getValue(false);
	}

	public void ReSet_RVA054(String sValue)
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



	public String RVA056()
	{
                return (String)mvarFields.get("RVA056").getValue(false);
	}

	public void ReSet_RVA056(String sValue)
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



	public String RVA058()
	{
                return (String)mvarFields.get("RVA058").getValue(false);
	}

	public void ReSet_RVA058(String sValue)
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



	public String RVA060()
	{
                return (String)mvarFields.get("RVA060").getValue(false);
	}

	public void ReSet_RVA060(String sValue)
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



	public String RVA062()
	{
                return (String)mvarFields.get("RVA062").getValue(false);
	}

	public void ReSet_RVA062(String sValue)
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



	public String RVA064()
	{
                return (String)mvarFields.get("RVA064").getValue(false);
	}

	public void ReSet_RVA064(String sValue)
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



	public String RVA066()
	{
                return (String)mvarFields.get("RVA066").getValue(false);
	}

	public void ReSet_RVA066(String sValue)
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



	public String RVA068()
	{
                return (String)mvarFields.get("RVA068").getValue(false);
	}

	public void ReSet_RVA068(String sValue)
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



	public String RVA070()
	{
                return (String)mvarFields.get("RVA070").getValue(false);
	}

	public void ReSet_RVA070(String sValue)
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



	public String RVA072()
	{
                return (String)mvarFields.get("RVA072").getValue(false);
	}

	public void ReSet_RVA072(String sValue)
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



	public String RVA074()
	{
                return (String)mvarFields.get("RVA074").getValue(false);
	}

	public void ReSet_RVA074(String sValue)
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



	public String RVA078()
	{
                return (String)mvarFields.get("RVA078").getValue(false);
	}

	public void ReSet_RVA078(String sValue)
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



	public String RVA082()
	{
                return (String)mvarFields.get("RVA082").getValue(false);
	}

	public void ReSet_RVA082(String sValue)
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



	public String RVA084()
	{
                return (String)mvarFields.get("RVA084").getValue(false);
	}

	public void ReSet_RVA084(String sValue)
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



	public String RVA086()
	{
                return (String)mvarFields.get("RVA086").getValue(false);
	}

	public void ReSet_RVA086(String sValue)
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



	public String RVA088()
	{
                return (String)mvarFields.get("RVA088").getValue(false);
	}

	public void ReSet_RVA088(String sValue)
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



	public String RVA090()
	{
                return (String)mvarFields.get("RVA090").getValue(false);
	}

	public void ReSet_RVA090(String sValue)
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



	public String RVA092()
	{
                return (String)mvarFields.get("RVA092").getValue(false);
	}

	public void ReSet_RVA092(String sValue)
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



	public String RVA094()
	{
                return (String)mvarFields.get("RVA094").getValue(false);
	}

	public void ReSet_RVA094(String sValue)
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



	public String RVA096()
	{
                return (String)mvarFields.get("RVA096").getValue(false);
	}

	public void ReSet_RVA096(String sValue)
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



	public String RVA098()
	{
                return (String)mvarFields.get("RVA098").getValue(false);
	}

	public void ReSet_RVA098(String sValue)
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



	public String RVA100()
	{
                return (String)mvarFields.get("RVA100").getValue(false);
	}

	public void ReSet_RVA100(String sValue)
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



	public String RVA102()
	{
                return (String)mvarFields.get("RVA102").getValue(false);
	}

	public void ReSet_RVA102(String sValue)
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



	public String RVA104()
	{
                return (String)mvarFields.get("RVA104").getValue(false);
	}

	public void ReSet_RVA104(String sValue)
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



	public String RVA106()
	{
                return (String)mvarFields.get("RVA106").getValue(false);
	}

	public void ReSet_RVA106(String sValue)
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



	public String RVA108()
	{
                return (String)mvarFields.get("RVA108").getValue(false);
	}

	public void ReSet_RVA108(String sValue)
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



	public String RVA110()
	{
                return (String)mvarFields.get("RVA110").getValue(false);
	}

	public void ReSet_RVA110(String sValue)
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



	public String RVA112()
	{
                return (String)mvarFields.get("RVA112").getValue(false);
	}

	public void ReSet_RVA112(String sValue)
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



	public String RVA114()
	{
                return (String)mvarFields.get("RVA114").getValue(false);
	}

	public void ReSet_RVA114(String sValue)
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



	public String RVA116()
	{
                return (String)mvarFields.get("RVA116").getValue(false);
	}

	public void ReSet_RVA116(String sValue)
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



	public String RVA118()
	{
                return (String)mvarFields.get("RVA118").getValue(false);
	}

	public void ReSet_RVA118(String sValue)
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



	public String RVA120()
	{
                return (String)mvarFields.get("RVA120").getValue(false);
	}

	public void ReSet_RVA120(String sValue)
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



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sCIF ,  String  sEXERCICIO ,  String  sVERSAO ,  String  sCAE ,  String  sTEMPLATE ,  String  sESTADO ,  String  sRVA000 ,  String  sRVA001 ,  String  sRVA002 ,  String  sRVA003 ,  String  sRVA008 ,  String  sRVA009 ,  String  sRVA010 ,  String  sRVA011 ,  String  sRVA012 ,  String  sRVA013 ,  String  sRVA014 ,  String  sRVA015 ,  String  sRVA016 ,  String  sRVA017 ,  String  sRVA018 ,  String  sRVA019 ,  String  sRVA020 ,  String  sRVA021 ,  String  sRVA022 ,  String  sRVA023 ,  String  sRVA024 ,  String  sRVA025 ,  String  sRVA026 ,  String  sRVA027 ,  String  sRVA028 ,  String  sRVA029 ,  String  sRVA030 ,  String  sRVA031 ,  String  sRVA032 ,  String  sRVA033 ,  String  sRVA034 ,  String  sRVA035 ,  String  sRVA036 ,  String  sRVA037 ,  String  sRVA038 ,  String  sRVA039 ,  String  sRVA040 ,  String  sRVA041 ,  String  sRVA042 ,  String  sRVA043 ,  String  sRVA044 ,  String  sRVA045 ,  String  sRVA046 ,  String  sRVA047 ,  String  sRVA048 ,  String  sRVA049 ,  String  sRVA050 ,  String  sRVA051 ,  String  sRVA052 ,  String  sRVA053 ,  String  sRVA054 ,  String  sRVA055 ,  String  sRVA056 ,  String  sRVA057 ,  String  sRVA058 ,  String  sRVA059 ,  String  sRVA060 ,  String  sRVA061 ,  String  sRVA062 ,  String  sRVA063 ,  String  sRVA064 ,  String  sRVA065 ,  String  sRVA066 ,  String  sRVA067 ,  String  sRVA068 ,  String  sRVA069 ,  String  sRVA070 ,  String  sRVA071 ,  String  sRVA072 ,  String  sRVA073 ,  String  sRVA074 ,  String  sRVA075 ,  String  sRVA078 ,  String  sRVA079 ,  String  sRVA082 ,  String  sRVA083 ,  String  sRVA084 ,  String  sRVA085 ,  String  sRVA086 ,  String  sRVA087 ,  String  sRVA088 ,  String  sRVA089 ,  String  sRVA090 ,  String  sRVA091 ,  String  sRVA092 ,  String  sRVA093 ,  String  sRVA094 ,  String  sRVA095 ,  String  sRVA096 ,  String  sRVA097 ,  String  sRVA098 ,  String  sRVA099 ,  String  sRVA100 ,  String  sRVA101 ,  String  sRVA102 ,  String  sRVA103 ,  String  sRVA104 ,  String  sRVA105 ,  String  sRVA106 ,  String  sRVA107 ,  String  sRVA108 ,  String  sRVA109 ,  String  sRVA110 ,  String  sRVA111 ,  String  sRVA112 ,  String  sRVA113 ,  String  sRVA114 ,  String  sRVA115 ,  String  sRVA116 ,  String  sRVA117 ,  String  sRVA118 ,  String  sRVA119 ,  String  sRVA120 ,  String  sRVA121)

	{
        mvarFields.get("CIF").setValue(sCIF, true, 'I');
        mvarFields.get("EXERCICIO").setValue(sEXERCICIO, true, 'I');
        mvarFields.get("VERSAO").setValue(sVERSAO, true, 'I');
        mvarFields.get("CAE").setValue(sCAE, true, 'I');
        mvarFields.get("TEMPLATE").setValue(sTEMPLATE, true, 'I');
        mvarFields.get("ESTADO").setValue(sESTADO, true, 'I');
        mvarFields.get("RVA000").setValue(sRVA000, true, 'I');
        mvarFields.get("RVA001").setValue(sRVA001, true, 'I');
        mvarFields.get("RVA002").setValue(sRVA002, true, 'I');
        mvarFields.get("RVA003").setValue(sRVA003, true, 'I');
        mvarFields.get("RVA008").setValue(sRVA008, true, 'I');
        mvarFields.get("RVA009").setValue(sRVA009, true, 'I');
        mvarFields.get("RVA010").setValue(sRVA010, true, 'I');
        mvarFields.get("RVA011").setValue(sRVA011, true, 'I');
        mvarFields.get("RVA012").setValue(sRVA012, true, 'I');
        mvarFields.get("RVA013").setValue(sRVA013, true, 'I');
        mvarFields.get("RVA014").setValue(sRVA014, true, 'I');
        mvarFields.get("RVA015").setValue(sRVA015, true, 'I');
        mvarFields.get("RVA016").setValue(sRVA016, true, 'I');
        mvarFields.get("RVA017").setValue(sRVA017, true, 'I');
        mvarFields.get("RVA018").setValue(sRVA018, true, 'I');
        mvarFields.get("RVA019").setValue(sRVA019, true, 'I');
        mvarFields.get("RVA020").setValue(sRVA020, true, 'I');
        mvarFields.get("RVA021").setValue(sRVA021, true, 'I');
        mvarFields.get("RVA022").setValue(sRVA022, true, 'I');
        mvarFields.get("RVA023").setValue(sRVA023, true, 'I');
        mvarFields.get("RVA024").setValue(sRVA024, true, 'I');
        mvarFields.get("RVA025").setValue(sRVA025, true, 'I');
        mvarFields.get("RVA026").setValue(sRVA026, true, 'I');
        mvarFields.get("RVA027").setValue(sRVA027, true, 'I');
        mvarFields.get("RVA028").setValue(sRVA028, true, 'I');
        mvarFields.get("RVA029").setValue(sRVA029, true, 'I');
        mvarFields.get("RVA030").setValue(sRVA030, true, 'I');
        mvarFields.get("RVA031").setValue(sRVA031, true, 'I');
        mvarFields.get("RVA032").setValue(sRVA032, true, 'I');
        mvarFields.get("RVA033").setValue(sRVA033, true, 'I');
        mvarFields.get("RVA034").setValue(sRVA034, true, 'I');
        mvarFields.get("RVA035").setValue(sRVA035, true, 'I');
        mvarFields.get("RVA036").setValue(sRVA036, true, 'I');
        mvarFields.get("RVA037").setValue(sRVA037, true, 'I');
        mvarFields.get("RVA038").setValue(sRVA038, true, 'I');
        mvarFields.get("RVA039").setValue(sRVA039, true, 'I');
        mvarFields.get("RVA040").setValue(sRVA040, true, 'I');
        mvarFields.get("RVA041").setValue(sRVA041, true, 'I');
        mvarFields.get("RVA042").setValue(sRVA042, true, 'I');
        mvarFields.get("RVA043").setValue(sRVA043, true, 'I');
        mvarFields.get("RVA044").setValue(sRVA044, true, 'I');
        mvarFields.get("RVA045").setValue(sRVA045, true, 'I');
        mvarFields.get("RVA046").setValue(sRVA046, true, 'I');
        mvarFields.get("RVA047").setValue(sRVA047, true, 'I');
        mvarFields.get("RVA048").setValue(sRVA048, true, 'I');
        mvarFields.get("RVA049").setValue(sRVA049, true, 'I');
        mvarFields.get("RVA050").setValue(sRVA050, true, 'I');
        mvarFields.get("RVA051").setValue(sRVA051, true, 'I');
        mvarFields.get("RVA052").setValue(sRVA052, true, 'I');
        mvarFields.get("RVA053").setValue(sRVA053, true, 'I');
        mvarFields.get("RVA054").setValue(sRVA054, true, 'I');
        mvarFields.get("RVA055").setValue(sRVA055, true, 'I');
        mvarFields.get("RVA056").setValue(sRVA056, true, 'I');
        mvarFields.get("RVA057").setValue(sRVA057, true, 'I');
        mvarFields.get("RVA058").setValue(sRVA058, true, 'I');
        mvarFields.get("RVA059").setValue(sRVA059, true, 'I');
        mvarFields.get("RVA060").setValue(sRVA060, true, 'I');
        mvarFields.get("RVA061").setValue(sRVA061, true, 'I');
        mvarFields.get("RVA062").setValue(sRVA062, true, 'I');
        mvarFields.get("RVA063").setValue(sRVA063, true, 'I');
        mvarFields.get("RVA064").setValue(sRVA064, true, 'I');
        mvarFields.get("RVA065").setValue(sRVA065, true, 'I');
        mvarFields.get("RVA066").setValue(sRVA066, true, 'I');
        mvarFields.get("RVA067").setValue(sRVA067, true, 'I');
        mvarFields.get("RVA068").setValue(sRVA068, true, 'I');
        mvarFields.get("RVA069").setValue(sRVA069, true, 'I');
        mvarFields.get("RVA070").setValue(sRVA070, true, 'I');
        mvarFields.get("RVA071").setValue(sRVA071, true, 'I');
        mvarFields.get("RVA072").setValue(sRVA072, true, 'I');
        mvarFields.get("RVA073").setValue(sRVA073, true, 'I');
        mvarFields.get("RVA074").setValue(sRVA074, true, 'I');
        mvarFields.get("RVA075").setValue(sRVA075, true, 'I');
        mvarFields.get("RVA078").setValue(sRVA078, true, 'I');
        mvarFields.get("RVA079").setValue(sRVA079, true, 'I');
        mvarFields.get("RVA082").setValue(sRVA082, true, 'I');
        mvarFields.get("RVA083").setValue(sRVA083, true, 'I');
        mvarFields.get("RVA084").setValue(sRVA084, true, 'I');
        mvarFields.get("RVA085").setValue(sRVA085, true, 'I');
        mvarFields.get("RVA086").setValue(sRVA086, true, 'I');
        mvarFields.get("RVA087").setValue(sRVA087, true, 'I');
        mvarFields.get("RVA088").setValue(sRVA088, true, 'I');
        mvarFields.get("RVA089").setValue(sRVA089, true, 'I');
        mvarFields.get("RVA090").setValue(sRVA090, true, 'I');
        mvarFields.get("RVA091").setValue(sRVA091, true, 'I');
        mvarFields.get("RVA092").setValue(sRVA092, true, 'I');
        mvarFields.get("RVA093").setValue(sRVA093, true, 'I');
        mvarFields.get("RVA094").setValue(sRVA094, true, 'I');
        mvarFields.get("RVA095").setValue(sRVA095, true, 'I');
        mvarFields.get("RVA096").setValue(sRVA096, true, 'I');
        mvarFields.get("RVA097").setValue(sRVA097, true, 'I');
        mvarFields.get("RVA098").setValue(sRVA098, true, 'I');
        mvarFields.get("RVA099").setValue(sRVA099, true, 'I');
        mvarFields.get("RVA100").setValue(sRVA100, true, 'I');
        mvarFields.get("RVA101").setValue(sRVA101, true, 'I');
        mvarFields.get("RVA102").setValue(sRVA102, true, 'I');
        mvarFields.get("RVA103").setValue(sRVA103, true, 'I');
        mvarFields.get("RVA104").setValue(sRVA104, true, 'I');
        mvarFields.get("RVA105").setValue(sRVA105, true, 'I');
        mvarFields.get("RVA106").setValue(sRVA106, true, 'I');
        mvarFields.get("RVA107").setValue(sRVA107, true, 'I');
        mvarFields.get("RVA108").setValue(sRVA108, true, 'I');
        mvarFields.get("RVA109").setValue(sRVA109, true, 'I');
        mvarFields.get("RVA110").setValue(sRVA110, true, 'I');
        mvarFields.get("RVA111").setValue(sRVA111, true, 'I');
        mvarFields.get("RVA112").setValue(sRVA112, true, 'I');
        mvarFields.get("RVA113").setValue(sRVA113, true, 'I');
        mvarFields.get("RVA114").setValue(sRVA114, true, 'I');
        mvarFields.get("RVA115").setValue(sRVA115, true, 'I');
        mvarFields.get("RVA116").setValue(sRVA116, true, 'I');
        mvarFields.get("RVA117").setValue(sRVA117, true, 'I');
        mvarFields.get("RVA118").setValue(sRVA118, true, 'I');
        mvarFields.get("RVA119").setValue(sRVA119, true, 'I');
        mvarFields.get("RVA120").setValue(sRVA120, true, 'I');
        mvarFields.get("RVA121").setValue(sRVA121, true, 'I');
	}

	
	public String ReturnMessage()
	{
		StringBuilder sMessage = new StringBuilder();
		//MyType cMyType;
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

