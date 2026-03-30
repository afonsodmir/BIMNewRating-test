package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA103RequestHeader;


public class RA103Response_Header extends Response  {



    RA103Output RA103Output;

	RA103RequestHeader RA103RequestHeader;
	 
	 
    public RA103RequestHeader getRA103RequestHeader() {
        return RA103RequestHeader;
    }

    public void setRA103RequestHeader(RA103RequestHeader RA103RequestHeader) {
        this.RA103RequestHeader = RA103RequestHeader;
    }

    public RA103Output getRA103Output() {
        return RA103Output;
    }

    public void setRA103Output(RA103Output RA103Output) {
        this.RA103Output = RA103Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra103RequestHeader\": " + RA103RequestHeader.toString()
				+ ", \"ra103Output\": " + RA103Output.toString() +", " +  super.toString() + "}";
	}

}

