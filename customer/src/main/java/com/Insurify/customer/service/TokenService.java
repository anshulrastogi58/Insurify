package com.Insurify.customer.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jose.jws.SignatureAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import com.Insurify.customer.dto.TokenResponse;
import com.Insurify.customer.repository.CustomerRepository;


@Service
public class TokenService {

	private final JwtEncoder encoder;
	
	private final CustomerRepository custRepo;
	
	private final String issuer, audience, keyId;
	
	private final Long ttlMinutes;
	
	public TokenService(JwtEncoder encoder, 
			CustomerRepository custRepo, 
			@Value("${jwt.issuer}")  String issuer, 
			@Value("${jwt.audience}") String audience, 
			@Value("${jwt.key-id}") String keyId, 
			@Value("${jwt.access-token-ttl-minutes}")Long ttlMinutes)
	{
		this.audience = audience;
		this.encoder = encoder;
		this.custRepo = custRepo;
		this.issuer = issuer;
		this.keyId = keyId;
		this.ttlMinutes = ttlMinutes;
	}
	
	
	public TokenResponse issueAccessToken(Authentication auth) {
		
		Instant now = Instant.now();
		
		List<String> roles = auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).toList();
		
		JwtClaimsSet.Builder claims = JwtClaimsSet.builder()
				.issuer(issuer)
				.subject(auth.getName())
				.audience(List.of(audience))
				.issuedAt(now)
				.expiresAt(now.plus(ttlMinutes, ChronoUnit.MINUTES))
				.id(UUID.randomUUID().toString())
				.claim("roles",roles);
		
		custRepo.findByEmail(auth.getName()).ifPresent(c -> claims.claim("customerId", c.getCustomerId()));
		
		JwsHeader header = JwsHeader.with(SignatureAlgorithm.RS256).keyId(keyId).build();
		
		String token = encoder.encode(JwtEncoderParameters.from(header,claims.build())).getTokenValue();
		
		return new TokenResponse(token,"Bearer",ttlMinutes * 60);
	}
}
