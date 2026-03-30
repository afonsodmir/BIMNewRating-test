package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA403Request;


public class RA403Response extends Response  {



    RA403Output RA403Output;

	RA403Request RA403Request;
	 
	 
    public RA403Request getRA403Request() {
        return RA403Request;
    }

    public void setRA403Request(RA403Request RA403Request) {
        this.RA403Request = RA403Request;
    }

    public RA403Output getRA403Output() {
        return RA403Output;
    }

    public void setRA403Output(RA403Output RA403Output) {
        this.RA403Output = RA403Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra403Request\": " + RA403Request.toString()
			+ ", \"ra403Output\": " + RA403Output.toString() +", " +  super.toString() + "}";
	}

}

