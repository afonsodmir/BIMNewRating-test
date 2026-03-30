package com.via.app.ws.message.responses;


import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA201Request;


public class RA201Response extends Response  {



    RA201Output RA201Output;

	RA201Request RA201Request;
	 
	 
    public RA201Request getRA201Request() {
        return RA201Request;
    }

    public void setRA201Request(RA201Request RA201Request) {
        this.RA201Request = RA201Request;
    }

    public RA201Output getRA201Output() {
        return RA201Output;
    }

    public void setRA201Output(RA201Output RA201Output) {
        this.RA201Output = RA201Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra201Request\": " + RA201Request.toString()
			+ ", \"ra201Output\": " + RA201Output.toString() +", " +  super.toString() + "}";
	}

}