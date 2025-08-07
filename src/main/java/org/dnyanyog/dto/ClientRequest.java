package org.dnyanyog.dto;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;

@Component
public class ClientRequest {
	
   private String client_status;
	
	
	private String email;
	
	
	private String phone;
	
	
	@JsonProperty("legal_business_name")
    private String legalBusinessName;

	private String business_type;
	

	private String customer_facing_business_name;
	

	private Profile profile;
	
   
	private Legal_info legal_info;
	
	
	private String contact_name;
	

	private Contact_info contact_info;
	


	public String getClient_status() {
		return client_status;
	}

	public void setClient_status(String client_status) {
		this.client_status = client_status;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getLegal_business_name() {
		return legalBusinessName;
	}

	public void setLegal_business_name(String legalBusinessName) {
		this.legalBusinessName = legalBusinessName;
	}

	public String getBusiness_type() {
		return business_type;
	}

	public void setBusiness_type(String business_type) {
		this.business_type = business_type;
	}

	public String getCustomer_facing_business_name() {
		return customer_facing_business_name;
	}

	public void setCustomer_facing_business_name(String customer_facing_business_name) {
		this.customer_facing_business_name = customer_facing_business_name;
	}

	public Profile getProfile() {
		return profile;
	}

	public void setProfile(Profile profile) {
		this.profile = profile;
	}

	

	public Legal_info getLegal_info() {
		return legal_info;
	}

	public void setLegal_info(Legal_info legal_info) {
		this.legal_info = legal_info;
	}

	public String getContact_name() {
		return contact_name;
	}

	public void setContact_name(String contact_name) {
		this.contact_name = contact_name;
	}

	public Contact_info getContact_info() {
		return contact_info;
	}

	public void setContact_info(Contact_info contact_info) {
		this.contact_info = contact_info;
	}


	
	
	

}
