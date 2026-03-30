package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA584Request;


public class RA584Response extends Response  {



    RA584Output RA584Output;

	RA584Request RA584Request;
	 
	 
    public RA584Request getRA584Request() {
        return RA584Request;
    }

    public void setRA584Request(RA584Request RA584Request) {
        this.RA584Request = RA584Request;
    }

    public RA584Output getRA584Output() {
        return RA584Output;
    }

    public void setRA584Output(RA584Output RA584Output) {
        this.RA584Output = RA584Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra584Request\": " + RA584Request.toString()
			+ ", \"ra584Output\": " + RA584Output.toString() +", " +  super.toString() + "}";
	}

}

