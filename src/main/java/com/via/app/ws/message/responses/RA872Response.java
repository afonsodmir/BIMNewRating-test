package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA872Request;


public class RA872Response extends Response  {



    RA872Output RA872Output;

	RA872Request RA872Request;
	 
	 
    public RA872Request getRA872Request() {
        return RA872Request;
    }

    public void setRA872Request(RA872Request RA872Request) {
        this.RA872Request = RA872Request;
    }

    public RA872Output getRA872Output() {
        return RA872Output;
    }

    public void setRA872Output(RA872Output RA872Output) {
        this.RA872Output = RA872Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra872Request\": " + RA872Request.toString()
			+ ", \"ra872Output\": " + RA872Output.toString() +", " +  super.toString() + "}";
	}

}

