package com.Insurify.policy.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.Insurify.policy.enums.InsuranceType;
import com.Insurify.policy.enums.PaymentFrequency;
import com.Insurify.policy.enums.PolicyStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "policy")
public class Policy {
	
	public static Long policyCount = 001L;
	
	//policy identification and metadata
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column(name = "policy_number")
	private String policyNumber;
	@Enumerated(EnumType.STRING)
	@Column(name = "policy_status")
	private PolicyStatus status;
	
	//participant information
	@Column(name = "user_id")
	private Long userId;
	
	//coverage details
	@Enumerated(EnumType.STRING)
	@Column(name = "policy_type")
	private InsuranceType policyType;
	@Column(name = "coverage_amount")
	private Double coverageAmount;
	
	//policy financial
	@Column(name = "premium_amount")
	private Double premiumAmount;
	@Enumerated(EnumType.STRING)
	@Column(name = "frequency")
	private PaymentFrequency frequency;
	
	//timeline
	@Column(name = "policy_tenure")
	private Integer policyTenure;
	@Column(name = "start_date")
	private LocalDate startDate;
	@Column(name = "end_date")
	private LocalDate endDate;
	@Column(name = "created_at")
	private LocalDateTime createdAt;
	

}
