package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA809RequestHeader;


public class RA809Response extends Response{


    List<RA809Occurs> RA809ListOccurs;
	RA809Output RA809Output;

	RA809RequestHeader RA809RequestHeader;
	 
	 
    public RA809RequestHeader getRA809RequestHeader() {
        return RA809RequestHeader;
    }

    public void setRA809RequestHeader(RA809RequestHeader RA809RequestHeader) {
        this.RA809RequestHeader = RA809RequestHeader;
    }

    public RA809Output getRA809Output() {
        return RA809Output;
    }

    public void setRA809Output(RA809Output RA809Output) {
        this.RA809Output = RA809Output;
    }

	
    
	public List<RA809Occurs> getRA809ListOccurs() {
        return RA809ListOccurs;
    }

    public void setRA809ListOccurs(List<RA809Occurs> RA809ListOccurs) {
        this.RA809ListOccurs = RA809ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra809RequestHeader\": " + RA809RequestHeader.toString()
				+ ", \"ra809Output\": " + RA809Output.toString()
				+ ", \"ra809ListOccurs\": " + RA809ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

