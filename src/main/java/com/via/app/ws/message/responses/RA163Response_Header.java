package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA163RequestHeader;


public class RA163Response_Header extends Response  {



    RA163Output RA163Output;

	RA163RequestHeader RA163RequestHeader;
	 
	 
    public RA163RequestHeader getRA163RequestHeader() {
        return RA163RequestHeader;
    }

    public void setRA163RequestHeader(RA163RequestHeader RA163RequestHeader) {
        this.RA163RequestHeader = RA163RequestHeader;
    }

    public RA163Output getRA163Output() {
        return RA163Output;
    }

    public void setRA163Output(RA163Output RA163Output) {
        this.RA163Output = RA163Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra163RequestHeader\": " + RA163RequestHeader.toString()
				+ ", \"ra163Output\": " + RA163Output.toString() +", " +  super.toString() + "}";
	}

}

