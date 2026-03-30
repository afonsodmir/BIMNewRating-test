package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA701Request;


public class RA701Response extends Response  {



    RA701Output RA701Output;

	RA701Request RA701Request;
	 
	 
    public RA701Request getRA701Request() {
        return RA701Request;
    }

    public void setRA701Request(RA701Request RA701Request) {
        this.RA701Request = RA701Request;
    }

    public RA701Output getRA701Output() {
        return RA701Output;
    }

    public void setRA701Output(RA701Output RA701Output) {
        this.RA701Output = RA701Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra701Request\": " + RA701Request.toString()
			+ ", \"ra701Output\": " + RA701Output.toString() +", " +  super.toString() + "}";
	}

}

