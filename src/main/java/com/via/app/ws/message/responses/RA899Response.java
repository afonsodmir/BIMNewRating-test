package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA899RequestHeader;


public class RA899Response extends Response{


    List<RA899Occurs> RA899ListOccurs;
	RA899Output RA899Output;

	RA899RequestHeader RA899RequestHeader;
	 
	 
    public RA899RequestHeader getRA899RequestHeader() {
        return RA899RequestHeader;
    }

    public void setRA899RequestHeader(RA899RequestHeader RA899RequestHeader) {
        this.RA899RequestHeader = RA899RequestHeader;
    }

    public RA899Output getRA899Output() {
        return RA899Output;
    }

    public void setRA899Output(RA899Output RA899Output) {
        this.RA899Output = RA899Output;
    }

	
    
	public List<RA899Occurs> getRA899ListOccurs() {
        return RA899ListOccurs;
    }

    public void setRA899ListOccurs(List<RA899Occurs> RA899ListOccurs) {
        this.RA899ListOccurs = RA899ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra899RequestHeader\": " + RA899RequestHeader.toString()
				+ ", \"ra899Output\": " + RA899Output.toString()
				+ ", \"ra899ListOccurs\": " + RA899ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

