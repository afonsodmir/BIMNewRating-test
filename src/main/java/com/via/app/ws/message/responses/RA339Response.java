package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA339Request;


public class RA339Response extends Response  {



    RA339Output RA339Output;

	RA339Request RA339Request;
	 
	 
    public RA339Request getRA339Request() {
        return RA339Request;
    }

    public void setRA339Request(RA339Request RA339Request) {
        this.RA339Request = RA339Request;
    }

    public RA339Output getRA339Output() {
        return RA339Output;
    }

    public void setRA339Output(RA339Output RA339Output) {
        this.RA339Output = RA339Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra339Request\": " + RA339Request.toString()
			+ ", \"ra339Output\": " + RA339Output.toString() +", " +  super.toString() + "}";
	}

}

