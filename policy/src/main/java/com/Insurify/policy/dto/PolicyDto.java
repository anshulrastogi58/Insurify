package com.Insurify.policy.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.Insurify.policy.enums.InsuranceType;
import com.Insurify.policy.enums.PaymentFrequency;
import com.Insurify.policy.enums.PolicyStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PolicyDto {
	
	private long id;
	private String policyNumber;
	private PolicyStatus status;
	
	//participant information
	private Long userId;
	
	//coverage details
	private InsuranceType policyType;
	private Double coverageAmount;
	
	//policy financials
	private Double premiumAmount;
	private PaymentFrequency frequency;
	
	//timeline
	private Integer policyTenure;
	private LocalDate startDate;
	private LocalDate endDate;
	private LocalDateTime createdAt;

}
