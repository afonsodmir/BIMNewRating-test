package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA842Request;


public class RA842Response extends Response  {



    RA842Output RA842Output;

	RA842Request RA842Request;
	 
	 
    public RA842Request getRA842Request() {
        return RA842Request;
    }

    public void setRA842Request(RA842Request RA842Request) {
        this.RA842Request = RA842Request;
    }

    public RA842Output getRA842Output() {
        return RA842Output;
    }

    public void setRA842Output(RA842Output RA842Output) {
        this.RA842Output = RA842Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra842Request\": " + RA842Request.toString()
			+ ", \"ra842Output\": " + RA842Output.toString() +", " +  super.toString() + "}";
	}

}

