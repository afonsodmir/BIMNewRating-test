package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA873RequestHeader;


public class RA873Response_Header extends Response  {



    RA873Output RA873Output;

	RA873RequestHeader RA873RequestHeader;
	 
	 
    public RA873RequestHeader getRA873RequestHeader() {
        return RA873RequestHeader;
    }

    public void setRA873RequestHeader(RA873RequestHeader RA873RequestHeader) {
        this.RA873RequestHeader = RA873RequestHeader;
    }

    public RA873Output getRA873Output() {
        return RA873Output;
    }

    public void setRA873Output(RA873Output RA873Output) {
        this.RA873Output = RA873Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra873RequestHeader\": " + RA873RequestHeader.toString()
				+ ", \"ra873Output\": " + RA873Output.toString() +", " +  super.toString() + "}";
	}

}

