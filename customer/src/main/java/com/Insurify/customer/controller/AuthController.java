package com.Insurify.customer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Insurify.customer.dto.LogInRequest;
import com.Insurify.customer.dto.TokenResponse;
import com.Insurify.customer.service.TokenService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {
	
	private final AuthenticationManager authManager;
	
	private final TokenService tokenService;
	
	public AuthController(AuthenticationManager authManager,TokenService tokenService)
	{
		this.authManager = authManager;
		this.tokenService = tokenService;
	}
	
	@PostMapping( "/login")
	public ResponseEntity<TokenResponse> logIn(@Valid @RequestBody LogInRequest req){
		Authentication auth = authManager.authenticate(
								UsernamePasswordAuthenticationToken.unauthenticated(req.getEmail(), req.getPassword()));
		
		
		return ResponseEntity.ok(tokenService.issueAccessToken(auth));
	}

}
