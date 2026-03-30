package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA871RequestHeader;


public class RA871Response_Header extends Response  {



    RA871Output RA871Output;

	RA871RequestHeader RA871RequestHeader;
	 
	 
    public RA871RequestHeader getRA871RequestHeader() {
        return RA871RequestHeader;
    }

    public void setRA871RequestHeader(RA871RequestHeader RA871RequestHeader) {
        this.RA871RequestHeader = RA871RequestHeader;
    }

    public RA871Output getRA871Output() {
        return RA871Output;
    }

    public void setRA871Output(RA871Output RA871Output) {
        this.RA871Output = RA871Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra871RequestHeader\": " + RA871RequestHeader.toString()
				+ ", \"ra871Output\": " + RA871Output.toString() +", " +  super.toString() + "}";
	}

}

