package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA112RequestHeader;


public class RA112Response_Header extends Response  {



    RA112Output RA112Output;

	RA112RequestHeader RA112RequestHeader;
	 
	 
    public RA112RequestHeader getRA112RequestHeader() {
        return RA112RequestHeader;
    }

    public void setRA112RequestHeader(RA112RequestHeader RA112RequestHeader) {
        this.RA112RequestHeader = RA112RequestHeader;
    }

    public RA112Output getRA112Output() {
        return RA112Output;
    }

    public void setRA112Output(RA112Output RA112Output) {
        this.RA112Output = RA112Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra112RequestHeader\": " + RA112RequestHeader.toString()
				+ ", \"ra112Output\": " + RA112Output.toString() +", " +  super.toString() + "}";
	}

}

