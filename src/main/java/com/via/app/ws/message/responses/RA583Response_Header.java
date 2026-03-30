package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA583RequestHeader;


public class RA583Response_Header extends Response  {



    RA583Output RA583Output;

	RA583RequestHeader RA583RequestHeader;
	 
	 
    public RA583RequestHeader getRA583RequestHeader() {
        return RA583RequestHeader;
    }

    public void setRA583RequestHeader(RA583RequestHeader RA583RequestHeader) {
        this.RA583RequestHeader = RA583RequestHeader;
    }

    public RA583Output getRA583Output() {
        return RA583Output;
    }

    public void setRA583Output(RA583Output RA583Output) {
        this.RA583Output = RA583Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra583RequestHeader\": " + RA583RequestHeader.toString()
				+ ", \"ra583Output\": " + RA583Output.toString() +", " +  super.toString() + "}";
	}

}

