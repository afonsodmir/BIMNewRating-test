package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA553Request;


public class RA553Response extends Response  {



    RA553Output RA553Output;

	RA553Request RA553Request;
	 
	 
    public RA553Request getRA553Request() {
        return RA553Request;
    }

    public void setRA553Request(RA553Request RA553Request) {
        this.RA553Request = RA553Request;
    }

    public RA553Output getRA553Output() {
        return RA553Output;
    }

    public void setRA553Output(RA553Output RA553Output) {
        this.RA553Output = RA553Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra553Request\": " + RA553Request.toString()
			+ ", \"ra553Output\": " + RA553Output.toString() +", " +  super.toString() + "}";
	}

}

