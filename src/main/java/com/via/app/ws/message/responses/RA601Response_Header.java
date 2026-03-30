package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA601RequestHeader;


public class RA601Response_Header extends Response  {



    RA601Output RA601Output;

	RA601RequestHeader RA601RequestHeader;
	 
	 
    public RA601RequestHeader getRA601RequestHeader() {
        return RA601RequestHeader;
    }

    public void setRA601RequestHeader(RA601RequestHeader RA601RequestHeader) {
        this.RA601RequestHeader = RA601RequestHeader;
    }

    public RA601Output getRA601Output() {
        return RA601Output;
    }

    public void setRA601Output(RA601Output RA601Output) {
        this.RA601Output = RA601Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra601RequestHeader\": " + RA601RequestHeader.toString()
				+ ", \"ra601Output\": " + RA601Output.toString() +", " +  super.toString() + "}";
	}

}

