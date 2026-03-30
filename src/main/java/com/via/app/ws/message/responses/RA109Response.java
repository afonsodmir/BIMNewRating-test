package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA109RequestHeader;


public class RA109Response extends Response{


    List<RA109Occurs> RA109ListOccurs;
	RA109Output RA109Output;

	RA109RequestHeader RA109RequestHeader;
	 
	 
    public RA109RequestHeader getRA109RequestHeader() {
        return RA109RequestHeader;
    }

    public void setRA109RequestHeader(RA109RequestHeader RA109RequestHeader) {
        this.RA109RequestHeader = RA109RequestHeader;
    }

    public RA109Output getRA109Output() {
        return RA109Output;
    }

    public void setRA109Output(RA109Output RA109Output) {
        this.RA109Output = RA109Output;
    }

	
    
	public List<RA109Occurs> getRA109ListOccurs() {
        return RA109ListOccurs;
    }

    public void setRA109ListOccurs(List<RA109Occurs> RA109ListOccurs) {
        this.RA109ListOccurs = RA109ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra109RequestHeader\": " + RA109RequestHeader.toString()
				+ ", \"ra109Output\": " + RA109Output.toString()
				+ ", \"ra109ListOccurs\": " + RA109ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

