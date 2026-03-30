package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA407RequestHeader;


public class RA407Response_Header extends Response  {



    RA407Output RA407Output;

	RA407RequestHeader RA407RequestHeader;
	 
	 
    public RA407RequestHeader getRA407RequestHeader() {
        return RA407RequestHeader;
    }

    public void setRA407RequestHeader(RA407RequestHeader RA407RequestHeader) {
        this.RA407RequestHeader = RA407RequestHeader;
    }

    public RA407Output getRA407Output() {
        return RA407Output;
    }

    public void setRA407Output(RA407Output RA407Output) {
        this.RA407Output = RA407Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra407RequestHeader\": " + RA407RequestHeader.toString()
				+ ", \"ra407Output\": " + RA407Output.toString() +", " +  super.toString() + "}";
	}

}

