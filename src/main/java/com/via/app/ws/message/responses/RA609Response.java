package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA609RequestHeader;


public class RA609Response extends Response{


    List<RA609Occurs> RA609ListOccurs;
	RA609Output RA609Output;

	RA609RequestHeader RA609RequestHeader;
	 
	 
    public RA609RequestHeader getRA609RequestHeader() {
        return RA609RequestHeader;
    }

    public void setRA609RequestHeader(RA609RequestHeader RA609RequestHeader) {
        this.RA609RequestHeader = RA609RequestHeader;
    }

    public RA609Output getRA609Output() {
        return RA609Output;
    }

    public void setRA609Output(RA609Output RA609Output) {
        this.RA609Output = RA609Output;
    }

	
    
	public List<RA609Occurs> getRA609ListOccurs() {
        return RA609ListOccurs;
    }

    public void setRA609ListOccurs(List<RA609Occurs> RA609ListOccurs) {
        this.RA609ListOccurs = RA609ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra609RequestHeader\": " + RA609RequestHeader.toString()
				+ ", \"ra609Output\": " + RA609Output.toString()
				+ ", \"ra609ListOccurs\": " + RA609ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

