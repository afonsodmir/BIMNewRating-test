package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA206Request;


public class RA206Response extends Response  {



    RA206Output RA206Output;

	RA206Request RA206Request;
	 
	 
    public RA206Request getRA206Request() {
        return RA206Request;
    }

    public void setRA206Request(RA206Request RA206Request) {
        this.RA206Request = RA206Request;
    }

    public RA206Output getRA206Output() {
        return RA206Output;
    }

    public void setRA206Output(RA206Output RA206Output) {
        this.RA206Output = RA206Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra206Request\": " + RA206Request.toString()
			+ ", \"ra206Output\": " + RA206Output.toString() +", " +  super.toString() + "}";
	}

}

