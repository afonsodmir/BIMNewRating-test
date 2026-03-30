package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA706RequestHeader;


public class RA706Response_Header extends Response  {



    RA706Output RA706Output;

	RA706RequestHeader RA706RequestHeader;
	 
	 
    public RA706RequestHeader getRA706RequestHeader() {
        return RA706RequestHeader;
    }

    public void setRA706RequestHeader(RA706RequestHeader RA706RequestHeader) {
        this.RA706RequestHeader = RA706RequestHeader;
    }

    public RA706Output getRA706Output() {
        return RA706Output;
    }

    public void setRA706Output(RA706Output RA706Output) {
        this.RA706Output = RA706Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra706RequestHeader\": " + RA706RequestHeader.toString()
				+ ", \"ra706Output\": " + RA706Output.toString() +", " +  super.toString() + "}";
	}

}

