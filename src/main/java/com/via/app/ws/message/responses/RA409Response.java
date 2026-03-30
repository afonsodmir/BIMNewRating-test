package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA409RequestHeader;


public class RA409Response extends Response{


    List<RA409Occurs> RA409ListOccurs;
	RA409Output RA409Output;

	RA409RequestHeader RA409RequestHeader;
	 
	 
    public RA409RequestHeader getRA409RequestHeader() {
        return RA409RequestHeader;
    }

    public void setRA409RequestHeader(RA409RequestHeader RA409RequestHeader) {
        this.RA409RequestHeader = RA409RequestHeader;
    }

    public RA409Output getRA409Output() {
        return RA409Output;
    }

    public void setRA409Output(RA409Output RA409Output) {
        this.RA409Output = RA409Output;
    }

	
    
	public List<RA409Occurs> getRA409ListOccurs() {
        return RA409ListOccurs;
    }

    public void setRA409ListOccurs(List<RA409Occurs> RA409ListOccurs) {
        this.RA409ListOccurs = RA409ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra409RequestHeader\": " + RA409RequestHeader.toString()
				+ ", \"ra409Output\": " + RA409Output.toString()
				+ ", \"ra409ListOccurs\": " + RA409ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

