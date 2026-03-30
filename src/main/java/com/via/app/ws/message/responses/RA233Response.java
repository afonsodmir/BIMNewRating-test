package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA233Request;


public class RA233Response extends Response  {



    RA233Output RA233Output;

	RA233Request RA233Request;
	 
	 
    public RA233Request getRA233Request() {
        return RA233Request;
    }

    public void setRA233Request(RA233Request RA233Request) {
        this.RA233Request = RA233Request;
    }

    public RA233Output getRA233Output() {
        return RA233Output;
    }

    public void setRA233Output(RA233Output RA233Output) {
        this.RA233Output = RA233Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra233Request\": " + RA233Request.toString()
			+ ", \"ra233Output\": " + RA233Output.toString() +", " +  super.toString() + "}";
	}

}

