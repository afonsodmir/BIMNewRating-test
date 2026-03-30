package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA205RequestHeader;


public class RA205Response_Header extends Response  {



    RA205Output RA205Output;

	RA205RequestHeader RA205RequestHeader;
	 
	 
    public RA205RequestHeader getRA205RequestHeader() {
        return RA205RequestHeader;
    }

    public void setRA205RequestHeader(RA205RequestHeader RA205RequestHeader) {
        this.RA205RequestHeader = RA205RequestHeader;
    }

    public RA205Output getRA205Output() {
        return RA205Output;
    }

    public void setRA205Output(RA205Output RA205Output) {
        this.RA205Output = RA205Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra205RequestHeader\": " + RA205RequestHeader.toString()
				+ ", \"ra205Output\": " + RA205Output.toString() +", " +  super.toString() + "}";
	}

}

