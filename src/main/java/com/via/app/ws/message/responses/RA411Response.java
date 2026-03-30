package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA411RequestHeader;


public class RA411Response extends Response{


    List<RA411Occurs> RA411ListOccurs;
	RA411Output RA411Output;

	RA411RequestHeader RA411RequestHeader;
	 
	 
    public RA411RequestHeader getRA411RequestHeader() {
        return RA411RequestHeader;
    }

    public void setRA411RequestHeader(RA411RequestHeader RA411RequestHeader) {
        this.RA411RequestHeader = RA411RequestHeader;
    }

    public RA411Output getRA411Output() {
        return RA411Output;
    }

    public void setRA411Output(RA411Output RA411Output) {
        this.RA411Output = RA411Output;
    }

	
    
	public List<RA411Occurs> getRA411ListOccurs() {
        return RA411ListOccurs;
    }

    public void setRA411ListOccurs(List<RA411Occurs> RA411ListOccurs) {
        this.RA411ListOccurs = RA411ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra411RequestHeader\": " + RA411RequestHeader.toString()
				+ ", \"ra411Output\": " + RA411Output.toString()
				+ ", \"ra411ListOccurs\": " + RA411ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

