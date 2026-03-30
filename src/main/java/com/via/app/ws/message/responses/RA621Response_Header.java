package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA621RequestHeader;


public class RA621Response_Header extends Response  {



    RA621Output RA621Output;

	RA621RequestHeader RA621RequestHeader;
	 
	 
    public RA621RequestHeader getRA621RequestHeader() {
        return RA621RequestHeader;
    }

    public void setRA621RequestHeader(RA621RequestHeader RA621RequestHeader) {
        this.RA621RequestHeader = RA621RequestHeader;
    }

    public RA621Output getRA621Output() {
        return RA621Output;
    }

    public void setRA621Output(RA621Output RA621Output) {
        this.RA621Output = RA621Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra621RequestHeader\": " + RA621RequestHeader.toString()
				+ ", \"ra621Output\": " + RA621Output.toString() +", " +  super.toString() + "}";
	}

}

