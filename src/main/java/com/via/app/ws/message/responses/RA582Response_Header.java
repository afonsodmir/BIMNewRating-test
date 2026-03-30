package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA582RequestHeader;


public class RA582Response_Header extends Response  {



    RA582Output RA582Output;

	RA582RequestHeader RA582RequestHeader;
	 
	 
    public RA582RequestHeader getRA582RequestHeader() {
        return RA582RequestHeader;
    }

    public void setRA582RequestHeader(RA582RequestHeader RA582RequestHeader) {
        this.RA582RequestHeader = RA582RequestHeader;
    }

    public RA582Output getRA582Output() {
        return RA582Output;
    }

    public void setRA582Output(RA582Output RA582Output) {
        this.RA582Output = RA582Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra582RequestHeader\": " + RA582RequestHeader.toString()
				+ ", \"ra582Output\": " + RA582Output.toString() +", " +  super.toString() + "}";
	}

}

