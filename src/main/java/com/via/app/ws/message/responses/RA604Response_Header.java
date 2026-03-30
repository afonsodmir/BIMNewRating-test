package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA604RequestHeader;


public class RA604Response_Header extends Response  {



    RA604Output RA604Output;

	RA604RequestHeader RA604RequestHeader;
	 
	 
    public RA604RequestHeader getRA604RequestHeader() {
        return RA604RequestHeader;
    }

    public void setRA604RequestHeader(RA604RequestHeader RA604RequestHeader) {
        this.RA604RequestHeader = RA604RequestHeader;
    }

    public RA604Output getRA604Output() {
        return RA604Output;
    }

    public void setRA604Output(RA604Output RA604Output) {
        this.RA604Output = RA604Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra604RequestHeader\": " + RA604RequestHeader.toString()
				+ ", \"ra604Output\": " + RA604Output.toString() +", " +  super.toString() + "}";
	}

}

