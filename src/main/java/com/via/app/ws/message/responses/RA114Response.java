package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA114Request;


public class RA114Response extends Response  {



    RA114Output RA114Output;

	RA114Request RA114Request;
	 
	 
    public RA114Request getRA114Request() {
        return RA114Request;
    }

    public void setRA114Request(RA114Request RA114Request) {
        this.RA114Request = RA114Request;
    }

    public RA114Output getRA114Output() {
        return RA114Output;
    }

    public void setRA114Output(RA114Output RA114Output) {
        this.RA114Output = RA114Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra114Request\": " + RA114Request.toString()
			+ ", \"ra114Output\": " + RA114Output.toString() +", " +  super.toString() + "}";
	}

}

