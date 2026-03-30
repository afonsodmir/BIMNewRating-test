package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA604Request;


public class RA604Response extends Response  {



    RA604Output RA604Output;

	RA604Request RA604Request;
	 
	 
    public RA604Request getRA604Request() {
        return RA604Request;
    }

    public void setRA604Request(RA604Request RA604Request) {
        this.RA604Request = RA604Request;
    }

    public RA604Output getRA604Output() {
        return RA604Output;
    }

    public void setRA604Output(RA604Output RA604Output) {
        this.RA604Output = RA604Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra604Request\": " + RA604Request.toString()
			+ ", \"ra604Output\": " + RA604Output.toString() +", " +  super.toString() + "}";
	}

}

