package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA162Request;


public class RA162Response extends Response  {



    RA162Output RA162Output;

	RA162Request RA162Request;
	 
	 
    public RA162Request getRA162Request() {
        return RA162Request;
    }

    public void setRA162Request(RA162Request RA162Request) {
        this.RA162Request = RA162Request;
    }

    public RA162Output getRA162Output() {
        return RA162Output;
    }

    public void setRA162Output(RA162Output RA162Output) {
        this.RA162Output = RA162Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra162Request\": " + RA162Request.toString()
			+ ", \"ra162Output\": " + RA162Output.toString() +", " +  super.toString() + "}";
	}

}

