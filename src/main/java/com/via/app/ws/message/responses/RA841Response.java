package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA841Request;


public class RA841Response extends Response  {



    RA841Output RA841Output;

	RA841Request RA841Request;
	 
	 
    public RA841Request getRA841Request() {
        return RA841Request;
    }

    public void setRA841Request(RA841Request RA841Request) {
        this.RA841Request = RA841Request;
    }

    public RA841Output getRA841Output() {
        return RA841Output;
    }

    public void setRA841Output(RA841Output RA841Output) {
        this.RA841Output = RA841Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra841Request\": " + RA841Request.toString()
			+ ", \"ra841Output\": " + RA841Output.toString() +", " +  super.toString() + "}";
	}

}

