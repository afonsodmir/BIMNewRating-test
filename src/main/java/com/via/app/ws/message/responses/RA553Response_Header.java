package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA553RequestHeader;


public class RA553Response_Header extends Response  {



    RA553Output RA553Output;

	RA553RequestHeader RA553RequestHeader;
	 
	 
    public RA553RequestHeader getRA553RequestHeader() {
        return RA553RequestHeader;
    }

    public void setRA553RequestHeader(RA553RequestHeader RA553RequestHeader) {
        this.RA553RequestHeader = RA553RequestHeader;
    }

    public RA553Output getRA553Output() {
        return RA553Output;
    }

    public void setRA553Output(RA553Output RA553Output) {
        this.RA553Output = RA553Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra553RequestHeader\": " + RA553RequestHeader.toString()
				+ ", \"ra553Output\": " + RA553Output.toString() +", " +  super.toString() + "}";
	}

}

