package org.dnyanyog.controller;

import org.dnyanyog.dto.ClientRequest;
import org.dnyanyog.dto.ClientResponse;
import org.dnyanyog.services.ClientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;

@RestController
public class ClientController {
	
	@Autowired
	ClientService service;
	
	@PostMapping(path="/api/v1/client/add")
	public ClientResponse addClient(@RequestBody ClientRequest request) throws JsonMappingException, JsonProcessingException
	{
		return service.addClient(request);
	}
	
	
	@GetMapping(path="/api/v1/client/{clientId}")
	public ClientResponse getClient(@PathVariable String clientId)
	{
		return service.getClient(clientId);
	}
}
