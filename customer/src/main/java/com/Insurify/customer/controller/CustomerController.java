package com.Insurify.customer.controller;

import java.nio.file.AccessDeniedException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.web.bind.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Insurify.customer.dto.CustRequestDto;
import com.Insurify.customer.dto.CustomerDto;
import com.Insurify.customer.exceptions.CustomerNotFoundException;
import com.Insurify.customer.service.CustomerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/customers")
@Validated
public class CustomerController {
	
	@Autowired
	CustomerService custService;
	
	@GetMapping(value = "/{customerId}")
	public ResponseEntity<CustomerDto> displayCustomer(@PathVariable ("customerId" )Integer customerId, @org.springframework.security.core.annotation.AuthenticationPrincipal Jwt jwt) throws CustomerNotFoundException, AccessDeniedException
	{
		Number mine = jwt.getClaim("customerId");
		if(mine == null || mine.intValue() != customerId)
		{
			throw new AccessDeniedException("You can only view your own record");//becomes 403
		}
		return new ResponseEntity<CustomerDto>(custService.displayCustomer(customerId), HttpStatus.OK);
	}
	
	@PostMapping(value = "/create")
	public ResponseEntity<Integer> createCustomer(@Valid @RequestBody CustRequestDto details )
	{
		return new ResponseEntity<Integer>(custService.createCustomer(details), HttpStatus.CREATED);
	}
	

}
