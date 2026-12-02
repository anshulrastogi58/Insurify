package com.Insurify.customer.utility;

import java.io.IOException;
import java.io.InputStream;
import java.security.interfaces.RSAPrivateKey;
import java.security.interfaces.RSAPublicKey;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;
import org.springframework.security.converter.RsaKeyConverters;
import org.springframework.security.oauth2.core.DelegatingOAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.OAuth2TokenValidator;
import org.springframework.security.oauth2.core.OAuth2TokenValidatorResult;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtValidators;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtEncoder;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.jwk.JWKSet;
import com.nimbusds.jose.jwk.KeyUse;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jose.jwk.source.ImmutableJWKSet;

@Configuration
public class JwtConfig {
	
	@Value("${jwt.issuer}") private String issuer;
	
	@Value("${jwt.audience}") private String audience;
	
	@Value("${jwt.key-id}") private String keyId;
	
	@Bean
	RSAPrivateKey privateKey(@Value("${jwt.private-key}") Resource res) throws IOException {
		try (InputStream in = res.getInputStream())
				{return RsaKeyConverters.pkcs8().convert(in);}
		
	}
	
	@Bean
	RSAPublicKey publicKey(@Value("${jwt.public-key}") Resource res) throws IOException {
		try (InputStream in = res.getInputStream()) {return RsaKeyConverters.x509().convert(in);}
	}
	
	@Bean
	JWKSet jwkSet(RSAPublicKey publicKey) {
		return new JWKSet(new RSAKey.Builder(publicKey)
				.keyID(keyId).keyUse(KeyUse.SIGNATURE).algorithm(JWSAlgorithm.RS256).build());
	}
	
	@Bean
	JwtEncoder jwtEncoder(RSAPrivateKey priv, RSAPublicKey pub) {
		RSAKey jwk = new RSAKey.Builder(pub).privateKey(priv).keyID(keyId).build();
		return new NimbusJwtEncoder(new ImmutableJWKSet<>(new JWKSet(jwk)));
	}
	
	@Bean
	JwtDecoder jwtDecoder(RSAPublicKey pub) {
		NimbusJwtDecoder decoder = NimbusJwtDecoder.withPublicKey(pub).build();
		
		OAuth2TokenValidator<Jwt> audienceCheck = jwt -> 
			jwt.getAudience() != null && jwt.getAudience().contains(audience)? OAuth2TokenValidatorResult.success()
					:OAuth2TokenValidatorResult.failure(new OAuth2Error("invalid token","wrong audience", null));
			
		decoder.setJwtValidator(new DelegatingOAuth2TokenValidator<>(JwtValidators.createDefaultWithIssuer(issuer) ,audienceCheck));
		
		return decoder;
	}

}
