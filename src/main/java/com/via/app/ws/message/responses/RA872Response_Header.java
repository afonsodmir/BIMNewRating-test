package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA872RequestHeader;


public class RA872Response_Header extends Response  {



    RA872Output RA872Output;

	RA872RequestHeader RA872RequestHeader;
	 
	 
    public RA872RequestHeader getRA872RequestHeader() {
        return RA872RequestHeader;
    }

    public void setRA872RequestHeader(RA872RequestHeader RA872RequestHeader) {
        this.RA872RequestHeader = RA872RequestHeader;
    }

    public RA872Output getRA872Output() {
        return RA872Output;
    }

    public void setRA872Output(RA872Output RA872Output) {
        this.RA872Output = RA872Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra872RequestHeader\": " + RA872RequestHeader.toString()
				+ ", \"ra872Output\": " + RA872Output.toString() +", " +  super.toString() + "}";
	}

}

