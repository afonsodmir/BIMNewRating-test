package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA149RequestHeader;


public class RA149Response extends Response{


    List<RA149Occurs> RA149ListOccurs;
	RA149Output RA149Output;

	RA149RequestHeader RA149RequestHeader;
	 
	 
    public RA149RequestHeader getRA149RequestHeader() {
        return RA149RequestHeader;
    }

    public void setRA149RequestHeader(RA149RequestHeader RA149RequestHeader) {
        this.RA149RequestHeader = RA149RequestHeader;
    }

    public RA149Output getRA149Output() {
        return RA149Output;
    }

    public void setRA149Output(RA149Output RA149Output) {
        this.RA149Output = RA149Output;
    }

	
    
	public List<RA149Occurs> getRA149ListOccurs() {
        return RA149ListOccurs;
    }

    public void setRA149ListOccurs(List<RA149Occurs> RA149ListOccurs) {
        this.RA149ListOccurs = RA149ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra149RequestHeader\": " + RA149RequestHeader.toString()
				+ ", \"ra149Output\": " + RA149Output.toString()
				+ ", \"ra149ListOccurs\": " + RA149ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

