package com.Insurify.customer;

import static org.mockito.Mockito.verify;

import java.util.Optional;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import com.Insurify.customer.dto.CustRequestDto;
import com.Insurify.customer.dto.CustomerDto;
import com.Insurify.customer.exceptions.CustomerNotFoundException;
import com.Insurify.customer.model.Customer;
import com.Insurify.customer.model.UserRoles;
import com.Insurify.customer.model.Users;
import com.Insurify.customer.repository.CustomerRepository;
import com.Insurify.customer.repository.UserRepository;
import com.Insurify.customer.repository.UserRolesRepository;
import com.Insurify.customer.service.CustomerService;
import com.Insurify.customer.service.CustomerServiceImpl;

@SpringBootTest
class CustomerApplicationTests {
	
	
	@MockitoBean
	CustomerRepository custRepo;
	
	@MockitoBean
	UserRolesRepository roles;
	
	@MockitoBean
	UserRepository userRepo;
	
	@MockitoBean
	BCryptPasswordEncoder encoder;
	
	@Autowired
	CustomerService service;
	
	@Test
	public void validDisplayCustomerTest() throws CustomerNotFoundException {
		Customer customer = Customer.builder()
							.age(20)
							.customerId(1L)
							.email("abc@gmail.com")
							.name("ABC")
							.build();
		
		CustomerDto custDto = CustomerDto.builder()
								.age(20)
								.customerId(1L)
								.email("abc@gmail.com")
								.name("ABC")
								.build();
		
		Mockito.when(custRepo.findById(1L)).thenReturn(Optional.ofNullable(customer));
		
		CustomerDto actual = service.displayCustomer(1L);
		
		Assertions.assertEquals(custDto, actual);
		
	}
	
	@Test
	public void invalidDisplayCustomerTest() throws CustomerNotFoundException{
		Mockito.when(custRepo.findById(1L)).thenReturn(Optional.empty());
		
		CustomerNotFoundException actual = Assertions.assertThrows(CustomerNotFoundException.class, () -> service.displayCustomer(1L));
		Assertions.assertEquals("Customer Not found in the Records", actual.getMessage());
	}
	
	
	
	@Test
	public void validCreateCustomerTest() {
		
		
		CustRequestDto dto = CustRequestDto.builder()
						.age(45)
						.email("abc@gmail.com")
						.name("Abc")
						.password("Abc1234")
						.build();
		
		
		Customer savedCustomer = Customer.builder()
						.age(45)
						.email("abc@gmail.com")
						.name("Abc")
						.customerId(23L)
						.build();
		
		Mockito.when(encoder.encode("Abc1234")).thenReturn("encodedPassword");
		
		Mockito.when(custRepo.save(Mockito.any(Customer.class))).thenReturn(savedCustomer);
		
		Long custId = service.createCustomer(dto);
		
		Assertions.assertEquals(23, custId);
		
		verify(custRepo).save(service.convertToModel(dto));
		verify(roles).save(Mockito.any(UserRoles.class));
		verify(userRepo).save(Mockito.any(Users.class));
		
	}
	
	@Test
	public void createCustomerEncodingTest() {
		CustRequestDto dto = CustRequestDto.builder()
				.age(45)
				.email("abc@gmail.com")
				.name("Abc")
				.password("Abc1234")
				.build();


		Customer savedCustomer = Customer.builder()
				.age(45)
				.email("abc@gmail.com")
				.name("Abc")
				.customerId(23L)
				.build();
		
		
		Mockito.when(encoder.encode("Abc1234")).thenReturn("encodedPassword");
		Mockito.when(custRepo.save(Mockito.any(Customer.class))).thenReturn(savedCustomer);
		
		
		ArgumentCaptor<Users> captor = ArgumentCaptor.forClass(Users.class);
		
		service.createCustomer(dto);
		
		verify(userRepo).save(captor.capture());
		
		Users savedUser = captor.getValue();
		
		Assertions.assertEquals("encodedPassword",savedUser.getPassword());
		
	}
	
	
	

}
