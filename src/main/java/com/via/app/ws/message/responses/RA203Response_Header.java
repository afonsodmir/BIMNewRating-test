package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA203RequestHeader;


public class RA203Response_Header extends Response  {



    RA203Output RA203Output;

	RA203RequestHeader RA203RequestHeader;
	 
	 
    public RA203RequestHeader getRA203RequestHeader() {
        return RA203RequestHeader;
    }

    public void setRA203RequestHeader(RA203RequestHeader RA203RequestHeader) {
        this.RA203RequestHeader = RA203RequestHeader;
    }

    public RA203Output getRA203Output() {
        return RA203Output;
    }

    public void setRA203Output(RA203Output RA203Output) {
        this.RA203Output = RA203Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra203RequestHeader\": " + RA203RequestHeader.toString()
				+ ", \"ra203Output\": " + RA203Output.toString() +", " +  super.toString() + "}";
	}

}

