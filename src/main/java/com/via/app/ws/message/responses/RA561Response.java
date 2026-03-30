package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA561Request;


public class RA561Response extends Response  {



    RA561Output RA561Output;

	RA561Request RA561Request;
	 
	 
    public RA561Request getRA561Request() {
        return RA561Request;
    }

    public void setRA561Request(RA561Request RA561Request) {
        this.RA561Request = RA561Request;
    }

    public RA561Output getRA561Output() {
        return RA561Output;
    }

    public void setRA561Output(RA561Output RA561Output) {
        this.RA561Output = RA561Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra561Request\": " + RA561Request.toString()
			+ ", \"ra561Output\": " + RA561Output.toString() +", " +  super.toString() + "}";
	}

}

