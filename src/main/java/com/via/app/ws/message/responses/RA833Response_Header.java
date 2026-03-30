package com.via.app.ws.message.responses;


import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA833RequestHeader;


public class RA833Response_Header extends Response  {



    RA833Output RA833Output;

	RA833RequestHeader RA833RequestHeader;
	 
	 
    public RA833RequestHeader getRA833RequestHeader() {
        return RA833RequestHeader;
    }

    public void setRA833RequestHeader(RA833RequestHeader RA833RequestHeader) {
        this.RA833RequestHeader = RA833RequestHeader;
    }

    public RA833Output getRA833Output() {
        return RA833Output;
    }

    public void setRA833Output(RA833Output RA833Output) {
        this.RA833Output = RA833Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra833RequestHeader\": " + RA833RequestHeader.toString()
				+ ", \"ra833Output\": " + RA833Output.toString() +", " +  super.toString() + "}";
	}

}

