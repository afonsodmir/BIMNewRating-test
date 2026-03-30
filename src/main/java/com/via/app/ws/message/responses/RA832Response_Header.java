package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA832RequestHeader;


public class RA832Response_Header extends Response  {



    RA832Output RA832Output;

	RA832RequestHeader RA832RequestHeader;
	 
	 
    public RA832RequestHeader getRA832RequestHeader() {
        return RA832RequestHeader;
    }

    public void setRA832RequestHeader(RA832RequestHeader RA832RequestHeader) {
        this.RA832RequestHeader = RA832RequestHeader;
    }

    public RA832Output getRA832Output() {
        return RA832Output;
    }

    public void setRA832Output(RA832Output RA832Output) {
        this.RA832Output = RA832Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra832RequestHeader\": " + RA832RequestHeader.toString()
				+ ", \"ra832Output\": " + RA832Output.toString() +", " +  super.toString() + "}";
	}

}

