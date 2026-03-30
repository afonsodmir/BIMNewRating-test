package com.via.app.ws.message.responses;


import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA833Request;


public class RA833Response extends Response  {



    RA833Output RA833Output;

	RA833Request RA833Request;
	 
	 
    public RA833Request getRA833Request() {
        return RA833Request;
    }

    public void setRA833Request(RA833Request RA833Request) {
        this.RA833Request = RA833Request;
    }

    public RA833Output getRA833Output() {
        return RA833Output;
    }

    public void setRA833Output(RA833Output RA833Output) {
        this.RA833Output = RA833Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra833Request\": " + RA833Request.toString()
			+ ", \"ra833Output\": " + RA833Output.toString() +", " +  super.toString() + "}";
	}

}

