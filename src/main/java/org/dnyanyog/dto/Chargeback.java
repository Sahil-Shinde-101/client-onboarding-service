package org.dnyanyog.dto;

import org.springframework.stereotype.Component;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Component
public class Chargeback {
	
	private String email;
	
    public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	
}
