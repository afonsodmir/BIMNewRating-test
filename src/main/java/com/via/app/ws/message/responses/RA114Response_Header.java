package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA114RequestHeader;


public class RA114Response_Header extends Response  {



    RA114Output RA114Output;

	RA114RequestHeader RA114RequestHeader;
	 
	 
    public RA114RequestHeader getRA114RequestHeader() {
        return RA114RequestHeader;
    }

    public void setRA114RequestHeader(RA114RequestHeader RA114RequestHeader) {
        this.RA114RequestHeader = RA114RequestHeader;
    }

    public RA114Output getRA114Output() {
        return RA114Output;
    }

    public void setRA114Output(RA114Output RA114Output) {
        this.RA114Output = RA114Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra114RequestHeader\": " + RA114RequestHeader.toString()
				+ ", \"ra114Output\": " + RA114Output.toString() +", " +  super.toString() + "}";
	}

}

