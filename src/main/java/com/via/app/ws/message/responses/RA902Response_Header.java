package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA902RequestHeader;


public class RA902Response_Header extends Response  {



    RA902Output RA902Output;

	RA902RequestHeader RA902RequestHeader;
	 
	 
    public RA902RequestHeader getRA902RequestHeader() {
        return RA902RequestHeader;
    }

    public void setRA902RequestHeader(RA902RequestHeader RA902RequestHeader) {
        this.RA902RequestHeader = RA902RequestHeader;
    }

    public RA902Output getRA902Output() {
        return RA902Output;
    }

    public void setRA902Output(RA902Output RA902Output) {
        this.RA902Output = RA902Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra902RequestHeader\": " + RA902RequestHeader.toString()
				+ ", \"ra902Output\": " + RA902Output.toString() +", " +  super.toString() + "}";
	}

}

