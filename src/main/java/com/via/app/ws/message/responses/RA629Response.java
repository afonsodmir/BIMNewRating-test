package com.via.app.ws.message.responses;

import java.util.List;

import via.rest.arq.Format;
import via.rest.arq.Response;
import com.via.app.ws.message.requests.RA629RequestHeader;


public class RA629Response extends Response{


    List<RA629Occurs> RA629ListOccurs;
	RA629Output RA629Output;

	RA629RequestHeader RA629RequestHeader;
	 
	 
    public RA629RequestHeader getRA629RequestHeader() {
        return RA629RequestHeader;
    }

    public void setRA629RequestHeader(RA629RequestHeader RA629RequestHeader) {
        this.RA629RequestHeader = RA629RequestHeader;
    }

    public RA629Output getRA629Output() {
        return RA629Output;
    }

    public void setRA629Output(RA629Output RA629Output) {
        this.RA629Output = RA629Output;
    }

	
    
	public List<RA629Occurs> getRA629ListOccurs() {
        return RA629ListOccurs;
    }

    public void setRA629ListOccurs(List<RA629Occurs> RA629ListOccurs) {
        this.RA629ListOccurs = RA629ListOccurs;
    }
	
	@Override
	public String toString() {
		return "{\"ra629RequestHeader\": " + RA629RequestHeader.toString()
				+ ", \"ra629Output\": " + RA629Output.toString()
				+ ", \"ra629ListOccurs\": " + RA629ListOccurs.toString()
				+", " +  super.toString() + "}";
	}
	
}

