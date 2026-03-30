package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA161Request;


public class RA161Response extends Response  {



    RA161Output RA161Output;

	RA161Request RA161Request;
	 
	 
    public RA161Request getRA161Request() {
        return RA161Request;
    }

    public void setRA161Request(RA161Request RA161Request) {
        this.RA161Request = RA161Request;
    }

    public RA161Output getRA161Output() {
        return RA161Output;
    }

    public void setRA161Output(RA161Output RA161Output) {
        this.RA161Output = RA161Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra161Request\": " + RA161Request.toString()
			+ ", \"ra161Output\": " + RA161Output.toString() +", " +  super.toString() + "}";
	}

}

