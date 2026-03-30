package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA889RequestHeader;


public class RA889Response extends Response{


    List<RA889Occurs> RA889ListOccurs;
	RA889Output RA889Output;

	RA889RequestHeader RA889RequestHeader;
	 
	 
    public RA889RequestHeader getRA889RequestHeader() {
        return RA889RequestHeader;
    }

    public void setRA889RequestHeader(RA889RequestHeader RA889RequestHeader) {
        this.RA889RequestHeader = RA889RequestHeader;
    }

    public RA889Output getRA889Output() {
        return RA889Output;
    }

    public void setRA889Output(RA889Output RA889Output) {
        this.RA889Output = RA889Output;
    }

	
    
	public List<RA889Occurs> getRA889ListOccurs() {
        return RA889ListOccurs;
    }

    public void setRA889ListOccurs(List<RA889Occurs> RA889ListOccurs) {
        this.RA889ListOccurs = RA889ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra889RequestHeader\": " + RA889RequestHeader.toString()
				+ ", \"ra889Output\": " + RA889Output.toString()
				+ ", \"ra889ListOccurs\": " + RA889ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

