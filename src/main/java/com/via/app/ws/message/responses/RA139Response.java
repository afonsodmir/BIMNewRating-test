package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA139RequestHeader;


public class RA139Response extends Response{


    List<RA139Occurs> RA139ListOccurs;
	RA139Output RA139Output;

	RA139RequestHeader RA139RequestHeader;
	 
	 
    public RA139RequestHeader getRA139RequestHeader() {
        return RA139RequestHeader;
    }

    public void setRA139RequestHeader(RA139RequestHeader RA139RequestHeader) {
        this.RA139RequestHeader = RA139RequestHeader;
    }

    public RA139Output getRA139Output() {
        return RA139Output;
    }

    public void setRA139Output(RA139Output RA139Output) {
        this.RA139Output = RA139Output;
    }

	
    
	public List<RA139Occurs> getRA139ListOccurs() {
        return RA139ListOccurs;
    }

    public void setRA139ListOccurs(List<RA139Occurs> RA139ListOccurs) {
        this.RA139ListOccurs = RA139ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra139RequestHeader\": " + RA139RequestHeader.toString()
				+ ", \"ra139Output\": " + RA139Output.toString()
				+ ", \"ra139ListOccurs\": " + RA139ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

