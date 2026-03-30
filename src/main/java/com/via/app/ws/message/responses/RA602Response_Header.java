package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA602RequestHeader;


public class RA602Response_Header extends Response  {



    RA602Output RA602Output;

	RA602RequestHeader RA602RequestHeader;
	 
	 
    public RA602RequestHeader getRA602RequestHeader() {
        return RA602RequestHeader;
    }

    public void setRA602RequestHeader(RA602RequestHeader RA602RequestHeader) {
        this.RA602RequestHeader = RA602RequestHeader;
    }

    public RA602Output getRA602Output() {
        return RA602Output;
    }

    public void setRA602Output(RA602Output RA602Output) {
        this.RA602Output = RA602Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra602RequestHeader\": " + RA602RequestHeader.toString()
				+ ", \"ra602Output\": " + RA602Output.toString() +", " +  super.toString() + "}";
	}

}

