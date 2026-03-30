package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA208RequestHeader;


public class RA208Response_Header extends Response  {



    RA208Output RA208Output;

	RA208RequestHeader RA208RequestHeader;
	 
	 
    public RA208RequestHeader getRA208RequestHeader() {
        return RA208RequestHeader;
    }

    public void setRA208RequestHeader(RA208RequestHeader RA208RequestHeader) {
        this.RA208RequestHeader = RA208RequestHeader;
    }

    public RA208Output getRA208Output() {
        return RA208Output;
    }

    public void setRA208Output(RA208Output RA208Output) {
        this.RA208Output = RA208Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra208RequestHeader\": " + RA208RequestHeader.toString()
				+ ", \"ra208Output\": " + RA208Output.toString() +", " +  super.toString() + "}";
	}

}

