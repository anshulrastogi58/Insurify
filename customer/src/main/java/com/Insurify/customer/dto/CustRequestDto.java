package com.Insurify.customer.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustRequestDto {
	@NotNull(message="{Name.cannot.be.null}")
	private String name;
	
	@NotNull(message = "{Age.cannot.be.null}")
	@Pattern(regexp="//d{10}")
	private Integer age;
	
	@Email
	private String email;
	
	private String password;

}
