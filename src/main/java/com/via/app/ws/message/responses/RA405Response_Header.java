package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA405RequestHeader;


public class RA405Response_Header extends Response  {



    RA405Output RA405Output;

	RA405RequestHeader RA405RequestHeader;
	 
	 
    public RA405RequestHeader getRA405RequestHeader() {
        return RA405RequestHeader;
    }

    public void setRA405RequestHeader(RA405RequestHeader RA405RequestHeader) {
        this.RA405RequestHeader = RA405RequestHeader;
    }

    public RA405Output getRA405Output() {
        return RA405Output;
    }

    public void setRA405Output(RA405Output RA405Output) {
        this.RA405Output = RA405Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra405RequestHeader\": " + RA405RequestHeader.toString()
				+ ", \"ra405Output\": " + RA405Output.toString() +", " +  super.toString() + "}";
	}

}

