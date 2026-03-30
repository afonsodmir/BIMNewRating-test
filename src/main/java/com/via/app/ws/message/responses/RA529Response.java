package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA529RequestHeader;


public class RA529Response extends Response{


    List<RA529Occurs> RA529ListOccurs;
	RA529Output RA529Output;

	RA529RequestHeader RA529RequestHeader;
	 
	 
    public RA529RequestHeader getRA529RequestHeader() {
        return RA529RequestHeader;
    }

    public void setRA529RequestHeader(RA529RequestHeader RA529RequestHeader) {
        this.RA529RequestHeader = RA529RequestHeader;
    }

    public RA529Output getRA529Output() {
        return RA529Output;
    }

    public void setRA529Output(RA529Output RA529Output) {
        this.RA529Output = RA529Output;
    }

	
    
	public List<RA529Occurs> getRA529ListOccurs() {
        return RA529ListOccurs;
    }

    public void setRA529ListOccurs(List<RA529Occurs> RA529ListOccurs) {
        this.RA529ListOccurs = RA529ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra529RequestHeader\": " + RA529RequestHeader.toString()
				+ ", \"ra529Output\": " + RA529Output.toString()
				+ ", \"ra529ListOccurs\": " + RA529ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

