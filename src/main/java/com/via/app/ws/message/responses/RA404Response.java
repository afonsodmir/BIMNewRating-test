package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA404Request;


public class RA404Response extends Response  {



    RA404Output RA404Output;

	RA404Request RA404Request;
	 
	 
    public RA404Request getRA404Request() {
        return RA404Request;
    }

    public void setRA404Request(RA404Request RA404Request) {
        this.RA404Request = RA404Request;
    }

    public RA404Output getRA404Output() {
        return RA404Output;
    }

    public void setRA404Output(RA404Output RA404Output) {
        this.RA404Output = RA404Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra404Request\": " + RA404Request.toString()
			+ ", \"ra404Output\": " + RA404Output.toString() +", " +  super.toString() + "}";
	}

}

