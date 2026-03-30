package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA904RequestHeader;


public class RA904Response_Header extends Response  {



    RA904Output RA904Output;

	RA904RequestHeader RA904RequestHeader;
	 
	 
    public RA904RequestHeader getRA904RequestHeader() {
        return RA904RequestHeader;
    }

    public void setRA904RequestHeader(RA904RequestHeader RA904RequestHeader) {
        this.RA904RequestHeader = RA904RequestHeader;
    }

    public RA904Output getRA904Output() {
        return RA904Output;
    }

    public void setRA904Output(RA904Output RA904Output) {
        this.RA904Output = RA904Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra904RequestHeader\": " + RA904RequestHeader.toString()
				+ ", \"ra904Output\": " + RA904Output.toString() +", " +  super.toString() + "}";
	}

}

