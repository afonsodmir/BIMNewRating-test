package com.via.app.ws.message.responses;

import via.rest.arq.Response;
import com.via.app.ws.message.requests.*;

public class RA186Response extends Response  {



    RA186Output RA186Output;

	RA186Request RA186Request;
	 
	 
    public RA186Request getRA186Request() {
        return RA186Request;
    }

    public void setRA186Request(RA186Request RA186Request) {
        this.RA186Request = RA186Request;
    }

    public RA186Output getRA186Output() {
        return RA186Output;
    }

    public void setRA186Output(RA186Output RA186Output) {
        this.RA186Output = RA186Output;
    }

  

  @Override
	public String toString() {
			return "{\"RA186Request\": " + RA186Request.toString()
			+ ", \"RA186Output\": " + RA186Output.toString() +", " +  super.toString() + "}";
	}

}

