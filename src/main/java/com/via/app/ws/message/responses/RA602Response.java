package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA602Request;


public class RA602Response extends Response  {



    RA602Output RA602Output;

	RA602Request RA602Request;
	 
	 
    public RA602Request getRA602Request() {
        return RA602Request;
    }

    public void setRA602Request(RA602Request RA602Request) {
        this.RA602Request = RA602Request;
    }

    public RA602Output getRA602Output() {
        return RA602Output;
    }

    public void setRA602Output(RA602Output RA602Output) {
        this.RA602Output = RA602Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra602Request\": " + RA602Request.toString()
			+ ", \"ra602Output\": " + RA602Output.toString() +", " +  super.toString() + "}";
	}

}

