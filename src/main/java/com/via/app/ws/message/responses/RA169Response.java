package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA169RequestHeader;


public class RA169Response extends Response{


    List<RA169Occurs> RA169ListOccurs;
	RA169Output RA169Output;

	RA169RequestHeader RA169RequestHeader;
	 
	 
    public RA169RequestHeader getRA169RequestHeader() {
        return RA169RequestHeader;
    }

    public void setRA169RequestHeader(RA169RequestHeader RA169RequestHeader) {
        this.RA169RequestHeader = RA169RequestHeader;
    }

    public RA169Output getRA169Output() {
        return RA169Output;
    }

    public void setRA169Output(RA169Output RA169Output) {
        this.RA169Output = RA169Output;
    }

	
    
	public List<RA169Occurs> getRA169ListOccurs() {
        return RA169ListOccurs;
    }

    public void setRA169ListOccurs(List<RA169Occurs> RA169ListOccurs) {
        this.RA169ListOccurs = RA169ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra169RequestHeader\": " + RA169RequestHeader.toString()
				+ ", \"ra169Output\": " + RA169Output.toString()
				+ ", \"ra169ListOccurs\": " + RA169ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

