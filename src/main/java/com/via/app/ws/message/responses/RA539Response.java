package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA539RequestHeader;


public class RA539Response extends Response{


    List<RA539Occurs> RA539ListOccurs;
	RA539Output RA539Output;

	RA539RequestHeader RA539RequestHeader;
	 
	 
    public RA539RequestHeader getRA539RequestHeader() {
        return RA539RequestHeader;
    }

    public void setRA539RequestHeader(RA539RequestHeader RA539RequestHeader) {
        this.RA539RequestHeader = RA539RequestHeader;
    }

    public RA539Output getRA539Output() {
        return RA539Output;
    }

    public void setRA539Output(RA539Output RA539Output) {
        this.RA539Output = RA539Output;
    }

	
    
	public List<RA539Occurs> getRA539ListOccurs() {
        return RA539ListOccurs;
    }

    public void setRA539ListOccurs(List<RA539Occurs> RA539ListOccurs) {
        this.RA539ListOccurs = RA539ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra539RequestHeader\": " + RA539RequestHeader.toString()
				+ ", \"ra539Output\": " + RA539Output.toString()
				+ ", \"ra539ListOccurs\": " + RA539ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

