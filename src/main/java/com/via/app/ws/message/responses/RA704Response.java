package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA704Request;


public class RA704Response extends Response  {



    RA704Output RA704Output;

	RA704Request RA704Request;
	 
	 
    public RA704Request getRA704Request() {
        return RA704Request;
    }

    public void setRA704Request(RA704Request RA704Request) {
        this.RA704Request = RA704Request;
    }

    public RA704Output getRA704Output() {
        return RA704Output;
    }

    public void setRA704Output(RA704Output RA704Output) {
        this.RA704Output = RA704Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra704Request\": " + RA704Request.toString()
			+ ", \"ra704Output\": " + RA704Output.toString() +", " +  super.toString() + "}";
	}

}

