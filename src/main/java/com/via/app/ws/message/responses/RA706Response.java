package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA706Request;


public class RA706Response extends Response  {



    RA706Output RA706Output;

	RA706Request RA706Request;
	 
	 
    public RA706Request getRA706Request() {
        return RA706Request;
    }

    public void setRA706Request(RA706Request RA706Request) {
        this.RA706Request = RA706Request;
    }

    public RA706Output getRA706Output() {
        return RA706Output;
    }

    public void setRA706Output(RA706Output RA706Output) {
        this.RA706Output = RA706Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra706Request\": " + RA706Request.toString()
			+ ", \"ra706Output\": " + RA706Output.toString() +", " +  super.toString() + "}";
	}

}

