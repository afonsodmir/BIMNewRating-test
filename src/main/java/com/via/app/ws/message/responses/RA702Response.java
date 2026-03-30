package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA702Request;


public class RA702Response extends Response  {



    RA702Output RA702Output;

	RA702Request RA702Request;
	 
	 
    public RA702Request getRA702Request() {
        return RA702Request;
    }

    public void setRA702Request(RA702Request RA702Request) {
        this.RA702Request = RA702Request;
    }

    public RA702Output getRA702Output() {
        return RA702Output;
    }

    public void setRA702Output(RA702Output RA702Output) {
        this.RA702Output = RA702Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra702Request\": " + RA702Request.toString()
			+ ", \"ra702Output\": " + RA702Output.toString() +", " +  super.toString() + "}";
	}

}

