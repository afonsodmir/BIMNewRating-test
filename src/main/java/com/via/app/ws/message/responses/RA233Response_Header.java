package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA233RequestHeader;


public class RA233Response_Header extends Response  {



    RA233Output RA233Output;

	RA233RequestHeader RA233RequestHeader;
	 
	 
    public RA233RequestHeader getRA233RequestHeader() {
        return RA233RequestHeader;
    }

    public void setRA233RequestHeader(RA233RequestHeader RA233RequestHeader) {
        this.RA233RequestHeader = RA233RequestHeader;
    }

    public RA233Output getRA233Output() {
        return RA233Output;
    }

    public void setRA233Output(RA233Output RA233Output) {
        this.RA233Output = RA233Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra233RequestHeader\": " + RA233RequestHeader.toString()
				+ ", \"ra233Output\": " + RA233Output.toString() +", " +  super.toString() + "}";
	}

}

