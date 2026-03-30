package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA582Request;


public class RA582Response extends Response  {



    RA582Output RA582Output;

	RA582Request RA582Request;
	 
	 
    public RA582Request getRA582Request() {
        return RA582Request;
    }

    public void setRA582Request(RA582Request RA582Request) {
        this.RA582Request = RA582Request;
    }

    public RA582Output getRA582Output() {
        return RA582Output;
    }

    public void setRA582Output(RA582Output RA582Output) {
        this.RA582Output = RA582Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra582Request\": " + RA582Request.toString()
			+ ", \"ra582Output\": " + RA582Output.toString() +", " +  super.toString() + "}";
	}

}

