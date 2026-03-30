package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA403RequestHeader;


public class RA403Response_Header extends Response  {



    RA403Output RA403Output;

	RA403RequestHeader RA403RequestHeader;
	 
	 
    public RA403RequestHeader getRA403RequestHeader() {
        return RA403RequestHeader;
    }

    public void setRA403RequestHeader(RA403RequestHeader RA403RequestHeader) {
        this.RA403RequestHeader = RA403RequestHeader;
    }

    public RA403Output getRA403Output() {
        return RA403Output;
    }

    public void setRA403Output(RA403Output RA403Output) {
        this.RA403Output = RA403Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra403RequestHeader\": " + RA403RequestHeader.toString()
				+ ", \"ra403Output\": " + RA403Output.toString() +", " +  super.toString() + "}";
	}

}

