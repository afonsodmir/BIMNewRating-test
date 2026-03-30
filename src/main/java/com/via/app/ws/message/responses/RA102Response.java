package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA102Request;


public class RA102Response extends Response  {



    RA102Output RA102Output;

	RA102Request RA102Request;
	 
	 
    public RA102Request getRA102Request() {
        return RA102Request;
    }

    public void setRA102Request(RA102Request RA102Request) {
        this.RA102Request = RA102Request;
    }

    public RA102Output getRA102Output() {
        return RA102Output;
    }

    public void setRA102Output(RA102Output RA102Output) {
        this.RA102Output = RA102Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra102Request\": " + RA102Request.toString()
			+ ", \"ra102Output\": " + RA102Output.toString() +", " +  super.toString() + "}";
	}

}

