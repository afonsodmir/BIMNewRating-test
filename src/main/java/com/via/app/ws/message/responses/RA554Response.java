package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA554Request;


public class RA554Response extends Response  {



    RA554Output RA554Output;

	RA554Request RA554Request;
	 
	 
    public RA554Request getRA554Request() {
        return RA554Request;
    }

    public void setRA554Request(RA554Request RA554Request) {
        this.RA554Request = RA554Request;
    }

    public RA554Output getRA554Output() {
        return RA554Output;
    }

    public void setRA554Output(RA554Output RA554Output) {
        this.RA554Output = RA554Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra554Request\": " + RA554Request.toString()
			+ ", \"ra554Output\": " + RA554Output.toString() +", " +  super.toString() + "}";
	}

}

