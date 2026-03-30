package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA501Request;


public class RA501Response extends Response  {



    RA501Output RA501Output;

	RA501Request RA501Request;
	 
	 
    public RA501Request getRA501Request() {
        return RA501Request;
    }

    public void setRA501Request(RA501Request RA501Request) {
        this.RA501Request = RA501Request;
    }

    public RA501Output getRA501Output() {
        return RA501Output;
    }

    public void setRA501Output(RA501Output RA501Output) {
        this.RA501Output = RA501Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra501Request\": " + RA501Request.toString()
			+ ", \"ra501Output\": " + RA501Output.toString() +", " +  super.toString() + "}";
	}

}

