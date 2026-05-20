package com.Insurify.policy.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Insurify.policy.dto.PolicyDto;
import com.Insurify.policy.dto.PolicyReqDto;
import com.Insurify.policy.model.Policy;
import com.Insurify.policy.repository.PolicyRepository;

@Service
public class PolicyServiceImpl implements PolicyService {
	
	@Autowired
	PolicyRepository policyRepo;
	
	private static final Logger logger = LoggerFactory.getLogger(PolicyServiceImpl.class);

	
	//Fetch All created Policies
	
	@Override
	public List<PolicyDto> getAllPolicy() {
		logger.info("Getting All Policies");
		
		List<Policy> policyList = policyRepo.findAll();
		
		logger.info("Fetched All Policies");
		return policyList.stream()
				.map(policy -> toPolicyDto(policy))
				.collect(Collectors.toList());
	}
	
	
	
	
	//Find a policy by policy number
	
	@Override
	public PolicyDto getPolicy(Integer policyNumber) {
		logger.info("Getting results for policy id {}", policyNumber);
		return toPolicyDto(policyRepo.findById(policyNumber).get());
	}
	
	
	
	
	// Find all policy for a user
	@Override
	public List<PolicyDto> getPolicyByUserId(Integer userId) {
		logger.info("Getting policies for user id {}", userId);
		List<Policy> policyList = policyRepo.findByUserId(userId);
		logger.info("Fetched policies for user id {}", userId);
		return policyList.stream()
				.map(policy -> toPolicyDto(policy))
				.collect(Collectors.toList());
	}
	
	
	
	
	//Create a new Policy
	@Override
	public String createPolicy(PolicyReqDto policyReq) {
		logger.info("Creating New Policy");
		String type = new String();
		
		switch(policyReq.getPolicyType())
		{
		case AUTO:
			type = "AU";
			break;
		case LIFE:
			type = "LI";
			break;
		case HEALTH:
			type = "HE";
			break;
		case HOME:
			type = "HO";
			break;
		}
		
		String policyNumber = "POL-"+ type + "-" + Policy.policyCount++;
		
		Policy policy = Policy.builder()
				.status(policyReq.getStatus())
				.userId(policyReq.getUserId())
				.policyType(policyReq.getPolicyType())
				.premiumAmount(policyReq.getPremiumAmount())
				.frequency(policyReq.getFrequency())
				.policyTenure(policyReq.getPolicyTenure())
				.startDate(policyReq.getStartDate())
				.policyNumber(policyNumber)
				.endDate(policyReq.getStartDate().plusMonths(policyReq.getPolicyTenure()))
				.createdAt(LocalDateTime.now())
				.coverageAmount(policyReq.getCoverageAmount())
				.build();
		policyRepo.save(policy);
		
		return "Policy is created successfully. Your Policy Number is "+ policyNumber ;
	}
	
	
	
	
	
	//converting policy to policyDto
	@Override
	public PolicyDto toPolicyDto(Policy policy) {
		
		PolicyDto policyDto = PolicyDto.builder()
				.id(policy.getId())
				.policyNumber(policy.getPolicyNumber())
				.status(policy.getStatus())
				.userId(policy.getUserId())
				.policyType(policy.getPolicyType())
				.coverageAmount(policy.getCoverageAmount())
				.policyTenure(policy.getPolicyTenure())
				.startDate(policy.getStartDate())
				.endDate(policy.getEndDate())
				.createdAt(policy.getCreatedAt())
				.premiumAmount(policy.getPremiumAmount())
				.frequency(policy.getFrequency())
				.build();
		return  policyDto;
	}




	

}
