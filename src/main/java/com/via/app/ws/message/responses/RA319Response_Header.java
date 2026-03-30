package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA319RequestHeader;


public class RA319Response_Header extends Response  {



    RA319Output RA319Output;

	RA319RequestHeader RA319RequestHeader;
	 
	 
    public RA319RequestHeader getRA319RequestHeader() {
        return RA319RequestHeader;
    }

    public void setRA319RequestHeader(RA319RequestHeader RA319RequestHeader) {
        this.RA319RequestHeader = RA319RequestHeader;
    }

    public RA319Output getRA319Output() {
        return RA319Output;
    }

    public void setRA319Output(RA319Output RA319Output) {
        this.RA319Output = RA319Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra319RequestHeader\": " + RA319RequestHeader.toString()
				+ ", \"ra319Output\": " + RA319Output.toString() +", " +  super.toString() + "}";
	}

}

