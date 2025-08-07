package org.dnyanyog.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Embedded;
import lombok.Data;

@Component
public class Contact_info {
    
	@Autowired
    private Chargeback chargeback;
    
	@Autowired
    private Support support;


    public Chargeback getChargeback() {
		return chargeback;
	}


	public void setChargeback(Chargeback chargeback) {
		this.chargeback = chargeback;
	}


	public Support getSupport() {
		return support;
	}


	public void setSupport(Support support) {
		this.support = support;
	}


	
}
