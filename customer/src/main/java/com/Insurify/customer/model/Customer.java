package com.Insurify.customer.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
	
	@Id
	@Column(name ="customer_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer customerId;
	
	private String email;
	
	private String name;
	
	private Integer age;
	
	

}
