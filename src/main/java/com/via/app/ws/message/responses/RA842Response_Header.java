package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA842RequestHeader;


public class RA842Response_Header extends Response  {



    RA842Output RA842Output;

	RA842RequestHeader RA842RequestHeader;
	 
	 
    public RA842RequestHeader getRA842RequestHeader() {
        return RA842RequestHeader;
    }

    public void setRA842RequestHeader(RA842RequestHeader RA842RequestHeader) {
        this.RA842RequestHeader = RA842RequestHeader;
    }

    public RA842Output getRA842Output() {
        return RA842Output;
    }

    public void setRA842Output(RA842Output RA842Output) {
        this.RA842Output = RA842Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra842RequestHeader\": " + RA842RequestHeader.toString()
				+ ", \"ra842Output\": " + RA842Output.toString() +", " +  super.toString() + "}";
	}

}

