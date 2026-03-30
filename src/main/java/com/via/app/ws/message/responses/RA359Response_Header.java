package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA359RequestHeader;


public class RA359Response_Header extends Response  {



    RA359Output RA359Output;

	RA359RequestHeader RA359RequestHeader;
	 
	 
    public RA359RequestHeader getRA359RequestHeader() {
        return RA359RequestHeader;
    }

    public void setRA359RequestHeader(RA359RequestHeader RA359RequestHeader) {
        this.RA359RequestHeader = RA359RequestHeader;
    }

    public RA359Output getRA359Output() {
        return RA359Output;
    }

    public void setRA359Output(RA359Output RA359Output) {
        this.RA359Output = RA359Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra359RequestHeader\": " + RA359RequestHeader.toString()
				+ ", \"ra359Output\": " + RA359Output.toString() +", " +  super.toString() + "}";
	}

}

