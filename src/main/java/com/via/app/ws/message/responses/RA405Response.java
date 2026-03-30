package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA405Request;


public class RA405Response extends Response  {



    RA405Output RA405Output;

	RA405Request RA405Request;
	 
	 
    public RA405Request getRA405Request() {
        return RA405Request;
    }

    public void setRA405Request(RA405Request RA405Request) {
        this.RA405Request = RA405Request;
    }

    public RA405Output getRA405Output() {
        return RA405Output;
    }

    public void setRA405Output(RA405Output RA405Output) {
        this.RA405Output = RA405Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra405Request\": " + RA405Request.toString()
			+ ", \"ra405Output\": " + RA405Output.toString() +", " +  super.toString() + "}";
	}

}

