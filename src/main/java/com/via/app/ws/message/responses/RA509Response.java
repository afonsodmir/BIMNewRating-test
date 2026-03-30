package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA509RequestHeader;


public class RA509Response extends Response{


    List<RA509Occurs> RA509ListOccurs;
	RA509Output RA509Output;

	RA509RequestHeader RA509RequestHeader;
	 
	 
    public RA509RequestHeader getRA509RequestHeader() {
        return RA509RequestHeader;
    }

    public void setRA509RequestHeader(RA509RequestHeader RA509RequestHeader) {
        this.RA509RequestHeader = RA509RequestHeader;
    }

    public RA509Output getRA509Output() {
        return RA509Output;
    }

    public void setRA509Output(RA509Output RA509Output) {
        this.RA509Output = RA509Output;
    }

	
    
	public List<RA509Occurs> getRA509ListOccurs() {
        return RA509ListOccurs;
    }

    public void setRA509ListOccurs(List<RA509Occurs> RA509ListOccurs) {
        this.RA509ListOccurs = RA509ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra509RequestHeader\": " + RA509RequestHeader.toString()
				+ ", \"ra509Output\": " + RA509Output.toString()
				+ ", \"ra509ListOccurs\": " + RA509ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

