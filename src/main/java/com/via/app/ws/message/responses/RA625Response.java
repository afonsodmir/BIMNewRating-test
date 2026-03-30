package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA625Request;


public class RA625Response extends Response  {



    RA625Output RA625Output;

	RA625Request RA625Request;
	 
	 
    public RA625Request getRA625Request() {
        return RA625Request;
    }

    public void setRA625Request(RA625Request RA625Request) {
        this.RA625Request = RA625Request;
    }

    public RA625Output getRA625Output() {
        return RA625Output;
    }

    public void setRA625Output(RA625Output RA625Output) {
        this.RA625Output = RA625Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra625Request\": " + RA625Request.toString()
			+ ", \"ra625Output\": " + RA625Output.toString() +", " +  super.toString() + "}";
	}

}

