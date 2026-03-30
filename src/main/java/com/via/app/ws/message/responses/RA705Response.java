package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA705Request;


public class RA705Response extends Response  {



    RA705Output RA705Output;

	RA705Request RA705Request;
	 
	 
    public RA705Request getRA705Request() {
        return RA705Request;
    }

    public void setRA705Request(RA705Request RA705Request) {
        this.RA705Request = RA705Request;
    }

    public RA705Output getRA705Output() {
        return RA705Output;
    }

    public void setRA705Output(RA705Output RA705Output) {
        this.RA705Output = RA705Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra705Request\": " + RA705Request.toString()
			+ ", \"ra705Output\": " + RA705Output.toString() +", " +  super.toString() + "}";
	}

}

