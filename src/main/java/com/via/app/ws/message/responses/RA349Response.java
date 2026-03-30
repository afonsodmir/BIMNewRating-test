package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA349RequestHeader;


public class RA349Response extends Response{


    List<RA349Occurs> RA349ListOccurs;
	RA349Output RA349Output;

	RA349RequestHeader RA349RequestHeader;
	 
	 
    public RA349RequestHeader getRA349RequestHeader() {
        return RA349RequestHeader;
    }

    public void setRA349RequestHeader(RA349RequestHeader RA349RequestHeader) {
        this.RA349RequestHeader = RA349RequestHeader;
    }

    public RA349Output getRA349Output() {
        return RA349Output;
    }

    public void setRA349Output(RA349Output RA349Output) {
        this.RA349Output = RA349Output;
    }

	
    
	public List<RA349Occurs> getRA349ListOccurs() {
        return RA349ListOccurs;
    }

    public void setRA349ListOccurs(List<RA349Occurs> RA349ListOccurs) {
        this.RA349ListOccurs = RA349ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra349RequestHeader\": " + RA349RequestHeader.toString()
				+ ", \"ra349Output\": " + RA349Output.toString()
				+ ", \"ra349ListOccurs\": " + RA349ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

