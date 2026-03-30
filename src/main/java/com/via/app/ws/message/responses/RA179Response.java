package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA179RequestHeader;


public class RA179Response extends Response{


    List<RA179Occurs> RA179ListOccurs;
	RA179Output RA179Output;

	RA179RequestHeader RA179RequestHeader;
	 
	 
    public RA179RequestHeader getRA179RequestHeader() {
        return RA179RequestHeader;
    }

    public void setRA179RequestHeader(RA179RequestHeader RA179RequestHeader) {
        this.RA179RequestHeader = RA179RequestHeader;
    }

    public RA179Output getRA179Output() {
        return RA179Output;
    }

    public void setRA179Output(RA179Output RA179Output) {
        this.RA179Output = RA179Output;
    }

	
    
	public List<RA179Occurs> getRA179ListOccurs() {
        return RA179ListOccurs;
    }

    public void setRA179ListOccurs(List<RA179Occurs> RA179ListOccurs) {
        this.RA179ListOccurs = RA179ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra179RequestHeader\": " + RA179RequestHeader.toString()
				+ ", \"ra179Output\": " + RA179Output.toString()
				+ ", \"ra179ListOccurs\": " + RA179ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

