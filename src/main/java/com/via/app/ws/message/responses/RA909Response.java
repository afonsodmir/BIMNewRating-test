package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA909RequestHeader;


public class RA909Response extends Response{


    List<RA909Occurs> RA909ListOccurs;
	RA909Output RA909Output;

	RA909RequestHeader RA909RequestHeader;
	 
	 
    public RA909RequestHeader getRA909RequestHeader() {
        return RA909RequestHeader;
    }

    public void setRA909RequestHeader(RA909RequestHeader RA909RequestHeader) {
        this.RA909RequestHeader = RA909RequestHeader;
    }

    public RA909Output getRA909Output() {
        return RA909Output;
    }

    public void setRA909Output(RA909Output RA909Output) {
        this.RA909Output = RA909Output;
    }

	
    
	public List<RA909Occurs> getRA909ListOccurs() {
        return RA909ListOccurs;
    }

    public void setRA909ListOccurs(List<RA909Occurs> RA909ListOccurs) {
        this.RA909ListOccurs = RA909ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra909RequestHeader\": " + RA909RequestHeader.toString()
				+ ", \"ra909Output\": " + RA909Output.toString()
				+ ", \"ra909ListOccurs\": " + RA909ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

