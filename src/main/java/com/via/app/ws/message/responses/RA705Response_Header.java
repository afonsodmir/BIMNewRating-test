package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA705RequestHeader;


public class RA705Response_Header extends Response  {



    RA705Output RA705Output;

	RA705RequestHeader RA705RequestHeader;
	 
	 
    public RA705RequestHeader getRA705RequestHeader() {
        return RA705RequestHeader;
    }

    public void setRA705RequestHeader(RA705RequestHeader RA705RequestHeader) {
        this.RA705RequestHeader = RA705RequestHeader;
    }

    public RA705Output getRA705Output() {
        return RA705Output;
    }

    public void setRA705Output(RA705Output RA705Output) {
        this.RA705Output = RA705Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra705RequestHeader\": " + RA705RequestHeader.toString()
				+ ", \"ra705Output\": " + RA705Output.toString() +", " +  super.toString() + "}";
	}

}

