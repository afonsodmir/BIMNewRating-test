package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA207RequestHeader;


public class RA207Response_Header extends Response  {



    RA207Output RA207Output;

	RA207RequestHeader RA207RequestHeader;
	 
	 
    public RA207RequestHeader getRA207RequestHeader() {
        return RA207RequestHeader;
    }

    public void setRA207RequestHeader(RA207RequestHeader RA207RequestHeader) {
        this.RA207RequestHeader = RA207RequestHeader;
    }

    public RA207Output getRA207Output() {
        return RA207Output;
    }

    public void setRA207Output(RA207Output RA207Output) {
        this.RA207Output = RA207Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra207RequestHeader\": " + RA207RequestHeader.toString()
				+ ", \"ra207Output\": " + RA207Output.toString() +", " +  super.toString() + "}";
	}

}

