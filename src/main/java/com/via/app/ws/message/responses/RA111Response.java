package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA111Request;


public class RA111Response extends Response  {



    RA111Output RA111Output;

	RA111Request RA111Request;
	 
	 
    public RA111Request getRA111Request() {
        return RA111Request;
    }

    public void setRA111Request(RA111Request RA111Request) {
        this.RA111Request = RA111Request;
    }

    public RA111Output getRA111Output() {
        return RA111Output;
    }

    public void setRA111Output(RA111Output RA111Output) {
        this.RA111Output = RA111Output;
    }

  

  @Override
	public String toString() {
			return "{\"ra111Request\": " + RA111Request.toString()
			+ ", \"ra111Output\": " + RA111Output.toString() +", " +  super.toString() + "}";
	}

}

