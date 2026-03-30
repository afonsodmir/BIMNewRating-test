package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA104RequestHeader;

public class RA104Response_Header extends Response  {



    RA104Output RA104Output;

	RA104RequestHeader RA104RequestHeader;
	 
	 
    public RA104RequestHeader getRA104RequestHeader() {
        return RA104RequestHeader;
    }

    public void setRA104RequestHeader(RA104RequestHeader RA104RequestHeader) {
        this.RA104RequestHeader = RA104RequestHeader;
    }

    public RA104Output getRA104Output() {
        return RA104Output;
    }

    public void setRA104Output(RA104Output RA104Output) {
        this.RA104Output = RA104Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra104RequestHeader\": " + RA104RequestHeader.toString()
				+ ", \"ra104Output\": " + RA104Output.toString() +", " +  super.toString() + "}";
	}

}

