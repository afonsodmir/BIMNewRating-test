package com.via.app.ws.message.responses;

import via.rest.arq.Response;
import com.via.app.ws.message.requests.*;

public class RA186Response_Header extends Response  {



    RA186Output RA186Output;

	RA186RequestHeader RA186RequestHeader;
	 
	 
    public RA186RequestHeader getRA186RequestHeader() {
        return RA186RequestHeader;
    }

    public void setRA186RequestHeader(RA186RequestHeader RA186RequestHeader) {
        this.RA186RequestHeader = RA186RequestHeader;
    }

    public RA186Output getRA186Output() {
        return RA186Output;
    }

    public void setRA186Output(RA186Output RA186Output) {
        this.RA186Output = RA186Output;
    }

  

  @Override
	public String toString() {
		return "{\"RA186RequestHeader\": " + RA186RequestHeader.toString()
				+ ", \"RA186Output\": " + RA186Output.toString() +", " +  super.toString() + "}";
	}

}

