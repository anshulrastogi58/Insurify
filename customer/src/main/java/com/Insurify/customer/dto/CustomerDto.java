package com.Insurify.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDto {
	
private Integer customerId;

	private String email;
	
	private String name;
	
	private Integer age;

}
