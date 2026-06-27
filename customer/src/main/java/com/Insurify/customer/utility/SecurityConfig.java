package com.Insurify.customer.utility;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	DataSource datasource; 
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	@Bean
	public BCryptPasswordEncoder encoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http)
	{
		http.authorizeHttpRequests(authorize -> authorize
				.requestMatchers("/customers/create").permitAll()
				.requestMatchers("/customers/*").hasAnyRole("CUSTOMER")
				.anyRequest().authenticated())
		.httpBasic(Customizer.withDefaults())
		.formLogin(Customizer.withDefaults());
		
		http.csrf(csrf -> csrf.disable());
		
		return http.build();
	}
	
	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth)
	{
		auth.jdbcAuthentication()
		.dataSource(datasource)
		.passwordEncoder(encoder)
		.usersByUsernameQuery("Select username, password, enabled from users where username = ?")
		.authoritiesByUsernameQuery("Select username, role from user_roles where username = ?");
	}

}
