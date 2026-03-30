package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA601Request;


public class RA601Response extends Response  {



    RA601Output RA601Output;

	RA601Request RA601Request;
	 
	 
    public RA601Request getRA601Request() {
        return RA601Request;
    }

    public void setRA601Request(RA601Request RA601Request) {
        this.RA601Request = RA601Request;
    }

    public RA601Output getRA601Output() {
        return RA601Output;
    }

    public void setRA601Output(RA601Output RA601Output) {
        this.RA601Output = RA601Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra601Request\": " + RA601Request.toString()
			+ ", \"ra601Output\": " + RA601Output.toString() +", " +  super.toString() + "}";
	}

}

