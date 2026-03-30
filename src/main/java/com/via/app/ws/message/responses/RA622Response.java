package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA622Request;


public class RA622Response extends Response  {



    RA622Output RA622Output;

	RA622Request RA622Request;
	 
	 
    public RA622Request getRA622Request() {
        return RA622Request;
    }

    public void setRA622Request(RA622Request RA622Request) {
        this.RA622Request = RA622Request;
    }

    public RA622Output getRA622Output() {
        return RA622Output;
    }

    public void setRA622Output(RA622Output RA622Output) {
        this.RA622Output = RA622Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra622Request\": " + RA622Request.toString()
			+ ", \"ra622Output\": " + RA622Output.toString() +", " +  super.toString() + "}";
	}

}

