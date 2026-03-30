package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA951RequestHeader;


public class RA951Response extends Response{


    List<RA951Occurs> RA951ListOccurs;
	RA951Output RA951Output;

	RA951RequestHeader RA951RequestHeader;
	 
	 
    public RA951RequestHeader getRA951RequestHeader() {
        return RA951RequestHeader;
    }

    public void setRA951RequestHeader(RA951RequestHeader RA951RequestHeader) {
        this.RA951RequestHeader = RA951RequestHeader;
    }

    public RA951Output getRA951Output() {
        return RA951Output;
    }

    public void setRA951Output(RA951Output RA951Output) {
        this.RA951Output = RA951Output;
    }

	
    
	public List<RA951Occurs> getRA951ListOccurs() {
        return RA951ListOccurs;
    }

    public void setRA951ListOccurs(List<RA951Occurs> RA951ListOccurs) {
        this.RA951ListOccurs = RA951ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra951RequestHeader\": " + RA951RequestHeader.toString()
				+ ", \"ra951Output\": " + RA951Output.toString()
				+ ", \"ra951ListOccurs\": " + RA951ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

