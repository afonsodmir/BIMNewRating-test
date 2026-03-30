package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA919RequestHeader;


public class RA919Response extends Response{


    List<RA919Occurs> RA919ListOccurs;
	RA919Output RA919Output;

	RA919RequestHeader RA919RequestHeader;
	 
	 
    public RA919RequestHeader getRA919RequestHeader() {
        return RA919RequestHeader;
    }

    public void setRA919RequestHeader(RA919RequestHeader RA919RequestHeader) {
        this.RA919RequestHeader = RA919RequestHeader;
    }

    public RA919Output getRA919Output() {
        return RA919Output;
    }

    public void setRA919Output(RA919Output RA919Output) {
        this.RA919Output = RA919Output;
    }

	
    
	public List<RA919Occurs> getRA919ListOccurs() {
        return RA919ListOccurs;
    }

    public void setRA919ListOccurs(List<RA919Occurs> RA919ListOccurs) {
        this.RA919ListOccurs = RA919ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra919RequestHeader\": " + RA919RequestHeader.toString()
				+ ", \"ra919Output\": " + RA919Output.toString()
				+ ", \"ra919ListOccurs\": " + RA919ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

