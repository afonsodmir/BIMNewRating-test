package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA319Request;


public class RA319Response extends Response  {



    RA319Output RA319Output;

	RA319Request RA319Request;
	 
	 
    public RA319Request getRA319Request() {
        return RA319Request;
    }

    public void setRA319Request(RA319Request RA319Request) {
        this.RA319Request = RA319Request;
    }

    public RA319Output getRA319Output() {
        return RA319Output;
    }

    public void setRA319Output(RA319Output RA319Output) {
        this.RA319Output = RA319Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra319Request\": " + RA319Request.toString()
			+ ", \"ra319Output\": " + RA319Output.toString() +", " +  super.toString() + "}";
	}

}

