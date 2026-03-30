package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA160Request;


public class RA160Response extends Response  {



    RA160Output RA160Output;

	RA160Request RA160Request;
	 
	 
    public RA160Request getRA160Request() {
        return RA160Request;
    }

    public void setRA160Request(RA160Request RA160Request) {
        this.RA160Request = RA160Request;
    }

    public RA160Output getRA160Output() {
        return RA160Output;
    }

    public void setRA160Output(RA160Output RA160Output) {
        this.RA160Output = RA160Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra160Request\": " + RA160Request.toString()
			+ ", \"ra160Output\": " + RA160Output.toString() +", " +  super.toString() + "}";
	}

}

