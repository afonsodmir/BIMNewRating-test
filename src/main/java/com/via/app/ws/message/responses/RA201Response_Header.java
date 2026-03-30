package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA201RequestHeader;


public class RA201Response_Header extends Response  {



    RA201Output RA201Output;

	RA201RequestHeader RA201RequestHeader;
	 
	 
    public RA201RequestHeader getRA201RequestHeader() {
        return RA201RequestHeader;
    }

    public void setRA201RequestHeader(RA201RequestHeader RA201RequestHeader) {
        this.RA201RequestHeader = RA201RequestHeader;
    }

    public RA201Output getRA201Output() {
        return RA201Output;
    }

    public void setRA201Output(RA201Output RA201Output) {
        this.RA201Output = RA201Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra201RequestHeader\": " + RA201RequestHeader.toString()
				+ ", \"ra201Output\": " + RA201Output.toString() +", " +  super.toString() + "}";
	}

}

