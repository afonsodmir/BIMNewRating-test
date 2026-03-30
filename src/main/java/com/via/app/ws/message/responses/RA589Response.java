package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA589RequestHeader;


public class RA589Response extends Response{


    List<RA589Occurs> RA589ListOccurs;
	RA589Output RA589Output;

	RA589RequestHeader RA589RequestHeader;
	 
	 
    public RA589RequestHeader getRA589RequestHeader() {
        return RA589RequestHeader;
    }

    public void setRA589RequestHeader(RA589RequestHeader RA589RequestHeader) {
        this.RA589RequestHeader = RA589RequestHeader;
    }

    public RA589Output getRA589Output() {
        return RA589Output;
    }

    public void setRA589Output(RA589Output RA589Output) {
        this.RA589Output = RA589Output;
    }

	
    
	public List<RA589Occurs> getRA589ListOccurs() {
        return RA589ListOccurs;
    }

    public void setRA589ListOccurs(List<RA589Occurs> RA589ListOccurs) {
        this.RA589ListOccurs = RA589ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra589RequestHeader\": " + RA589RequestHeader.toString()
				+ ", \"ra589Output\": " + RA589Output.toString()
				+ ", \"ra589ListOccurs\": " + RA589ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

