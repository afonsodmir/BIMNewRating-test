package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA849RequestHeader;


public class RA849Response extends Response{


    List<RA849Occurs> RA849ListOccurs;
	RA849Output RA849Output;

	RA849RequestHeader RA849RequestHeader;
	 
	 
    public RA849RequestHeader getRA849RequestHeader() {
        return RA849RequestHeader;
    }

    public void setRA849RequestHeader(RA849RequestHeader RA849RequestHeader) {
        this.RA849RequestHeader = RA849RequestHeader;
    }

    public RA849Output getRA849Output() {
        return RA849Output;
    }

    public void setRA849Output(RA849Output RA849Output) {
        this.RA849Output = RA849Output;
    }

	
    
	public List<RA849Occurs> getRA849ListOccurs() {
        return RA849ListOccurs;
    }

    public void setRA849ListOccurs(List<RA849Occurs> RA849ListOccurs) {
        this.RA849ListOccurs = RA849ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra849RequestHeader\": " + RA849RequestHeader.toString()
				+ ", \"ra849Output\": " + RA849Output.toString()
				+ ", \"ra849ListOccurs\": " + RA849ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

