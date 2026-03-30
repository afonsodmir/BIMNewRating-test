package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA259RequestHeader;


public class RA259Response extends Response{


    List<RA259Occurs> RA259ListOccurs;
	RA259Output RA259Output;

	RA259RequestHeader RA259RequestHeader;
	 
	 
    public RA259RequestHeader getRA259RequestHeader() {
        return RA259RequestHeader;
    }

    public void setRA259RequestHeader(RA259RequestHeader RA259RequestHeader) {
        this.RA259RequestHeader = RA259RequestHeader;
    }

    public RA259Output getRA259Output() {
        return RA259Output;
    }

    public void setRA259Output(RA259Output RA259Output) {
        this.RA259Output = RA259Output;
    }

	
    
	public List<RA259Occurs> getRA259ListOccurs() {
        return RA259ListOccurs;
    }

    public void setRA259ListOccurs(List<RA259Occurs> RA259ListOccurs) {
        this.RA259ListOccurs = RA259ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra259RequestHeader\": " + RA259RequestHeader.toString()
				+ ", \"ra259Output\": " + RA259Output.toString()
				+ ", \"ra259ListOccurs\": " + RA259ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

