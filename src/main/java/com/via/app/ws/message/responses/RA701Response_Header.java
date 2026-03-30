package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA701RequestHeader;


public class RA701Response_Header extends Response  {



    RA701Output RA701Output;

	RA701RequestHeader RA701RequestHeader;
	 
	 
    public RA701RequestHeader getRA701RequestHeader() {
        return RA701RequestHeader;
    }

    public void setRA701RequestHeader(RA701RequestHeader RA701RequestHeader) {
        this.RA701RequestHeader = RA701RequestHeader;
    }

    public RA701Output getRA701Output() {
        return RA701Output;
    }

    public void setRA701Output(RA701Output RA701Output) {
        this.RA701Output = RA701Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra701RequestHeader\": " + RA701RequestHeader.toString()
				+ ", \"ra701Output\": " + RA701Output.toString() +", " +  super.toString() + "}";
	}

}

