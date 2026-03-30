package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA903RequestHeader;


public class RA903Response_Header extends Response  {



    RA903Output RA903Output;

	RA903RequestHeader RA903RequestHeader;
	 
	 
    public RA903RequestHeader getRA903RequestHeader() {
        return RA903RequestHeader;
    }

    public void setRA903RequestHeader(RA903RequestHeader RA903RequestHeader) {
        this.RA903RequestHeader = RA903RequestHeader;
    }

    public RA903Output getRA903Output() {
        return RA903Output;
    }

    public void setRA903Output(RA903Output RA903Output) {
        this.RA903Output = RA903Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra903RequestHeader\": " + RA903RequestHeader.toString()
				+ ", \"ra903Output\": " + RA903Output.toString() +", " +  super.toString() + "}";
	}

}

