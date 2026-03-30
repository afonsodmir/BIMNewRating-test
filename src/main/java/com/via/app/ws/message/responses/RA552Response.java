package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA552Request;


public class RA552Response extends Response  {



    RA552Output RA552Output;

	RA552Request RA552Request;
	 
	 
    public RA552Request getRA552Request() {
        return RA552Request;
    }

    public void setRA552Request(RA552Request RA552Request) {
        this.RA552Request = RA552Request;
    }

    public RA552Output getRA552Output() {
        return RA552Output;
    }

    public void setRA552Output(RA552Output RA552Output) {
        this.RA552Output = RA552Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra552Request\": " + RA552Request.toString()
			+ ", \"ra552Output\": " + RA552Output.toString() +", " +  super.toString() + "}";
	}

}

