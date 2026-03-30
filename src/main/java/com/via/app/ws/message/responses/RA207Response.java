package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA207Request;


public class RA207Response extends Response  {



    RA207Output RA207Output;

	RA207Request RA207Request;
	 
	 
    public RA207Request getRA207Request() {
        return RA207Request;
    }

    public void setRA207Request(RA207Request RA207Request) {
        this.RA207Request = RA207Request;
    }

    public RA207Output getRA207Output() {
        return RA207Output;
    }

    public void setRA207Output(RA207Output RA207Output) {
        this.RA207Output = RA207Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra207Request\": " + RA207Request.toString()
			+ ", \"ra207Output\": " + RA207Output.toString() +", " +  super.toString() + "}";
	}

}

