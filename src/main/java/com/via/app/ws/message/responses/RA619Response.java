package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA619RequestHeader;


public class RA619Response extends Response{


    List<RA619Occurs> RA619ListOccurs;
	RA619Output RA619Output;

	RA619RequestHeader RA619RequestHeader;
	 
	 
    public RA619RequestHeader getRA619RequestHeader() {
        return RA619RequestHeader;
    }

    public void setRA619RequestHeader(RA619RequestHeader RA619RequestHeader) {
        this.RA619RequestHeader = RA619RequestHeader;
    }

    public RA619Output getRA619Output() {
        return RA619Output;
    }

    public void setRA619Output(RA619Output RA619Output) {
        this.RA619Output = RA619Output;
    }

	
    
	public List<RA619Occurs> getRA619ListOccurs() {
        return RA619ListOccurs;
    }

    public void setRA619ListOccurs(List<RA619Occurs> RA619ListOccurs) {
        this.RA619ListOccurs = RA619ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra619RequestHeader\": " + RA619RequestHeader.toString()
				+ ", \"ra619Output\": " + RA619Output.toString()
				+ ", \"ra619ListOccurs\": " + RA619ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

