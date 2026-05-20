package com.Insurify.policy.dto;

import java.time.LocalDate;

import com.Insurify.policy.enums.InsuranceType;
import com.Insurify.policy.enums.PaymentFrequency;
import com.Insurify.policy.enums.PolicyStatus;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PolicyReqDto {
	
	private PolicyStatus status;
	
	private Long userId;
	
	private InsuranceType policyType;
	private Double coverageAmount;
	
	private Double premiumAmount;
	private PaymentFrequency frequency;
	
	private Integer policyTenure;
	private LocalDate startDate;
	
	

}
