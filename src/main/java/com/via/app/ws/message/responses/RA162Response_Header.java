package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA162RequestHeader;


public class RA162Response_Header extends Response  {



    RA162Output RA162Output;

	RA162RequestHeader RA162RequestHeader;
	 
	 
    public RA162RequestHeader getRA162RequestHeader() {
        return RA162RequestHeader;
    }

    public void setRA162RequestHeader(RA162RequestHeader RA162RequestHeader) {
        this.RA162RequestHeader = RA162RequestHeader;
    }

    public RA162Output getRA162Output() {
        return RA162Output;
    }

    public void setRA162Output(RA162Output RA162Output) {
        this.RA162Output = RA162Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra162RequestHeader\": " + RA162RequestHeader.toString()
				+ ", \"ra162Output\": " + RA162Output.toString() +", " +  super.toString() + "}";
	}

}

