package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA873Request;


public class RA873Response extends Response  {



    RA873Output RA873Output;

	RA873Request RA873Request;
	 
	 
    public RA873Request getRA873Request() {
        return RA873Request;
    }

    public void setRA873Request(RA873Request RA873Request) {
        this.RA873Request = RA873Request;
    }

    public RA873Output getRA873Output() {
        return RA873Output;
    }

    public void setRA873Output(RA873Output RA873Output) {
        this.RA873Output = RA873Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra873Request\": " + RA873Request.toString()
			+ ", \"ra873Output\": " + RA873Output.toString() +", " +  super.toString() + "}";
	}

}

