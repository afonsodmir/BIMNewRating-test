package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA569RequestHeader;


public class RA569Response extends Response{


    List<RA569Occurs> RA569ListOccurs;
	RA569Output RA569Output;

	RA569RequestHeader RA569RequestHeader;
	 
	 
    public RA569RequestHeader getRA569RequestHeader() {
        return RA569RequestHeader;
    }

    public void setRA569RequestHeader(RA569RequestHeader RA569RequestHeader) {
        this.RA569RequestHeader = RA569RequestHeader;
    }

    public RA569Output getRA569Output() {
        return RA569Output;
    }

    public void setRA569Output(RA569Output RA569Output) {
        this.RA569Output = RA569Output;
    }

	
    
	public List<RA569Occurs> getRA569ListOccurs() {
        return RA569ListOccurs;
    }

    public void setRA569ListOccurs(List<RA569Occurs> RA569ListOccurs) {
        this.RA569ListOccurs = RA569ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra569RequestHeader\": " + RA569RequestHeader.toString()
				+ ", \"ra569Output\": " + RA569Output.toString()
				+ ", \"ra569ListOccurs\": " + RA569ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

