package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA202RequestHeader;


public class RA202Response extends Response{


    List<RA202Occurs> RA202ListOccurs;
	RA202Output RA202Output;

	RA202RequestHeader RA202RequestHeader;
	 
	 
    public RA202RequestHeader getRA202RequestHeader() {
        return RA202RequestHeader;
    }

    public void setRA202RequestHeader(RA202RequestHeader RA202RequestHeader) {
        this.RA202RequestHeader = RA202RequestHeader;
    }

    public RA202Output getRA202Output() {
        return RA202Output;
    }

    public void setRA202Output(RA202Output RA202Output) {
        this.RA202Output = RA202Output;
    }

	
    
	public List<RA202Occurs> getRA202ListOccurs() {
        return RA202ListOccurs;
    }

    public void setRA202ListOccurs(List<RA202Occurs> RA202ListOccurs) {
        this.RA202ListOccurs = RA202ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra202RequestHeader\": " + RA202RequestHeader.toString()
				+ ", \"ra202Output\": " + RA202Output.toString()
				+ ", \"ra202ListOccurs\": " + RA202ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

