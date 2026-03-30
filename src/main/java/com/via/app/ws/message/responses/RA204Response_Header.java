package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA204RequestHeader;


public class RA204Response_Header extends Response  {



    RA204Output RA204Output;

	RA204RequestHeader RA204RequestHeader;
	 
	 
    public RA204RequestHeader getRA204RequestHeader() {
        return RA204RequestHeader;
    }

    public void setRA204RequestHeader(RA204RequestHeader RA204RequestHeader) {
        this.RA204RequestHeader = RA204RequestHeader;
    }

    public RA204Output getRA204Output() {
        return RA204Output;
    }

    public void setRA204Output(RA204Output RA204Output) {
        this.RA204Output = RA204Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra204RequestHeader\": " + RA204RequestHeader.toString()
				+ ", \"ra204Output\": " + RA204Output.toString() +", " +  super.toString() + "}";
	}

}

