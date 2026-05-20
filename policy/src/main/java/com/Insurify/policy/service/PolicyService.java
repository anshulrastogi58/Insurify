package com.Insurify.policy.service;

import java.util.List;

import com.Insurify.policy.dto.PolicyDto;
import com.Insurify.policy.dto.PolicyReqDto;
import com.Insurify.policy.model.Policy;

public interface PolicyService {
	
	public List<PolicyDto> getAllPolicy();
	
	public PolicyDto getPolicy(Integer policyNumber);
	
	public List<PolicyDto> getPolicyByUserId(Integer userId);
	
	public PolicyDto toPolicyDto(Policy policy);
	
	public String createPolicy(PolicyReqDto policyReq);
	

}
