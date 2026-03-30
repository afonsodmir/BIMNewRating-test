package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA901Request;


public class RA901Response extends Response  {



    RA901Output RA901Output;

	RA901Request RA901Request;
	 
	 
    public RA901Request getRA901Request() {
        return RA901Request;
    }

    public void setRA901Request(RA901Request RA901Request) {
        this.RA901Request = RA901Request;
    }

    public RA901Output getRA901Output() {
        return RA901Output;
    }

    public void setRA901Output(RA901Output RA901Output) {
        this.RA901Output = RA901Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra901Request\": " + RA901Request.toString()
			+ ", \"ra901Output\": " + RA901Output.toString() +", " +  super.toString() + "}";
	}

}

