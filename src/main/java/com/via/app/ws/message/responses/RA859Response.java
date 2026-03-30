package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA859RequestHeader;


public class RA859Response extends Response{


    List<RA859Occurs> RA859ListOccurs;
	RA859Output RA859Output;

	RA859RequestHeader RA859RequestHeader;
	 
	 
    public RA859RequestHeader getRA859RequestHeader() {
        return RA859RequestHeader;
    }

    public void setRA859RequestHeader(RA859RequestHeader RA859RequestHeader) {
        this.RA859RequestHeader = RA859RequestHeader;
    }

    public RA859Output getRA859Output() {
        return RA859Output;
    }

    public void setRA859Output(RA859Output RA859Output) {
        this.RA859Output = RA859Output;
    }

	
    
	public List<RA859Occurs> getRA859ListOccurs() {
        return RA859ListOccurs;
    }

    public void setRA859ListOccurs(List<RA859Occurs> RA859ListOccurs) {
        this.RA859ListOccurs = RA859ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra859RequestHeader\": " + RA859RequestHeader.toString()
				+ ", \"ra859Output\": " + RA859Output.toString()
				+ ", \"ra859ListOccurs\": " + RA859ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

