package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA904Request;


public class RA904Response extends Response  {



    RA904Output RA904Output;

	RA904Request RA904Request;
	 
	 
    public RA904Request getRA904Request() {
        return RA904Request;
    }

    public void setRA904Request(RA904Request RA904Request) {
        this.RA904Request = RA904Request;
    }

    public RA904Output getRA904Output() {
        return RA904Output;
    }

    public void setRA904Output(RA904Output RA904Output) {
        this.RA904Output = RA904Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra904Request\": " + RA904Request.toString()
			+ ", \"ra904Output\": " + RA904Output.toString() +", " +  super.toString() + "}";
	}

}

