package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA959RequestHeader;


public class RA959Response extends Response{


    List<RA959Occurs> RA959ListOccurs;
	RA959Output RA959Output;

	RA959RequestHeader RA959RequestHeader;
	 
	 
    public RA959RequestHeader getRA959RequestHeader() {
        return RA959RequestHeader;
    }

    public void setRA959RequestHeader(RA959RequestHeader RA959RequestHeader) {
        this.RA959RequestHeader = RA959RequestHeader;
    }

    public RA959Output getRA959Output() {
        return RA959Output;
    }

    public void setRA959Output(RA959Output RA959Output) {
        this.RA959Output = RA959Output;
    }

	
    
	public List<RA959Occurs> getRA959ListOccurs() {
        return RA959ListOccurs;
    }

    public void setRA959ListOccurs(List<RA959Occurs> RA959ListOccurs) {
        this.RA959ListOccurs = RA959ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra959RequestHeader\": " + RA959RequestHeader.toString()
				+ ", \"ra959Output\": " + RA959Output.toString()
				+ ", \"ra959ListOccurs\": " + RA959ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

