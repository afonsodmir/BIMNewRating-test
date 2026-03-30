package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA621Request;


public class RA621Response extends Response  {



    RA621Output RA621Output;

	RA621Request RA621Request;
	 
	 
    public RA621Request getRA621Request() {
        return RA621Request;
    }

    public void setRA621Request(RA621Request RA621Request) {
        this.RA621Request = RA621Request;
    }

    public RA621Output getRA621Output() {
        return RA621Output;
    }

    public void setRA621Output(RA621Output RA621Output) {
        this.RA621Output = RA621Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra621Request\": " + RA621Request.toString()
			+ ", \"ra621Output\": " + RA621Output.toString() +", " +  super.toString() + "}";
	}

}

