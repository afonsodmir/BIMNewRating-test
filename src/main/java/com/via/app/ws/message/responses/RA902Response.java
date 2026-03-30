package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA902Request;


public class RA902Response extends Response  {



    RA902Output RA902Output;

	RA902Request RA902Request;
	 
	 
    public RA902Request getRA902Request() {
        return RA902Request;
    }

    public void setRA902Request(RA902Request RA902Request) {
        this.RA902Request = RA902Request;
    }

    public RA902Output getRA902Output() {
        return RA902Output;
    }

    public void setRA902Output(RA902Output RA902Output) {
        this.RA902Output = RA902Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra902Request\": " + RA902Request.toString()
			+ ", \"ra902Output\": " + RA902Output.toString() +", " +  super.toString() + "}";
	}

}

