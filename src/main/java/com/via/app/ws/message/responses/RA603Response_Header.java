package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA603RequestHeader;


public class RA603Response_Header extends Response  {



    RA603Output RA603Output;

	RA603RequestHeader RA603RequestHeader;
	 
	 
    public RA603RequestHeader getRA603RequestHeader() {
        return RA603RequestHeader;
    }

    public void setRA603RequestHeader(RA603RequestHeader RA603RequestHeader) {
        this.RA603RequestHeader = RA603RequestHeader;
    }

    public RA603Output getRA603Output() {
        return RA603Output;
    }

    public void setRA603Output(RA603Output RA603Output) {
        this.RA603Output = RA603Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra603RequestHeader\": " + RA603RequestHeader.toString()
				+ ", \"ra603Output\": " + RA603Output.toString() +", " +  super.toString() + "}";
	}

}

