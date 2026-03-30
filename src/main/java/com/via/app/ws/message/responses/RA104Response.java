package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA104Request;


public class RA104Response extends Response  {



    RA104Output RA104Output;

	RA104Request RA104Request;
	 
	 
    public RA104Request getRA104Request() {
        return RA104Request;
    }

    public void setRA104Request(RA104Request RA104Request) {
        this.RA104Request = RA104Request;
    }

    public RA104Output getRA104Output() {
        return RA104Output;
    }

    public void setRA104Output(RA104Output RA104Output) {
        this.RA104Output = RA104Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra104Request\": " + RA104Request.toString()
			+ ", \"ra104Output\": " + RA104Output.toString() +", " +  super.toString() + "}";
	}

}

