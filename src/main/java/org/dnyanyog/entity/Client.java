package org.dnyanyog.entity;

import java.time.LocalDate;

import org.dnyanyog.dto.Chargeback;
import org.dnyanyog.dto.Contact_info;
import org.dnyanyog.dto.Legal_info;
import org.dnyanyog.dto.Profile;
import org.dnyanyog.dto.Support;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "clients", uniqueConstraints = {
	    @UniqueConstraint(columnNames = {"email", "phone", "legal_business_name", "legal_info"})
	})
public class Client {
	

	@GeneratedValue(generator = "clint-code")
    @GenericGenerator(name = "client-code", strategy = "org.dnyanyog.generator.CodeGenerator")
	@Column
	private String client_code;
	
	@Id
	@GeneratedValue(generator="client-id")
	@GenericGenerator(name="client-id",strategy = "org.dnyanyog.generator.IdGenerator")
	@Column(name="client_id")
	private String clientId;
	
	@Column
	private String client_status;
	
	@Column
	private String email;
	
	@Column
	private String phone;
	
	@Column(name="legal_business_name")
	private String legalBusinessName;
	
	@Column
	private String business_type;
	
	@Column
	private String customer_facing_business_name;
	
	 @JdbcTypeCode(SqlTypes.JSON)
	@Column
	private Profile profile;
	
	 @JdbcTypeCode(SqlTypes.JSON)
	@Column
	private Legal_info legal_info;
	
	@Column
	private String contact_name;
	
	 @JdbcTypeCode(SqlTypes.JSON)
	@Column
	private Contact_info contact_info;
	 
	 
	@Column 
    private LocalDate created_date;
	
	
   
	

	public LocalDate getCreated_date() {
		return created_date;
	}

	public void setCreated_date(LocalDate created_date) {
		this.created_date = created_date;
	}

	public String getClient_code() {
		return client_code;
	}

	public void setClient_code(String client_code) {
		this.client_code = client_code;
	}

	

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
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

	public Legal_info getLegal_info() {
		return legal_info;
	}

	public void setLegal_info(Legal_info legal_info) {
		this.legal_info = legal_info;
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
	
	public Client() {
		
	}


	

	

}


