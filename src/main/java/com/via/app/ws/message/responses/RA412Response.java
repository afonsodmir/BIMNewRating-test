package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA412Request;


public class RA412Response extends Response  {



    RA412Output RA412Output;

	RA412Request RA412Request;
	 
	 
    public RA412Request getRA412Request() {
        return RA412Request;
    }

    public void setRA412Request(RA412Request RA412Request) {
        this.RA412Request = RA412Request;
    }

    public RA412Output getRA412Output() {
        return RA412Output;
    }

    public void setRA412Output(RA412Output RA412Output) {
        this.RA412Output = RA412Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra412Request\": " + RA412Request.toString()
			+ ", \"ra412Output\": " + RA412Output.toString() +", " +  super.toString() + "}";
	}

}

