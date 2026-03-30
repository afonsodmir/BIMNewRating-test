package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA164Request;


public class RA164Response extends Response  {



    RA164Output RA164Output;

	RA164Request RA164Request;
	 
	 
    public RA164Request getRA164Request() {
        return RA164Request;
    }

    public void setRA164Request(RA164Request RA164Request) {
        this.RA164Request = RA164Request;
    }

    public RA164Output getRA164Output() {
        return RA164Output;
    }

    public void setRA164Output(RA164Output RA164Output) {
        this.RA164Output = RA164Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra164Request\": " + RA164Request.toString()
			+ ", \"ra164Output\": " + RA164Output.toString() +", " +  super.toString() + "}";
	}

}

