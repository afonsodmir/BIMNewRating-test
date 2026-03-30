package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA102RequestHeader;


public class RA102Response_Header extends Response  {



    RA102Output RA102Output;

	RA102RequestHeader RA102RequestHeader;
	 
	 
    public RA102RequestHeader getRA102RequestHeader() {
        return RA102RequestHeader;
    }

    public void setRA102RequestHeader(RA102RequestHeader RA102RequestHeader) {
        this.RA102RequestHeader = RA102RequestHeader;
    }

    public RA102Output getRA102Output() {
        return RA102Output;
    }

    public void setRA102Output(RA102Output RA102Output) {
        this.RA102Output = RA102Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra102RequestHeader\": " + RA102RequestHeader.toString()
				+ ", \"ra102Output\": " + RA102Output.toString() +", " +  super.toString() + "}";
	}

}

