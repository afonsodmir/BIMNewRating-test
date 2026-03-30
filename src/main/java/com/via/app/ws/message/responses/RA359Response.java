package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA359Request;


public class RA359Response extends Response  {



    RA359Output RA359Output;

	RA359Request RA359Request;
	 
	 
    public RA359Request getRA359Request() {
        return RA359Request;
    }

    public void setRA359Request(RA359Request RA359Request) {
        this.RA359Request = RA359Request;
    }

    public RA359Output getRA359Output() {
        return RA359Output;
    }

    public void setRA359Output(RA359Output RA359Output) {
        this.RA359Output = RA359Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra359Request\": " + RA359Request.toString()
			+ ", \"ra359Output\": " + RA359Output.toString() +", " +  super.toString() + "}";
	}

}

