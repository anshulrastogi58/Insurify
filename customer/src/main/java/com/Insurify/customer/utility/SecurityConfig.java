package com.Insurify.customer.utility;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	
	@Autowired
	DataSource datasource; 
	
	@Autowired
	BCryptPasswordEncoder encoder;
	
	@Bean
	public UserDetailsService userDetailsService()
	{
		JdbcUserDetailsManager manager = new JdbcUserDetailsManager(datasource);
		
		manager.setUsersByUsernameQuery("Select username, password, enabled from users Where username = ?");
		
		manager.setAuthoritiesByUsernameQuery("Select username, role From user_roles where username =?");
		
		return manager;
	}
	
	@Bean
	public AuthenticationProvider authenticationProvider()
	{
		DaoAuthenticationProvider provider = new DaoAuthenticationProvider(userDetailsService());
		
		provider.setPasswordEncoder(encoder);
		
		return provider;
		
		
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration)
	{
		return configuration.getAuthenticationManager();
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
	
	
	

}
