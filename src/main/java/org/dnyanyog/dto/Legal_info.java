package org.dnyanyog.dto;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Data;

@Component
public class Legal_info {
  
    private String pan;
  
    private String gst;
    
    public Legal_info() {}

    public String getPan() {
		return pan;
	}

	public void setPan(String pan) {
		this.pan = pan;
	}

	public String getGst() {
		return gst;
	}

	public void setGst(String gst) {
		this.gst = gst;
	}

	
}

