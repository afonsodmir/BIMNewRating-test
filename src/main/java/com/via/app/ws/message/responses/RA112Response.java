package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA112Request;


public class RA112Response extends Response  {



    RA112Output RA112Output;

	RA112Request RA112Request;
	 
	 
    public RA112Request getRA112Request() {
        return RA112Request;
    }

    public void setRA112Request(RA112Request RA112Request) {
        this.RA112Request = RA112Request;
    }

    public RA112Output getRA112Output() {
        return RA112Output;
    }

    public void setRA112Output(RA112Output RA112Output) {
        this.RA112Output = RA112Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra112Request\": " + RA112Request.toString()
			+ ", \"ra112Output\": " + RA112Output.toString() +", " +  super.toString() + "}";
	}

}

