package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA501RequestHeader;


public class RA501Response_Header extends Response  {



    RA501Output RA501Output;

	RA501RequestHeader RA501RequestHeader;
	 
	 
    public RA501RequestHeader getRA501RequestHeader() {
        return RA501RequestHeader;
    }

    public void setRA501RequestHeader(RA501RequestHeader RA501RequestHeader) {
        this.RA501RequestHeader = RA501RequestHeader;
    }

    public RA501Output getRA501Output() {
        return RA501Output;
    }

    public void setRA501Output(RA501Output RA501Output) {
        this.RA501Output = RA501Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra501RequestHeader\": " + RA501RequestHeader.toString()
				+ ", \"ra501Output\": " + RA501Output.toString() +", " +  super.toString() + "}";
	}

}

