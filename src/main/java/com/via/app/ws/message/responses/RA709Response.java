package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA709RequestHeader;


public class RA709Response extends Response{


    List<RA709Occurs> RA709ListOccurs;
	RA709Output RA709Output;

	RA709RequestHeader RA709RequestHeader;
	 
	 
    public RA709RequestHeader getRA709RequestHeader() {
        return RA709RequestHeader;
    }

    public void setRA709RequestHeader(RA709RequestHeader RA709RequestHeader) {
        this.RA709RequestHeader = RA709RequestHeader;
    }

    public RA709Output getRA709Output() {
        return RA709Output;
    }

    public void setRA709Output(RA709Output RA709Output) {
        this.RA709Output = RA709Output;
    }

	
    
	public List<RA709Occurs> getRA709ListOccurs() {
        return RA709ListOccurs;
    }

    public void setRA709ListOccurs(List<RA709Occurs> RA709ListOccurs) {
        this.RA709ListOccurs = RA709ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra709RequestHeader\": " + RA709RequestHeader.toString()
				+ ", \"ra709Output\": " + RA709Output.toString()
				+ ", \"ra709ListOccurs\": " + RA709ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

