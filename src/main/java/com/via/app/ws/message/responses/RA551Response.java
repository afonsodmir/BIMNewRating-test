package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA551Request;


public class RA551Response extends Response  {



    RA551Output RA551Output;

	RA551Request RA551Request;
	 
	 
    public RA551Request getRA551Request() {
        return RA551Request;
    }

    public void setRA551Request(RA551Request RA551Request) {
        this.RA551Request = RA551Request;
    }

    public RA551Output getRA551Output() {
        return RA551Output;
    }

    public void setRA551Output(RA551Output RA551Output) {
        this.RA551Output = RA551Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra551Request\": " + RA551Request.toString()
			+ ", \"ra551Output\": " + RA551Output.toString() +", " +  super.toString() + "}";
	}

}

