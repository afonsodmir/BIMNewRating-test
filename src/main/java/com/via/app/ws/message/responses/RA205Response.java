package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA205Request;


public class RA205Response extends Response  {



    RA205Output RA205Output;

	RA205Request RA205Request;
	 
	 
    public RA205Request getRA205Request() {
        return RA205Request;
    }

    public void setRA205Request(RA205Request RA205Request) {
        this.RA205Request = RA205Request;
    }

    public RA205Output getRA205Output() {
        return RA205Output;
    }

    public void setRA205Output(RA205Output RA205Output) {
        this.RA205Output = RA205Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra205Request\": " + RA205Request.toString()
			+ ", \"ra205Output\": " + RA205Output.toString() +", " +  super.toString() + "}";
	}

}

