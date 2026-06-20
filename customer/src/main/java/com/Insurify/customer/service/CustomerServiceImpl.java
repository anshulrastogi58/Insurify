package com.Insurify.customer.service;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Insurify.customer.dto.CustRequestDto;
import com.Insurify.customer.dto.CustomerDto;
import com.Insurify.customer.exceptions.CustomerNotFoundException;
import com.Insurify.customer.model.Customer;
import com.Insurify.customer.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	CustomerRepository custRepo;
	
	private static final Logger logger = LogManager.getLogger();

	
	
	@Override
	public CustomerDto displayCustomer(Integer customerId) throws CustomerNotFoundException {
		
		Optional<Customer> customer = custRepo.findById(customerId);
		
		return convertToDto(customer.orElseThrow(() -> {
			logger.error("Failed to find customer in database for Id {}", customerId);
		return new CustomerNotFoundException("Customer Not found in the Records");
		}));
	}

	

	@Override
	public Integer createCustomer(CustRequestDto details) {
		
		return custRepo.save(convertToModel(details)).getCustomerId();
	}
	
	

	@Override
	public Customer convertToModel(CustRequestDto details) {
		
		return Customer.builder()
				.age(details.getAge())
				.name(details.getName())
				.build();
	}
	
	@Override
	public CustomerDto convertToDto(Customer customer) {
		
		return CustomerDto.builder()
				.customerId(customer.getCustomerId())
				.name(customer.getName())
				.age(customer.getAge())
				.build();
		
	}
	
	

}
