package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA623RequestHeader;


public class RA623Response_Header extends Response  {



    RA623Output RA623Output;

	RA623RequestHeader RA623RequestHeader;
	 
	 
    public RA623RequestHeader getRA623RequestHeader() {
        return RA623RequestHeader;
    }

    public void setRA623RequestHeader(RA623RequestHeader RA623RequestHeader) {
        this.RA623RequestHeader = RA623RequestHeader;
    }

    public RA623Output getRA623Output() {
        return RA623Output;
    }

    public void setRA623Output(RA623Output RA623Output) {
        this.RA623Output = RA623Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra623RequestHeader\": " + RA623RequestHeader.toString()
				+ ", \"ra623Output\": " + RA623Output.toString() +", " +  super.toString() + "}";
	}

}

