package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA407Request;


public class RA407Response extends Response  {



    RA407Output RA407Output;

	RA407Request RA407Request;
	 
	 
    public RA407Request getRA407Request() {
        return RA407Request;
    }

    public void setRA407Request(RA407Request RA407Request) {
        this.RA407Request = RA407Request;
    }

    public RA407Output getRA407Output() {
        return RA407Output;
    }

    public void setRA407Output(RA407Output RA407Output) {
        this.RA407Output = RA407Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra407Request\": " + RA407Request.toString()
			+ ", \"ra407Output\": " + RA407Output.toString() +", " +  super.toString() + "}";
	}

}

