package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA879RequestHeader;


public class RA879Response extends Response{


    List<RA879Occurs> RA879ListOccurs;
	RA879Output RA879Output;

	RA879RequestHeader RA879RequestHeader;
	 
	 
    public RA879RequestHeader getRA879RequestHeader() {
        return RA879RequestHeader;
    }

    public void setRA879RequestHeader(RA879RequestHeader RA879RequestHeader) {
        this.RA879RequestHeader = RA879RequestHeader;
    }

    public RA879Output getRA879Output() {
        return RA879Output;
    }

    public void setRA879Output(RA879Output RA879Output) {
        this.RA879Output = RA879Output;
    }

	
    
	public List<RA879Occurs> getRA879ListOccurs() {
        return RA879ListOccurs;
    }

    public void setRA879ListOccurs(List<RA879Occurs> RA879ListOccurs) {
        this.RA879ListOccurs = RA879ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra879RequestHeader\": " + RA879RequestHeader.toString()
				+ ", \"ra879Output\": " + RA879Output.toString()
				+ ", \"ra879ListOccurs\": " + RA879ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

