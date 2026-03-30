package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA402Request;


public class RA402Response extends Response  {



    RA402Output RA402Output;

	RA402Request RA402Request;
	 
	 
    public RA402Request getRA402Request() {
        return RA402Request;
    }

    public void setRA402Request(RA402Request RA402Request) {
        this.RA402Request = RA402Request;
    }

    public RA402Output getRA402Output() {
        return RA402Output;
    }

    public void setRA402Output(RA402Output RA402Output) {
        this.RA402Output = RA402Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra402Request\": " + RA402Request.toString()
			+ ", \"ra402Output\": " + RA402Output.toString() +", " +  super.toString() + "}";
	}

}

