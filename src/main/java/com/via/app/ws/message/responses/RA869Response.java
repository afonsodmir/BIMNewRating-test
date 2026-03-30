package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA869RequestHeader;


public class RA869Response extends Response{


    List<RA869Occurs> RA869ListOccurs;
	RA869Output RA869Output;

	RA869RequestHeader RA869RequestHeader;
	 
	 
    public RA869RequestHeader getRA869RequestHeader() {
        return RA869RequestHeader;
    }

    public void setRA869RequestHeader(RA869RequestHeader RA869RequestHeader) {
        this.RA869RequestHeader = RA869RequestHeader;
    }

    public RA869Output getRA869Output() {
        return RA869Output;
    }

    public void setRA869Output(RA869Output RA869Output) {
        this.RA869Output = RA869Output;
    }

	
    
	public List<RA869Occurs> getRA869ListOccurs() {
        return RA869ListOccurs;
    }

    public void setRA869ListOccurs(List<RA869Occurs> RA869ListOccurs) {
        this.RA869ListOccurs = RA869ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra869RequestHeader\": " + RA869RequestHeader.toString()
				+ ", \"ra869Output\": " + RA869Output.toString()
				+ ", \"ra869ListOccurs\": " + RA869ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

