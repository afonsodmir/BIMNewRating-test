package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA160RequestHeader;


public class RA160Response_Header extends Response  {



    RA160Output RA160Output;

	RA160RequestHeader RA160RequestHeader;
	 
	 
    public RA160RequestHeader getRA160RequestHeader() {
        return RA160RequestHeader;
    }

    public void setRA160RequestHeader(RA160RequestHeader RA160RequestHeader) {
        this.RA160RequestHeader = RA160RequestHeader;
    }

    public RA160Output getRA160Output() {
        return RA160Output;
    }

    public void setRA160Output(RA160Output RA160Output) {
        this.RA160Output = RA160Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra160RequestHeader\": " + RA160RequestHeader.toString()
				+ ", \"ra160Output\": " + RA160Output.toString() +", " +  super.toString() + "}";
	}

}

