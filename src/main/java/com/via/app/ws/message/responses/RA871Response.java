package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA871Request;


public class RA871Response extends Response  {



    RA871Output RA871Output;

	RA871Request RA871Request;
	 
	 
    public RA871Request getRA871Request() {
        return RA871Request;
    }

    public void setRA871Request(RA871Request RA871Request) {
        this.RA871Request = RA871Request;
    }

    public RA871Output getRA871Output() {
        return RA871Output;
    }

    public void setRA871Output(RA871Output RA871Output) {
        this.RA871Output = RA871Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra871Request\": " + RA871Request.toString()
			+ ", \"ra871Output\": " + RA871Output.toString() +", " +  super.toString() + "}";
	}

}

