package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA404RequestHeader;


public class RA404Response_Header extends Response  {



    RA404Output RA404Output;

	RA404RequestHeader RA404RequestHeader;
	 
	 
    public RA404RequestHeader getRA404RequestHeader() {
        return RA404RequestHeader;
    }

    public void setRA404RequestHeader(RA404RequestHeader RA404RequestHeader) {
        this.RA404RequestHeader = RA404RequestHeader;
    }

    public RA404Output getRA404Output() {
        return RA404Output;
    }

    public void setRA404Output(RA404Output RA404Output) {
        this.RA404Output = RA404Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra404RequestHeader\": " + RA404RequestHeader.toString()
				+ ", \"ra404Output\": " + RA404Output.toString() +", " +  super.toString() + "}";
	}

}

