package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA101Request;


public class RA101Response extends Response  {



    RA101Output RA101Output;

	RA101Request RA101Request;
	 
	 
    public RA101Request getRA101Request() {
        return RA101Request;
    }

    public void setRA101Request(RA101Request RA101Request) {
        this.RA101Request = RA101Request;
    }

    public RA101Output getRA101Output() {
        return RA101Output;
    }

    public void setRA101Output(RA101Output RA101Output) {
        this.RA101Output = RA101Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra101Request\": " + RA101Request.toString()
			+ ", \"ra101Output\": " + RA101Output.toString() +", " +  super.toString() + "}";
	}

}


