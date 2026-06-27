package com.Insurify.customer.service;

import com.Insurify.customer.dto.CustRequestDto;
import com.Insurify.customer.dto.CustomerDto;
import com.Insurify.customer.exceptions.CustomerNotFoundException;
import com.Insurify.customer.model.Customer;

public interface CustomerService {
	
	
	public CustomerDto convertToDto(Customer customer);
	
	public CustomerDto displayCustomer(Integer customerId) throws CustomerNotFoundException;
	
	public Integer createCustomer(CustRequestDto details);
	
	public Customer convertToModel(CustRequestDto details);

}
