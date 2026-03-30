package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA703Request;


public class RA703Response extends Response  {



    RA703Output RA703Output;

	RA703Request RA703Request;
	 
	 
    public RA703Request getRA703Request() {
        return RA703Request;
    }

    public void setRA703Request(RA703Request RA703Request) {
        this.RA703Request = RA703Request;
    }

    public RA703Output getRA703Output() {
        return RA703Output;
    }

    public void setRA703Output(RA703Output RA703Output) {
        this.RA703Output = RA703Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra703Request\": " + RA703Request.toString()
			+ ", \"ra703Output\": " + RA703Output.toString() +", " +  super.toString() + "}";
	}

}

