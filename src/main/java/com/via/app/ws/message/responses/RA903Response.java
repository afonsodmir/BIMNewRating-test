package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA903Request;


public class RA903Response extends Response  {



    RA903Output RA903Output;

	RA903Request RA903Request;
	 
	 
    public RA903Request getRA903Request() {
        return RA903Request;
    }

    public void setRA903Request(RA903Request RA903Request) {
        this.RA903Request = RA903Request;
    }

    public RA903Output getRA903Output() {
        return RA903Output;
    }

    public void setRA903Output(RA903Output RA903Output) {
        this.RA903Output = RA903Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra903Request\": " + RA903Request.toString()
			+ ", \"ra903Output\": " + RA903Output.toString() +", " +  super.toString() + "}";
	}

}

