package org.dnyanyog.services;

import java.time.LocalDate;
import java.util.Optional;

import org.dnyanyog.dto.ClientRequest;
import org.dnyanyog.entity.Client;
import org.dnyanyog.generator.CodeGenerator;
import org.dnyanyog.dto.ClientResponse;
import org.dnyanyog.dto.Legal_info;
import org.dnyanyog.repo.ClientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;


@Service
public class ClientService {

	@Autowired
	ClientRepository clientRepo;
	
	
	
	public ClientResponse addClient(ClientRequest request)  {
		
	    ClientResponse response = new ClientResponse();
	    
	    Client client = new Client();

	   

	     
	        
	        client.setEmail(request.getEmail());
	        client.setPhone(request.getPhone());
	        client.setLegal_info(request.getLegal_info());
	        client.setLegalBusinessName(request.getLegal_business_name());
	        client.setBusiness_type(request.getBusiness_type());
	        client.setCustomer_facing_business_name(request.getCustomer_facing_business_name());
	        client.setProfile(request.getProfile());
	        client.setContact_name(request.getContact_name());
	        client.setContact_info(request.getContact_info());
	        
	       String pan = request.getLegal_info().getPan();
	       String gst = request.getLegal_info().getGst();
	
	        

	        if(request.getPhone() == null || request.getPhone().isEmpty()|| request.getEmail() == null || request.getEmail().isEmpty() || request.getLegal_business_name()==null || request.getLegal_business_name().isEmpty() || request.getLegal_info()==null || request.getLegal_info().getGst() == null ||  request.getLegal_info().getPan() == null)
	        {
	        	response.setStatus("Failure");
	        	response.setCode("0001");
	        	response.setMessage("Incomplete Data Sent");
	        }
	        
	        else if(clientRepo.existsClientByEmail(request.getEmail()))
	        {
	        	response.setStatus("Failure");
	        	response.setCode("0002");
	        	response.setMessage("Client already exists with the given 'email'");
	        }
	        
	        else if(clientRepo.existsClientByPhone(request.getPhone()))
	        {
	        	response.setStatus("Failure");
	        	response.setCode("0003");
	        	response.setMessage("Client already exists with the given 'phone'");
	        	
	        }
	        
	        else if(clientRepo.existsClientByLegalBusinessName(request.getLegal_business_name()))
	        {
	        	
	        	response.setStatus("Failure");
	        	response.setCode("0004");
	        	response.setMessage("Client already exists with the given 'legal_business_name'");
	        	
	        }
	        
	        else if(clientRepo.countByPan(pan) > 0)
	        {
	        	
	        	response.setStatus("Failure");
	        	response.setCode("0005");
	        	response.setMessage("Client already exists with the given 'pan'");
	        }
	        
	        else if(clientRepo.countByGst(gst)>0)
	        {
	        	
	        	response.setStatus("Failure");
	        	response.setCode("0006");
	        	response.setMessage("Client already exists with the given 'gst'");
	        }
	        
	        else
	        {
	        	client.setClient_status("Boarded");
	        	
	        	LocalDate today = LocalDate.now();
	        	
	        	client.setCreated_date(today);
	        	

		        client.setClient_code(CodeGenerator.generateCode());
	        	
	        	
	        	
	        	
	        	client = clientRepo.save(client);
	        	
	        	
	        	response.setStatus("Success");
	        	response.setCode("0000");
	        	response.setMessage("Client onboarded successfully");
	        	response.setClientId(client.getClientId());
	        	
	        }
	        	
	    
	        

	        
	        
	        
	        
	       

	    return response;

		
	}
	
	public ClientResponse getClient(String clientId)
	{
		
		ClientResponse response = new ClientResponse();
		
		 Optional<Client> optionalClient = clientRepo.findByClientId(clientId);
		
	   if(optionalClient.isEmpty())
	   {
		   
		   response.setStatus("Failure");
		   response.setCode("0007");
		   response.setMessage("Client Not Found");
	   }
	   else
	   {
		   
		   Client client = optionalClient.get();
		   
		   
		   
		   response.setStatus("Success");
		   response.setCode("0000");
		   response.setMessage("Client Founded Successfully");
		   response.setClientId(clientId);
		   response.setClient_code(client.getClient_code());
		   response.setContact_name(client.getContact_name());
		   response.setClient_status(client.getClient_status());                                                     
		   response.setEmail(client.getEmail());
		   response.setPhone(client.getPhone());
		   response.setLegalBusinessName(client.getLegalBusinessName());
		   response.setBusiness_type(client.getBusiness_type());
		   response.setCustomer_facing_business_name(client.getCustomer_facing_business_name());
		   response.setProfile(client.getProfile());
		   response.setLegal_info(client.getLegal_info());
		   response.setContact_info(client.getContact_info());
		  
		   
		   
		  
	   }
	   
	   return response;
	

		
	}
	

}
