package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA163Request;


public class RA163Response extends Response  {



    RA163Output RA163Output;

	RA163Request RA163Request;
	 
	 
    public RA163Request getRA163Request() {
        return RA163Request;
    }

    public void setRA163Request(RA163Request RA163Request) {
        this.RA163Request = RA163Request;
    }

    public RA163Output getRA163Output() {
        return RA163Output;
    }

    public void setRA163Output(RA163Output RA163Output) {
        this.RA163Output = RA163Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra163Request\": " + RA163Request.toString()
			+ ", \"ra163Output\": " + RA163Output.toString() +", " +  super.toString() + "}";
	}

}

