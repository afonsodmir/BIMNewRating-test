package com.via.app.ws.message.responses;
import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA129RequestHeader;


public class RA129Response extends Response{


    List<RA129Occurs> RA129ListOccurs;
	RA129Output RA129Output;

	RA129RequestHeader RA129RequestHeader;
	 
	 
    public RA129RequestHeader getRA129RequestHeader() {
        return RA129RequestHeader;
    }

    public void setRA129RequestHeader(RA129RequestHeader RA129RequestHeader) {
        this.RA129RequestHeader = RA129RequestHeader;
    }

    public RA129Output getRA129Output() {
        return RA129Output;
    }

    public void setRA129Output(RA129Output RA129Output) {
        this.RA129Output = RA129Output;
    }

	
    
	public List<RA129Occurs> getRA129ListOccurs() {
        return RA129ListOccurs;
    }

    public void setRA129ListOccurs(List<RA129Occurs> RA129ListOccurs) {
        this.RA129ListOccurs = RA129ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra129RequestHeader\": " + RA129RequestHeader.toString()
				+ ", \"ra129Output\": " + RA129Output.toString()
				+ ", \"ra129ListOccurs\": " + RA129ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

