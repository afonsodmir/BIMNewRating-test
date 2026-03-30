package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA189RequestHeader;


public class RA189Response extends Response{


    List<RA189Occurs> RA189ListOccurs;
	RA189Output RA189Output;

	RA189RequestHeader RA189RequestHeader;
	 
	 
    public RA189RequestHeader getRA189RequestHeader() {
        return RA189RequestHeader;
    }

    public void setRA189RequestHeader(RA189RequestHeader RA189RequestHeader) {
        this.RA189RequestHeader = RA189RequestHeader;
    }

    public RA189Output getRA189Output() {
        return RA189Output;
    }

    public void setRA189Output(RA189Output RA189Output) {
        this.RA189Output = RA189Output;
    }

	
    
	public List<RA189Occurs> getRA189ListOccurs() {
        return RA189ListOccurs;
    }

    public void setRA189ListOccurs(List<RA189Occurs> RA189ListOccurs) {
        this.RA189ListOccurs = RA189ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra189RequestHeader\": " + RA189RequestHeader.toString()
				+ ", \"ra189Output\": " + RA189Output.toString()
				+ ", \"ra189ListOccurs\": " + RA189ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

