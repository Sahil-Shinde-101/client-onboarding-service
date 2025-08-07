package org.dnyanyog.dto;

import org.springframework.stereotype.Component;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Component
public class Support {
	
    private String email;
	private String phone;
    private String policy_url;
	
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getPolicy_url() {
		return policy_url;
	}
	public void setPolicy_url(String policy_url) {
		this.policy_url = policy_url;
	}
	
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
}

