package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA829RequestHeader;


public class RA829Response extends Response{


    List<RA829Occurs> RA829ListOccurs;
	RA829Output RA829Output;

	RA829RequestHeader RA829RequestHeader;
	 
	 
    public RA829RequestHeader getRA829RequestHeader() {
        return RA829RequestHeader;
    }

    public void setRA829RequestHeader(RA829RequestHeader RA829RequestHeader) {
        this.RA829RequestHeader = RA829RequestHeader;
    }

    public RA829Output getRA829Output() {
        return RA829Output;
    }

    public void setRA829Output(RA829Output RA829Output) {
        this.RA829Output = RA829Output;
    }

	
    
	public List<RA829Occurs> getRA829ListOccurs() {
        return RA829ListOccurs;
    }

    public void setRA829ListOccurs(List<RA829Occurs> RA829ListOccurs) {
        this.RA829ListOccurs = RA829ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra829RequestHeader\": " + RA829RequestHeader.toString()
				+ ", \"ra829Output\": " + RA829Output.toString()
				+ ", \"ra829ListOccurs\": " + RA829ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

