package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA208Request;


public class RA208Response extends Response  {



    RA208Output RA208Output;

	RA208Request RA208Request;
	 
	 
    public RA208Request getRA208Request() {
        return RA208Request;
    }

    public void setRA208Request(RA208Request RA208Request) {
        this.RA208Request = RA208Request;
    }

    public RA208Output getRA208Output() {
        return RA208Output;
    }

    public void setRA208Output(RA208Output RA208Output) {
        this.RA208Output = RA208Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra208Request\": " + RA208Request.toString()
			+ ", \"ra208Output\": " + RA208Output.toString() +", " +  super.toString() + "}";
	}

}

