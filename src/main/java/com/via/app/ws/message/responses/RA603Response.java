package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA603Request;


public class RA603Response extends Response  {



    RA603Output RA603Output;

	RA603Request RA603Request;
	 
	 
    public RA603Request getRA603Request() {
        return RA603Request;
    }

    public void setRA603Request(RA603Request RA603Request) {
        this.RA603Request = RA603Request;
    }

    public RA603Output getRA603Output() {
        return RA603Output;
    }

    public void setRA603Output(RA603Output RA603Output) {
        this.RA603Output = RA603Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra603Request\": " + RA603Request.toString()
			+ ", \"ra603Output\": " + RA603Output.toString() +", " +  super.toString() + "}";
	}

}

