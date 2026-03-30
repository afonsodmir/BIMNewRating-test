package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA719RequestHeader;


public class RA719Response extends Response{


    List<RA719Occurs> RA719ListOccurs;
	RA719Output RA719Output;

	RA719RequestHeader RA719RequestHeader;
	 
	 
    public RA719RequestHeader getRA719RequestHeader() {
        return RA719RequestHeader;
    }

    public void setRA719RequestHeader(RA719RequestHeader RA719RequestHeader) {
        this.RA719RequestHeader = RA719RequestHeader;
    }

    public RA719Output getRA719Output() {
        return RA719Output;
    }

    public void setRA719Output(RA719Output RA719Output) {
        this.RA719Output = RA719Output;
    }

	
    
	public List<RA719Occurs> getRA719ListOccurs() {
        return RA719ListOccurs;
    }

    public void setRA719ListOccurs(List<RA719Occurs> RA719ListOccurs) {
        this.RA719ListOccurs = RA719ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra719RequestHeader\": " + RA719RequestHeader.toString()
				+ ", \"ra719Output\": " + RA719Output.toString()
				+ ", \"ra719ListOccurs\": " + RA719ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

