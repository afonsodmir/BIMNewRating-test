package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA832Request;


public class RA832Response extends Response  {



    RA832Output RA832Output;

	RA832Request RA832Request;
	 
	 
    public RA832Request getRA832Request() {
        return RA832Request;
    }

    public void setRA832Request(RA832Request RA832Request) {
        this.RA832Request = RA832Request;
    }

    public RA832Output getRA832Output() {
        return RA832Output;
    }

    public void setRA832Output(RA832Output RA832Output) {
        this.RA832Output = RA832Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra832Request\": " + RA832Request.toString()
			+ ", \"ra832Output\": " + RA832Output.toString() +", " +  super.toString() + "}";
	}

}

