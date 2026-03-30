package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA119RequestHeader;


public class RA119Response extends Response{


    List<RA119Occurs> RA119ListOccurs;
	RA119Output RA119Output;

	RA119RequestHeader RA119RequestHeader;
	 
	 
    public RA119RequestHeader getRA119RequestHeader() {
        return RA119RequestHeader;
    }

    public void setRA119RequestHeader(RA119RequestHeader RA119RequestHeader) {
        this.RA119RequestHeader = RA119RequestHeader;
    }

    public RA119Output getRA119Output() {
        return RA119Output;
    }

    public void setRA119Output(RA119Output RA119Output) {
        this.RA119Output = RA119Output;
    }

	
    
	public List<RA119Occurs> getRA119ListOccurs() {
        return RA119ListOccurs;
    }

    public void setRA119ListOccurs(List<RA119Occurs> RA119ListOccurs) {
        this.RA119ListOccurs = RA119ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra119RequestHeader\": " + RA119RequestHeader.toString()
				+ ", \"ra119Output\": " + RA119Output.toString()
				+ ", \"ra119ListOccurs\": " + RA119ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

