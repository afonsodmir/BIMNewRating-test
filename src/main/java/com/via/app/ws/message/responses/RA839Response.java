package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA839RequestHeader;


public class RA839Response extends Response{


    List<RA839Occurs> RA839ListOccurs;
	RA839Output RA839Output;

	RA839RequestHeader RA839RequestHeader;
	 
	 
    public RA839RequestHeader getRA839RequestHeader() {
        return RA839RequestHeader;
    }

    public void setRA839RequestHeader(RA839RequestHeader RA839RequestHeader) {
        this.RA839RequestHeader = RA839RequestHeader;
    }

    public RA839Output getRA839Output() {
        return RA839Output;
    }

    public void setRA839Output(RA839Output RA839Output) {
        this.RA839Output = RA839Output;
    }

	
    
	public List<RA839Occurs> getRA839ListOccurs() {
        return RA839ListOccurs;
    }

    public void setRA839ListOccurs(List<RA839Occurs> RA839ListOccurs) {
        this.RA839ListOccurs = RA839ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra839RequestHeader\": " + RA839RequestHeader.toString()
				+ ", \"ra839Output\": " + RA839Output.toString()
				+ ", \"ra839ListOccurs\": " + RA839ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

