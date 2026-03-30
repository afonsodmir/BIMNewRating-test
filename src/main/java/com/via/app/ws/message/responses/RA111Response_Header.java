package com.via.app.ws.message.responses;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA111RequestHeader;


public class RA111Response_Header extends Response  {



    RA111Output RA111Output;

	RA111RequestHeader RA111RequestHeader;
	 
	 
    public RA111RequestHeader getRA111RequestHeader() {
        return RA111RequestHeader;
    }

    public void setRA111RequestHeader(RA111RequestHeader RA111RequestHeader) {
        this.RA111RequestHeader = RA111RequestHeader;
    }

    public RA111Output getRA111Output() {
        return RA111Output;
    }

    public void setRA111Output(RA111Output RA111Output) {
        this.RA111Output = RA111Output;
    }

  

  @Override
	public String toString() {
		return "{\"ra111RequestHeader\": " + RA111RequestHeader.toString()
				+ ", \"ra111Output\": " + RA111Output.toString() +", " +  super.toString() + "}";
	}

}

