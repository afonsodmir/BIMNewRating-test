package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA901RequestHeader;


public class RA901Response_Header extends Response  {



    RA901Output RA901Output;

	RA901RequestHeader RA901RequestHeader;
	 
	 
    public RA901RequestHeader getRA901RequestHeader() {
        return RA901RequestHeader;
    }

    public void setRA901RequestHeader(RA901RequestHeader RA901RequestHeader) {
        this.RA901RequestHeader = RA901RequestHeader;
    }

    public RA901Output getRA901Output() {
        return RA901Output;
    }

    public void setRA901Output(RA901Output RA901Output) {
        this.RA901Output = RA901Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra901RequestHeader\": " + RA901RequestHeader.toString()
				+ ", \"ra901Output\": " + RA901Output.toString() +", " +  super.toString() + "}";
	}

}

