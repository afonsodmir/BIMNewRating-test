package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA552RequestHeader;


public class RA552Response_Header extends Response  {



    RA552Output RA552Output;

	RA552RequestHeader RA552RequestHeader;
	 
	 
    public RA552RequestHeader getRA552RequestHeader() {
        return RA552RequestHeader;
    }

    public void setRA552RequestHeader(RA552RequestHeader RA552RequestHeader) {
        this.RA552RequestHeader = RA552RequestHeader;
    }

    public RA552Output getRA552Output() {
        return RA552Output;
    }

    public void setRA552Output(RA552Output RA552Output) {
        this.RA552Output = RA552Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra552RequestHeader\": " + RA552RequestHeader.toString()
				+ ", \"ra552Output\": " + RA552Output.toString() +", " +  super.toString() + "}";
	}

}

