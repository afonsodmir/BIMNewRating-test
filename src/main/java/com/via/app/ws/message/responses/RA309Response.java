package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA309RequestHeader;


public class RA309Response extends Response{


    List<RA309Occurs> RA309ListOccurs;
	RA309Output RA309Output;

	RA309RequestHeader RA309RequestHeader;
	 
	 
    public RA309RequestHeader getRA309RequestHeader() {
        return RA309RequestHeader;
    }

    public void setRA309RequestHeader(RA309RequestHeader RA309RequestHeader) {
        this.RA309RequestHeader = RA309RequestHeader;
    }

    public RA309Output getRA309Output() {
        return RA309Output;
    }

    public void setRA309Output(RA309Output RA309Output) {
        this.RA309Output = RA309Output;
    }

	
    
	public List<RA309Occurs> getRA309ListOccurs() {
        return RA309ListOccurs;
    }

    public void setRA309ListOccurs(List<RA309Occurs> RA309ListOccurs) {
        this.RA309ListOccurs = RA309ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra309RequestHeader\": " + RA309RequestHeader.toString()
				+ ", \"ra309Output\": " + RA309Output.toString()
				+ ", \"ra309ListOccurs\": " + RA309ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

