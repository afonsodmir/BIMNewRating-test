package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA579RequestHeader;


public class RA579Response extends Response{


    List<RA579Occurs> RA579ListOccurs;
	RA579Output RA579Output;

	RA579RequestHeader RA579RequestHeader;
	 
	 
    public RA579RequestHeader getRA579RequestHeader() {
        return RA579RequestHeader;
    }

    public void setRA579RequestHeader(RA579RequestHeader RA579RequestHeader) {
        this.RA579RequestHeader = RA579RequestHeader;
    }

    public RA579Output getRA579Output() {
        return RA579Output;
    }

    public void setRA579Output(RA579Output RA579Output) {
        this.RA579Output = RA579Output;
    }

	
    
	public List<RA579Occurs> getRA579ListOccurs() {
        return RA579ListOccurs;
    }

    public void setRA579ListOccurs(List<RA579Occurs> RA579ListOccurs) {
        this.RA579ListOccurs = RA579ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra579RequestHeader\": " + RA579RequestHeader.toString()
				+ ", \"ra579Output\": " + RA579Output.toString()
				+ ", \"ra579ListOccurs\": " + RA579ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

