package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA408RequestHeader;


public class RA408Response_Header extends Response  {



    RA408Output RA408Output;

	RA408RequestHeader RA408RequestHeader;
	 
	 
    public RA408RequestHeader getRA408RequestHeader() {
        return RA408RequestHeader;
    }

    public void setRA408RequestHeader(RA408RequestHeader RA408RequestHeader) {
        this.RA408RequestHeader = RA408RequestHeader;
    }

    public RA408Output getRA408Output() {
        return RA408Output;
    }

    public void setRA408Output(RA408Output RA408Output) {
        this.RA408Output = RA408Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra408RequestHeader\": " + RA408RequestHeader.toString()
				+ ", \"ra408Output\": " + RA408Output.toString() +", " +  super.toString() + "}";
	}

}

