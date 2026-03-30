package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA623Request;


public class RA623Response extends Response  {



    RA623Output RA623Output;

	RA623Request RA623Request;
	 
	 
    public RA623Request getRA623Request() {
        return RA623Request;
    }

    public void setRA623Request(RA623Request RA623Request) {
        this.RA623Request = RA623Request;
    }

    public RA623Output getRA623Output() {
        return RA623Output;
    }

    public void setRA623Output(RA623Output RA623Output) {
        this.RA623Output = RA623Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra623Request\": " + RA623Request.toString()
			+ ", \"ra623Output\": " + RA623Output.toString() +", " +  super.toString() + "}";
	}

}

