package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA561RequestHeader;


public class RA561Response_Header extends Response  {



    RA561Output RA561Output;

	RA561RequestHeader RA561RequestHeader;
	 
	 
    public RA561RequestHeader getRA561RequestHeader() {
        return RA561RequestHeader;
    }

    public void setRA561RequestHeader(RA561RequestHeader RA561RequestHeader) {
        this.RA561RequestHeader = RA561RequestHeader;
    }

    public RA561Output getRA561Output() {
        return RA561Output;
    }

    public void setRA561Output(RA561Output RA561Output) {
        this.RA561Output = RA561Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra561RequestHeader\": " + RA561RequestHeader.toString()
				+ ", \"ra561Output\": " + RA561Output.toString() +", " +  super.toString() + "}";
	}

}

