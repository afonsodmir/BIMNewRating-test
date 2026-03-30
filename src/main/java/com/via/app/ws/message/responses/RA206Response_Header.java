package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA206RequestHeader;


public class RA206Response_Header extends Response  {



    RA206Output RA206Output;

	RA206RequestHeader RA206RequestHeader;
	 
	 
    public RA206RequestHeader getRA206RequestHeader() {
        return RA206RequestHeader;
    }

    public void setRA206RequestHeader(RA206RequestHeader RA206RequestHeader) {
        this.RA206RequestHeader = RA206RequestHeader;
    }

    public RA206Output getRA206Output() {
        return RA206Output;
    }

    public void setRA206Output(RA206Output RA206Output) {
        this.RA206Output = RA206Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra206RequestHeader\": " + RA206RequestHeader.toString()
				+ ", \"ra206Output\": " + RA206Output.toString() +", " +  super.toString() + "}";
	}

}

