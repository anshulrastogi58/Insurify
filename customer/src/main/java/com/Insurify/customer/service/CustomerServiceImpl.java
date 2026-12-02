package com.Insurify.customer.service;

import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.Insurify.customer.dto.CustRequestDto;
import com.Insurify.customer.dto.CustomerDto;
import com.Insurify.customer.exceptions.CustomerNotFoundException;
import com.Insurify.customer.model.Customer;
import com.Insurify.customer.model.UserRoles;
import com.Insurify.customer.model.Users;
import com.Insurify.customer.repository.CustomerRepository;
import com.Insurify.customer.repository.UserRepository;
import com.Insurify.customer.repository.UserRolesRepository;

@Service
public class CustomerServiceImpl implements CustomerService{
	
	@Autowired
	CustomerRepository custRepo;
	
	@Autowired
	UserRepository userRepo;
	
	@Autowired
	UserRolesRepository rolesRepo;
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	private static final Logger logger = LogManager.getLogger();

	
	
	@Override
	public CustomerDto displayCustomer(Long customerId) throws CustomerNotFoundException {
		
		Optional<Customer> customer = custRepo.findById(customerId);
		
		return convertToDto(customer.orElseThrow(() -> {
			logger.error("Failed to find customer in database for Id {}", customerId);
		return new CustomerNotFoundException("Customer Not found in the Records");
		}));
	}

	

	@Override
	public Long createCustomer(CustRequestDto details) {
		
		String email = details.getEmail();
		
		Users user = userRepo.save(Users.builder()
						.username(email)
						.password(encoder.encode(details.getPassword()))
						.enabled(true)
						.build());
		
		rolesRepo.save(UserRoles.builder()
							.users(user)
							.role("ROLE_CUSTOMER")
							.build());
		
		return custRepo.save(convertToModel(details)).getCustomerId();
	}
	
	

	@Override
	public Customer convertToModel(CustRequestDto details) {
		
		return Customer.builder()
				.age(details.getAge())
				.name(details.getName())
				.email(details.getEmail())
				.build();
	}
	
	@Override
	public CustomerDto convertToDto(Customer customer) {
		
		return CustomerDto.builder()
				.customerId(customer.getCustomerId())
				.name(customer.getName())
				.age(customer.getAge())
				.email(customer.getEmail())
				.build();
		
	}
	
	

}
