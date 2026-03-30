package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA841RequestHeader;


public class RA841Response_Header extends Response  {



    RA841Output RA841Output;

	RA841RequestHeader RA841RequestHeader;
	 
	 
    public RA841RequestHeader getRA841RequestHeader() {
        return RA841RequestHeader;
    }

    public void setRA841RequestHeader(RA841RequestHeader RA841RequestHeader) {
        this.RA841RequestHeader = RA841RequestHeader;
    }

    public RA841Output getRA841Output() {
        return RA841Output;
    }

    public void setRA841Output(RA841Output RA841Output) {
        this.RA841Output = RA841Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra841RequestHeader\": " + RA841RequestHeader.toString()
				+ ", \"ra841Output\": " + RA841Output.toString() +", " +  super.toString() + "}";
	}

}

