package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA624RequestHeader;


public class RA624Response_Header extends Response  {



    RA624Output RA624Output;

	RA624RequestHeader RA624RequestHeader;
	 
	 
    public RA624RequestHeader getRA624RequestHeader() {
        return RA624RequestHeader;
    }

    public void setRA624RequestHeader(RA624RequestHeader RA624RequestHeader) {
        this.RA624RequestHeader = RA624RequestHeader;
    }

    public RA624Output getRA624Output() {
        return RA624Output;
    }

    public void setRA624Output(RA624Output RA624Output) {
        this.RA624Output = RA624Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra624RequestHeader\": " + RA624RequestHeader.toString()
				+ ", \"ra624Output\": " + RA624Output.toString() +", " +  super.toString() + "}";
	}

}

