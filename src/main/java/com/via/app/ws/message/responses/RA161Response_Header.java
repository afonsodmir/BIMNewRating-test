package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA161RequestHeader;


public class RA161Response_Header extends Response  {



    RA161Output RA161Output;

	RA161RequestHeader RA161RequestHeader;
	 
	 
    public RA161RequestHeader getRA161RequestHeader() {
        return RA161RequestHeader;
    }

    public void setRA161RequestHeader(RA161RequestHeader RA161RequestHeader) {
        this.RA161RequestHeader = RA161RequestHeader;
    }

    public RA161Output getRA161Output() {
        return RA161Output;
    }

    public void setRA161Output(RA161Output RA161Output) {
        this.RA161Output = RA161Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra161RequestHeader\": " + RA161RequestHeader.toString()
				+ ", \"ra161Output\": " + RA161Output.toString() +", " +  super.toString() + "}";
	}

}

