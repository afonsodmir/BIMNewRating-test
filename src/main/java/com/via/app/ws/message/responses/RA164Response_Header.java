package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA164RequestHeader;


public class RA164Response_Header extends Response  {



    RA164Output RA164Output;

	RA164RequestHeader RA164RequestHeader;
	 
	 
    public RA164RequestHeader getRA164RequestHeader() {
        return RA164RequestHeader;
    }

    public void setRA164RequestHeader(RA164RequestHeader RA164RequestHeader) {
        this.RA164RequestHeader = RA164RequestHeader;
    }

    public RA164Output getRA164Output() {
        return RA164Output;
    }

    public void setRA164Output(RA164Output RA164Output) {
        this.RA164Output = RA164Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra164RequestHeader\": " + RA164RequestHeader.toString()
				+ ", \"ra164Output\": " + RA164Output.toString() +", " +  super.toString() + "}";
	}

}

