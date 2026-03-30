package com.via.app.ws.message.responses;


import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA103Request;


public class RA103Response extends Response  {



    RA103Output RA103Output;

	RA103Request RA103Request;
	 
	 
    public RA103Request getRA103Request() {
        return RA103Request;
    }

    public void setRA103Request(RA103Request RA103Request) {
        this.RA103Request = RA103Request;
    }

    public RA103Output getRA103Output() {
        return RA103Output;
    }

    public void setRA103Output(RA103Output RA103Output) {
        this.RA103Output = RA103Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra103Request\": " + RA103Request.toString()
			+ ", \"ra103Output\": " + RA103Output.toString() +", " +  super.toString() + "}";
	}

}

