package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA549RequestHeader;


public class RA549Response extends Response{


    List<RA549Occurs> RA549ListOccurs;
	RA549Output RA549Output;

	RA549RequestHeader RA549RequestHeader;
	 
	 
    public RA549RequestHeader getRA549RequestHeader() {
        return RA549RequestHeader;
    }

    public void setRA549RequestHeader(RA549RequestHeader RA549RequestHeader) {
        this.RA549RequestHeader = RA549RequestHeader;
    }

    public RA549Output getRA549Output() {
        return RA549Output;
    }

    public void setRA549Output(RA549Output RA549Output) {
        this.RA549Output = RA549Output;
    }

	
    
	public List<RA549Occurs> getRA549ListOccurs() {
        return RA549ListOccurs;
    }

    public void setRA549ListOccurs(List<RA549Occurs> RA549ListOccurs) {
        this.RA549ListOccurs = RA549ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra549RequestHeader\": " + RA549RequestHeader.toString()
				+ ", \"ra549Output\": " + RA549Output.toString()
				+ ", \"ra549ListOccurs\": " + RA549ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

