package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA831RequestHeader;


public class RA831Response extends Response{


    List<RA831Occurs> RA831ListOccurs;
	RA831Output RA831Output;

	RA831RequestHeader RA831RequestHeader;
	 
	 
    public RA831RequestHeader getRA831RequestHeader() {
        return RA831RequestHeader;
    }

    public void setRA831RequestHeader(RA831RequestHeader RA831RequestHeader) {
        this.RA831RequestHeader = RA831RequestHeader;
    }

    public RA831Output getRA831Output() {
        return RA831Output;
    }

    public void setRA831Output(RA831Output RA831Output) {
        this.RA831Output = RA831Output;
    }

	
    
	public List<RA831Occurs> getRA831ListOccurs() {
        return RA831ListOccurs;
    }

    public void setRA831ListOccurs(List<RA831Occurs> RA831ListOccurs) {
        this.RA831ListOccurs = RA831ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra831RequestHeader\": " + RA831RequestHeader.toString()
				+ ", \"ra831Output\": " + RA831Output.toString()
				+ ", \"ra831ListOccurs\": " + RA831ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

