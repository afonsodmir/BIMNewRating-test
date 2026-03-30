package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA659RequestHeader;


public class RA659Response extends Response{


    List<RA659Occurs> RA659ListOccurs;
	RA659Output RA659Output;

	RA659RequestHeader RA659RequestHeader;
	 
	 
    public RA659RequestHeader getRA659RequestHeader() {
        return RA659RequestHeader;
    }

    public void setRA659RequestHeader(RA659RequestHeader RA659RequestHeader) {
        this.RA659RequestHeader = RA659RequestHeader;
    }

    public RA659Output getRA659Output() {
        return RA659Output;
    }

    public void setRA659Output(RA659Output RA659Output) {
        this.RA659Output = RA659Output;
    }

	
    
	public List<RA659Occurs> getRA659ListOccurs() {
        return RA659ListOccurs;
    }

    public void setRA659ListOccurs(List<RA659Occurs> RA659ListOccurs) {
        this.RA659ListOccurs = RA659ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra659RequestHeader\": " + RA659RequestHeader.toString()
				+ ", \"ra659Output\": " + RA659Output.toString()
				+ ", \"ra659ListOccurs\": " + RA659ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

