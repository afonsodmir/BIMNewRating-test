package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA625RequestHeader;


public class RA625Response_Header extends Response  {



    RA625Output RA625Output;

	RA625RequestHeader RA625RequestHeader;
	 
	 
    public RA625RequestHeader getRA625RequestHeader() {
        return RA625RequestHeader;
    }

    public void setRA625RequestHeader(RA625RequestHeader RA625RequestHeader) {
        this.RA625RequestHeader = RA625RequestHeader;
    }

    public RA625Output getRA625Output() {
        return RA625Output;
    }

    public void setRA625Output(RA625Output RA625Output) {
        this.RA625Output = RA625Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra625RequestHeader\": " + RA625RequestHeader.toString()
				+ ", \"ra625Output\": " + RA625Output.toString() +", " +  super.toString() + "}";
	}

}

