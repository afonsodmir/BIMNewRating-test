package com.via.app.ws.message.responses;
import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA419RequestHeader;


public class RA419Response extends Response{


    List<RA419Occurs> RA419ListOccurs;
	RA419Output RA419Output;

	RA419RequestHeader RA419RequestHeader;
	 
	 
    public RA419RequestHeader getRA419RequestHeader() {
        return RA419RequestHeader;
    }

    public void setRA419RequestHeader(RA419RequestHeader RA419RequestHeader) {
        this.RA419RequestHeader = RA419RequestHeader;
    }

    public RA419Output getRA419Output() {
        return RA419Output;
    }

    public void setRA419Output(RA419Output RA419Output) {
        this.RA419Output = RA419Output;
    }

	
    
	public List<RA419Occurs> getRA419ListOccurs() {
        return RA419ListOccurs;
    }

    public void setRA419ListOccurs(List<RA419Occurs> RA419ListOccurs) {
        this.RA419ListOccurs = RA419ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra419RequestHeader\": " + RA419RequestHeader.toString()
				+ ", \"ra419Output\": " + RA419Output.toString()
				+ ", \"ra419ListOccurs\": " + RA419ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

