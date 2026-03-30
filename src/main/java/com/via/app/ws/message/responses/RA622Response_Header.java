package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA622RequestHeader;


public class RA622Response_Header extends Response  {



    RA622Output RA622Output;

	RA622RequestHeader RA622RequestHeader;
	 
	 
    public RA622RequestHeader getRA622RequestHeader() {
        return RA622RequestHeader;
    }

    public void setRA622RequestHeader(RA622RequestHeader RA622RequestHeader) {
        this.RA622RequestHeader = RA622RequestHeader;
    }

    public RA622Output getRA622Output() {
        return RA622Output;
    }

    public void setRA622Output(RA622Output RA622Output) {
        this.RA622Output = RA622Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra622RequestHeader\": " + RA622RequestHeader.toString()
				+ ", \"ra622Output\": " + RA622Output.toString() +", " +  super.toString() + "}";
	}

}

