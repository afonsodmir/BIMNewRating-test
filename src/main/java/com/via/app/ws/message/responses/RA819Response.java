package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA819RequestHeader;


public class RA819Response extends Response{


    List<RA819Occurs> RA819ListOccurs;
	RA819Output RA819Output;

	RA819RequestHeader RA819RequestHeader;
	 
	 
    public RA819RequestHeader getRA819RequestHeader() {
        return RA819RequestHeader;
    }

    public void setRA819RequestHeader(RA819RequestHeader RA819RequestHeader) {
        this.RA819RequestHeader = RA819RequestHeader;
    }

    public RA819Output getRA819Output() {
        return RA819Output;
    }

    public void setRA819Output(RA819Output RA819Output) {
        this.RA819Output = RA819Output;
    }

	
    
	public List<RA819Occurs> getRA819ListOccurs() {
        return RA819ListOccurs;
    }

    public void setRA819ListOccurs(List<RA819Occurs> RA819ListOccurs) {
        this.RA819ListOccurs = RA819ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra819RequestHeader\": " + RA819RequestHeader.toString()
				+ ", \"ra819Output\": " + RA819Output.toString()
				+ ", \"ra819ListOccurs\": " + RA819ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

