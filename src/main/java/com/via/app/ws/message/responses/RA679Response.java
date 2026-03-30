package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA679RequestHeader;


public class RA679Response extends Response{


    List<RA679Occurs> RA679ListOccurs;
	RA679Output RA679Output;

	RA679RequestHeader RA679RequestHeader;
	 
	 
    public RA679RequestHeader getRA679RequestHeader() {
        return RA679RequestHeader;
    }

    public void setRA679RequestHeader(RA679RequestHeader RA679RequestHeader) {
        this.RA679RequestHeader = RA679RequestHeader;
    }

    public RA679Output getRA679Output() {
        return RA679Output;
    }

    public void setRA679Output(RA679Output RA679Output) {
        this.RA679Output = RA679Output;
    }

	
    
	public List<RA679Occurs> getRA679ListOccurs() {
        return RA679ListOccurs;
    }

    public void setRA679ListOccurs(List<RA679Occurs> RA679ListOccurs) {
        this.RA679ListOccurs = RA679ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra679RequestHeader\": " + RA679RequestHeader.toString()
				+ ", \"ra679Output\": " + RA679Output.toString()
				+ ", \"ra679ListOccurs\": " + RA679ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

