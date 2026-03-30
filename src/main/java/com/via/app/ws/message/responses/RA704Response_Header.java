package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA704RequestHeader;


public class RA704Response_Header extends Response  {



    RA704Output RA704Output;

	RA704RequestHeader RA704RequestHeader;
	 
	 
    public RA704RequestHeader getRA704RequestHeader() {
        return RA704RequestHeader;
    }

    public void setRA704RequestHeader(RA704RequestHeader RA704RequestHeader) {
        this.RA704RequestHeader = RA704RequestHeader;
    }

    public RA704Output getRA704Output() {
        return RA704Output;
    }

    public void setRA704Output(RA704Output RA704Output) {
        this.RA704Output = RA704Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra704RequestHeader\": " + RA704RequestHeader.toString()
				+ ", \"ra704Output\": " + RA704Output.toString() +", " +  super.toString() + "}";
	}

}

