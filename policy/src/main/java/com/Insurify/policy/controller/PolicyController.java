package com.Insurify.policy.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Insurify.policy.dto.PolicyDto;
import com.Insurify.policy.dto.PolicyReqDto;
import com.Insurify.policy.service.PolicyService;

@RestController
@RequestMapping(value = "/policy")
public class PolicyController {
	
	@Autowired
	private PolicyService service;
	
	private static final Logger logger = LoggerFactory.getLogger(PolicyController.class);
	
	
	//to get all the available policy
	@GetMapping(value = "/allPolicy")
	public ResponseEntity<List<PolicyDto>> getAllPolicy(){
		logger.info("Request for All Policies");
		return new ResponseEntity<List<PolicyDto>>(service.getAllPolicy(),HttpStatus.ACCEPTED);
	}
	
	
	//get the policy by entering last three digits of the policy Number
	@GetMapping(value = "/{policyNumber}")
	public ResponseEntity<PolicyDto> getPolicyByNumber(@PathVariable("policyNumber") Integer policyNumber, @AuthenticationPrincipal Jwt jwt)
	{	logger.info("Request for policy with id {}", policyNumber);
		PolicyDto dto = service.getPolicy(policyNumber);
		requireOwnerOrStaff(jwt, dto.getUserId());
		return new ResponseEntity<PolicyDto>(dto,HttpStatus.ACCEPTED);
	}
	
	
	//get all policies for a particular user
	@GetMapping(value = "/user/{userId}")
	public ResponseEntity<List<PolicyDto>> getPolicyByUser(@PathVariable("userId") Integer userId, @AuthenticationPrincipal Jwt jwt)
	{	logger.info("Request for policy for user id {}", userId);
		requireOwnerOrStaff(jwt, userId.longValue());
		return new ResponseEntity<List<PolicyDto>>(service.getPolicyByUserId(userId),HttpStatus.ACCEPTED);
	}

	
	private void requireOwnerOrStaff(Jwt jwt, Long ownerId) {
		List<String> roles = jwt.getClaimAsStringList("roles");
		boolean staff = roles != null && (roles.contains("ROLE_AGENT") || roles.contains("ROLE_ADMIN"));
		Number me = jwt.getClaim("customerId");
		boolean owner = me != null && ownerId != null && me.longValue() == ownerId;
		if (!staff && !owner) throw new AccessDeniedException("Forbidden");
		
	}


	//Request for new policy creation
	@PostMapping(value = "/create")
	public ResponseEntity<String> createPolicy(@RequestBody PolicyReqDto policyReq, @AuthenticationPrincipal Jwt jwt)
	{
		logger.info("Request for new Policy");
		requireOwnerOrStaff(jwt, policyReq.getUserId());
		return new ResponseEntity<String>(service.createPolicy(policyReq),HttpStatus.CREATED);
	}
}
