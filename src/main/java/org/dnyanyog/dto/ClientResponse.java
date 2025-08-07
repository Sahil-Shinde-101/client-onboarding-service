package org.dnyanyog.dto;

import org.springframework.stereotype.Component;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@Component
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ClientResponse {

	private String status;
	
	private String message;
	
	private String code;
	
	private String clientId;
	
    private String client_status;
    
    private String client_code;
		
		
		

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
		
		public String getClient_code() {
			return client_code;
		}





		public void setClient_code(String client_code) {
			this.client_code = client_code;
		}
		
		
		


	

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





		public String getLegalBusinessName() {
			return legalBusinessName;
		}





		public void setLegalBusinessName(String legalBusinessName) {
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





	public String getStatus() {
		return status;
	}

	

	

	public String getCode() {
		return code;
	}





	public void setCode(String code) {
		this.code = code;
	}





	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	
	
}
