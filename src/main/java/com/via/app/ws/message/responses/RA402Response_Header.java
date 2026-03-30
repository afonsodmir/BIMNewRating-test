package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA402RequestHeader;


public class RA402Response_Header extends Response  {



    RA402Output RA402Output;

	RA402RequestHeader RA402RequestHeader;
	 
	 
    public RA402RequestHeader getRA402RequestHeader() {
        return RA402RequestHeader;
    }

    public void setRA402RequestHeader(RA402RequestHeader RA402RequestHeader) {
        this.RA402RequestHeader = RA402RequestHeader;
    }

    public RA402Output getRA402Output() {
        return RA402Output;
    }

    public void setRA402Output(RA402Output RA402Output) {
        this.RA402Output = RA402Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra402RequestHeader\": " + RA402RequestHeader.toString()
				+ ", \"ra402Output\": " + RA402Output.toString() +", " +  super.toString() + "}";
	}

}

