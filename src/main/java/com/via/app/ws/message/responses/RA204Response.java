package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA204Request;


public class RA204Response extends Response  {



    RA204Output RA204Output;

	RA204Request RA204Request;
	 
	 
    public RA204Request getRA204Request() {
        return RA204Request;
    }

    public void setRA204Request(RA204Request RA204Request) {
        this.RA204Request = RA204Request;
    }

    public RA204Output getRA204Output() {
        return RA204Output;
    }

    public void setRA204Output(RA204Output RA204Output) {
        this.RA204Output = RA204Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra204Request\": " + RA204Request.toString()
			+ ", \"ra204Output\": " + RA204Output.toString() +", " +  super.toString() + "}";
	}

}

