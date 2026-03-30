package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA584RequestHeader;


public class RA584Response_Header extends Response  {



    RA584Output RA584Output;

	RA584RequestHeader RA584RequestHeader;
	 
	 
    public RA584RequestHeader getRA584RequestHeader() {
        return RA584RequestHeader;
    }

    public void setRA584RequestHeader(RA584RequestHeader RA584RequestHeader) {
        this.RA584RequestHeader = RA584RequestHeader;
    }

    public RA584Output getRA584Output() {
        return RA584Output;
    }

    public void setRA584Output(RA584Output RA584Output) {
        this.RA584Output = RA584Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra584RequestHeader\": " + RA584RequestHeader.toString()
				+ ", \"ra584Output\": " + RA584Output.toString() +", " +  super.toString() + "}";
	}

}

