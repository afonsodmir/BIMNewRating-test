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

public class RACV9190
{
        private LinkedHashMap<String, MyType> mvarFields;

        public LinkedHashMap<String, MyType> Fields()
        {
           return mvarFields;
        }
	
	public RACV9190(SubFormatENum cSep)
	{
		
		MyType cMyType;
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


	}


	public String IDPEDIDO_PAG()
	{
                return (String)mvarFields.get("IDPEDIDO_PAG").getValue(false);
	}

	public void ReSet_IDPEDIDO_PAG(String sValue)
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



	public  void FormatInputFromMessage(String sMessage)
	{
		CommonFunctions cCommon = new CommonFunctions();
		cCommon.FormatOutput(sMessage, mvarFields);
	}
	
	public void FormatInput ( String  sIDPEDIDO_PAG ,  String  sDTINICIO ,  String  sDTFIM ,  String  sIDMAPA ,  String  sDESCMAPA)

	{
        mvarFields.get("IDPEDIDO_PAG").setValue(sIDPEDIDO_PAG, true, 'I');
        mvarFields.get("DTINICIO").setValue(sDTINICIO, true, 'I');
        mvarFields.get("DTFIM").setValue(sDTFIM, true, 'I');
        mvarFields.get("IDMAPA").setValue(sIDMAPA, true, 'I');
        mvarFields.get("DESCMAPA").setValue(sDESCMAPA, true, 'I');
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

