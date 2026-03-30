package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA649RequestHeader;


public class RA649Response extends Response{


    List<RA649Occurs> RA649ListOccurs;
	RA649Output RA649Output;

	RA649RequestHeader RA649RequestHeader;
	 
	 
    public RA649RequestHeader getRA649RequestHeader() {
        return RA649RequestHeader;
    }

    public void setRA649RequestHeader(RA649RequestHeader RA649RequestHeader) {
        this.RA649RequestHeader = RA649RequestHeader;
    }

    public RA649Output getRA649Output() {
        return RA649Output;
    }

    public void setRA649Output(RA649Output RA649Output) {
        this.RA649Output = RA649Output;
    }

	
    
	public List<RA649Occurs> getRA649ListOccurs() {
        return RA649ListOccurs;
    }

    public void setRA649ListOccurs(List<RA649Occurs> RA649ListOccurs) {
        this.RA649ListOccurs = RA649ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra649RequestHeader\": " + RA649RequestHeader.toString()
				+ ", \"ra649Output\": " + RA649Output.toString()
				+ ", \"ra649ListOccurs\": " + RA649ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

