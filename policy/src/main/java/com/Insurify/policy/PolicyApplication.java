package com.Insurify.policy;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.Insurify.policy.dto.PolicyReqDto;
import com.Insurify.policy.enums.InsuranceType;
import com.Insurify.policy.enums.PaymentFrequency;
import com.Insurify.policy.enums.PolicyStatus;
import com.Insurify.policy.service.PolicyService;

@SpringBootApplication
public class PolicyApplication implements CommandLineRunner {
	
	@Autowired
	PolicyService service;

	public static void main(String[] args) {
		SpringApplication.run(PolicyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		PolicyReqDto pol = PolicyReqDto.builder()
//				.policyTenure(24)
//				.policyType(InsuranceType.HOME)
//				.coverageAmount(1000000.0)
//				.frequency(PaymentFrequency.QUATERLY)
//				.premiumAmount(2000.0)
//				.startDate(LocalDate.now())
//				.status(PolicyStatus.PENDING)
//				.userId(23L)
//				.build();
//		
//		System.out.println(service.createPolicy(pol));
		
	}

}
