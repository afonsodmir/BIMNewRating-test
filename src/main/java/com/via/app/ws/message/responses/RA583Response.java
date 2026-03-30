package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA583Request;


public class RA583Response extends Response  {



    RA583Output RA583Output;

	RA583Request RA583Request;
	 
	 
    public RA583Request getRA583Request() {
        return RA583Request;
    }

    public void setRA583Request(RA583Request RA583Request) {
        this.RA583Request = RA583Request;
    }

    public RA583Output getRA583Output() {
        return RA583Output;
    }

    public void setRA583Output(RA583Output RA583Output) {
        this.RA583Output = RA583Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra583Request\": " + RA583Request.toString()
			+ ", \"ra583Output\": " + RA583Output.toString() +", " +  super.toString() + "}";
	}

}

