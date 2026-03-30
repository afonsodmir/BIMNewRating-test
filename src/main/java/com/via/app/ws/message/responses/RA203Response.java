package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA203Request;


public class RA203Response extends Response  {



    RA203Output RA203Output;

	RA203Request RA203Request;
	 
	 
    public RA203Request getRA203Request() {
        return RA203Request;
    }

    public void setRA203Request(RA203Request RA203Request) {
        this.RA203Request = RA203Request;
    }

    public RA203Output getRA203Output() {
        return RA203Output;
    }

    public void setRA203Output(RA203Output RA203Output) {
        this.RA203Output = RA203Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra203Request\": " + RA203Request.toString()
			+ ", \"ra203Output\": " + RA203Output.toString() +", " +  super.toString() + "}";
	}

}

