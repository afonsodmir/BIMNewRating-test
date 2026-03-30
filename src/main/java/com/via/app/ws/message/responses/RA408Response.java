package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA408Request;


public class RA408Response extends Response  {



    RA408Output RA408Output;

	RA408Request RA408Request;
	 
	 
    public RA408Request getRA408Request() {
        return RA408Request;
    }

    public void setRA408Request(RA408Request RA408Request) {
        this.RA408Request = RA408Request;
    }

    public RA408Output getRA408Output() {
        return RA408Output;
    }

    public void setRA408Output(RA408Output RA408Output) {
        this.RA408Output = RA408Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra408Request\": " + RA408Request.toString()
			+ ", \"ra408Output\": " + RA408Output.toString() +", " +  super.toString() + "}";
	}

}

