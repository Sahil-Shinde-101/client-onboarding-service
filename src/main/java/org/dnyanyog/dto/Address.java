package org.dnyanyog.dto;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import jakarta.persistence.Embeddable;
import lombok.Data;

     
    @Component
	public class Address {
    	
	    
	    @Autowired
	    private Operation operation;
	    
	    @Autowired
	    private Registered registered;

	    public Operation getOperation() {
			return operation;
		}

		public void setOperation(Operation operation) {
			this.operation = operation;
		}

		public Registered getRegistered() {
			return registered;
		}

		public void setRegistered(Registered registered) {
			this.registered = registered;
		}


		
	    
	    
	   
		
	}



