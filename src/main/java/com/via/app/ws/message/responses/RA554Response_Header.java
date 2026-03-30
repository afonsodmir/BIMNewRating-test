package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA554RequestHeader;


public class RA554Response_Header extends Response  {



    RA554Output RA554Output;

	RA554RequestHeader RA554RequestHeader;
	 
	 
    public RA554RequestHeader getRA554RequestHeader() {
        return RA554RequestHeader;
    }

    public void setRA554RequestHeader(RA554RequestHeader RA554RequestHeader) {
        this.RA554RequestHeader = RA554RequestHeader;
    }

    public RA554Output getRA554Output() {
        return RA554Output;
    }

    public void setRA554Output(RA554Output RA554Output) {
        this.RA554Output = RA554Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra554RequestHeader\": " + RA554RequestHeader.toString()
				+ ", \"ra554Output\": " + RA554Output.toString() +", " +  super.toString() + "}";
	}

}

