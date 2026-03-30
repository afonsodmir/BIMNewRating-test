package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA209RequestHeader;


public class RA209Response extends Response{


    List<RA209Occurs> RA209ListOccurs;
	RA209Output RA209Output;

	RA209RequestHeader RA209RequestHeader;
	 
	 
    public RA209RequestHeader getRA209RequestHeader() {
        return RA209RequestHeader;
    }

    public void setRA209RequestHeader(RA209RequestHeader RA209RequestHeader) {
        this.RA209RequestHeader = RA209RequestHeader;
    }

    public RA209Output getRA209Output() {
        return RA209Output;
    }

    public void setRA209Output(RA209Output RA209Output) {
        this.RA209Output = RA209Output;
    }

	
    
	public List<RA209Occurs> getRA209ListOccurs() {
        return RA209ListOccurs;
    }

    public void setRA209ListOccurs(List<RA209Occurs> RA209ListOccurs) {
        this.RA209ListOccurs = RA209ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra209RequestHeader\": " + RA209RequestHeader.toString()
				+ ", \"ra209Output\": " + RA209Output.toString()
				+ ", \"ra209ListOccurs\": " + RA209ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

