package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA624Request;


public class RA624Response extends Response  {



    RA624Output RA624Output;

	RA624Request RA624Request;
	 
	 
    public RA624Request getRA624Request() {
        return RA624Request;
    }

    public void setRA624Request(RA624Request RA624Request) {
        this.RA624Request = RA624Request;
    }

    public RA624Output getRA624Output() {
        return RA624Output;
    }

    public void setRA624Output(RA624Output RA624Output) {
        this.RA624Output = RA624Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra624Request\": " + RA624Request.toString()
			+ ", \"ra624Output\": " + RA624Output.toString() +", " +  super.toString() + "}";
	}

}

