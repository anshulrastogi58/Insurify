package com.Insurify.customer.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
	
	@Id
	@Column(name ="customer_Id")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long customerId;
	
	@Email
	@NotBlank
	@Column(name = "email", unique = true, nullable = false)
	private String email;
	
	private String name;
	
	private Integer age;
	
	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "email", referencedColumnName = "username", updatable = false, insertable = false)
	@ToString.Exclude
	@EqualsAndHashCode.Exclude
	private Users user;
	
	

}
