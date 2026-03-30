package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA339RequestHeader;


public class RA339Response_Header extends Response  {



    RA339Output RA339Output;

	RA339RequestHeader RA339RequestHeader;
	 
	 
    public RA339RequestHeader getRA339RequestHeader() {
        return RA339RequestHeader;
    }

    public void setRA339RequestHeader(RA339RequestHeader RA339RequestHeader) {
        this.RA339RequestHeader = RA339RequestHeader;
    }

    public RA339Output getRA339Output() {
        return RA339Output;
    }

    public void setRA339Output(RA339Output RA339Output) {
        this.RA339Output = RA339Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra339RequestHeader\": " + RA339RequestHeader.toString()
				+ ", \"ra339Output\": " + RA339Output.toString() +", " +  super.toString() + "}";
	}

}

