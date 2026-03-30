package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA703RequestHeader;


public class RA703Response_Header extends Response  {



    RA703Output RA703Output;

	RA703RequestHeader RA703RequestHeader;
	 
	 
    public RA703RequestHeader getRA703RequestHeader() {
        return RA703RequestHeader;
    }

    public void setRA703RequestHeader(RA703RequestHeader RA703RequestHeader) {
        this.RA703RequestHeader = RA703RequestHeader;
    }

    public RA703Output getRA703Output() {
        return RA703Output;
    }

    public void setRA703Output(RA703Output RA703Output) {
        this.RA703Output = RA703Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra703RequestHeader\": " + RA703RequestHeader.toString()
				+ ", \"ra703Output\": " + RA703Output.toString() +", " +  super.toString() + "}";
	}

}

