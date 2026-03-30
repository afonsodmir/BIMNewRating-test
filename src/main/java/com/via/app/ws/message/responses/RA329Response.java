package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA329RequestHeader;


public class RA329Response extends Response{


    List<RA329Occurs> RA329ListOccurs;
	RA329Output RA329Output;

	RA329RequestHeader RA329RequestHeader;
	 
	 
    public RA329RequestHeader getRA329RequestHeader() {
        return RA329RequestHeader;
    }

    public void setRA329RequestHeader(RA329RequestHeader RA329RequestHeader) {
        this.RA329RequestHeader = RA329RequestHeader;
    }

    public RA329Output getRA329Output() {
        return RA329Output;
    }

    public void setRA329Output(RA329Output RA329Output) {
        this.RA329Output = RA329Output;
    }

	
    
	public List<RA329Occurs> getRA329ListOccurs() {
        return RA329ListOccurs;
    }

    public void setRA329ListOccurs(List<RA329Occurs> RA329ListOccurs) {
        this.RA329ListOccurs = RA329ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra329RequestHeader\": " + RA329RequestHeader.toString()
				+ ", \"ra329Output\": " + RA329Output.toString()
				+ ", \"ra329ListOccurs\": " + RA329ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

