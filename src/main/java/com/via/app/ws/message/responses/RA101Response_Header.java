package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA101RequestHeader;


public class RA101Response_Header extends Response  {



    RA101Output RA101Output;

	RA101RequestHeader RA101RequestHeader;
	 
	 
    public RA101RequestHeader getRA101RequestHeader() {
        return RA101RequestHeader;
    }

    public void setRA101RequestHeader(RA101RequestHeader RA101RequestHeader) {
        this.RA101RequestHeader = RA101RequestHeader;
    }

    public RA101Output getRA101Output() {
        return RA101Output;
    }

    public void setRA101Output(RA101Output RA101Output) {
        this.RA101Output = RA101Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra101RequestHeader\": " + RA101RequestHeader.toString()
				+ ", \"ra101Output\": " + RA101Output.toString() +", " +  super.toString() + "}";
	}

}