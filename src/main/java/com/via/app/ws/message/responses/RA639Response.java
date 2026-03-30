package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA639RequestHeader;


public class RA639Response extends Response{


    List<RA639Occurs> RA639ListOccurs;
	RA639Output RA639Output;

	RA639RequestHeader RA639RequestHeader;
	 
	 
    public RA639RequestHeader getRA639RequestHeader() {
        return RA639RequestHeader;
    }

    public void setRA639RequestHeader(RA639RequestHeader RA639RequestHeader) {
        this.RA639RequestHeader = RA639RequestHeader;
    }

    public RA639Output getRA639Output() {
        return RA639Output;
    }

    public void setRA639Output(RA639Output RA639Output) {
        this.RA639Output = RA639Output;
    }

	
    
	public List<RA639Occurs> getRA639ListOccurs() {
        return RA639ListOccurs;
    }

    public void setRA639ListOccurs(List<RA639Occurs> RA639ListOccurs) {
        this.RA639ListOccurs = RA639ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra639RequestHeader\": " + RA639RequestHeader.toString()
				+ ", \"ra639Output\": " + RA639Output.toString()
				+ ", \"ra639ListOccurs\": " + RA639ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

