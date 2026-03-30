package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA551RequestHeader;


public class RA551Response_Header extends Response  {



    RA551Output RA551Output;

	RA551RequestHeader RA551RequestHeader;
	 
	 
    public RA551RequestHeader getRA551RequestHeader() {
        return RA551RequestHeader;
    }

    public void setRA551RequestHeader(RA551RequestHeader RA551RequestHeader) {
        this.RA551RequestHeader = RA551RequestHeader;
    }

    public RA551Output getRA551Output() {
        return RA551Output;
    }

    public void setRA551Output(RA551Output RA551Output) {
        this.RA551Output = RA551Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra551RequestHeader\": " + RA551RequestHeader.toString()
				+ ", \"ra551Output\": " + RA551Output.toString() +", " +  super.toString() + "}";
	}

}

