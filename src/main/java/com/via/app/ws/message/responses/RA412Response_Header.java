package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA412RequestHeader;


public class RA412Response_Header extends Response  {



    RA412Output RA412Output;

	RA412RequestHeader RA412RequestHeader;
	 
	 
    public RA412RequestHeader getRA412RequestHeader() {
        return RA412RequestHeader;
    }

    public void setRA412RequestHeader(RA412RequestHeader RA412RequestHeader) {
        this.RA412RequestHeader = RA412RequestHeader;
    }

    public RA412Output getRA412Output() {
        return RA412Output;
    }

    public void setRA412Output(RA412Output RA412Output) {
        this.RA412Output = RA412Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra412RequestHeader\": " + RA412RequestHeader.toString()
				+ ", \"ra412Output\": " + RA412Output.toString() +", " +  super.toString() + "}";
	}

}

