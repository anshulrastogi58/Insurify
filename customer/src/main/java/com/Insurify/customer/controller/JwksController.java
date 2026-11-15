package com.Insurify.customer.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;

import com.nimbusds.jose.jwk.JWKSet;

public class JwksController {
	
	private final JWKSet jwkSet;
	
	public JwksController(JWKSet jwkSet)
	{
		this.jwkSet= jwkSet;
	}

	
	@GetMapping("/.well-known/jwks.jason")
	public Map<String,Object> keys ()
	{
		return jwkSet.toJSONObject();
	}
}
