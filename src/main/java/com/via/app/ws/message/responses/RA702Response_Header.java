package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA702RequestHeader;


public class RA702Response_Header extends Response  {



    RA702Output RA702Output;

	RA702RequestHeader RA702RequestHeader;
	 
	 
    public RA702RequestHeader getRA702RequestHeader() {
        return RA702RequestHeader;
    }

    public void setRA702RequestHeader(RA702RequestHeader RA702RequestHeader) {
        this.RA702RequestHeader = RA702RequestHeader;
    }

    public RA702Output getRA702Output() {
        return RA702Output;
    }

    public void setRA702Output(RA702Output RA702Output) {
        this.RA702Output = RA702Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra702RequestHeader\": " + RA702RequestHeader.toString()
				+ ", \"ra702Output\": " + RA702Output.toString() +", " +  super.toString() + "}";
	}

}

