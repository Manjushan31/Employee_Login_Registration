package com.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.demo.service.CustomerService;

@Configuration  //this class will act  as a configuration 
@EnableWebSecurity //to enable the security configuration
public class AppSecurityConfig {
	@Autowired
	private CustomerService service;
	//password encrypt
	@Bean 
	public BCryptPasswordEncoder pwdEncoder() {
		return new BCryptPasswordEncoder();
	}
	
	// to load the details of customer from service and encryption data
	@Bean
	public DaoAuthenticationProvider authprovider() {
		DaoAuthenticationProvider authProvider =new DaoAuthenticationProvider(service);
		authProvider.setPasswordEncoder(pwdEncoder());
		return authProvider;
	}
	//create Authentication  Manager
	@Bean
	public AuthenticationManager authManager(AuthenticationConfiguration config) {
		return config.getAuthenticationManager();
	}
	
	
	//filtering the request
	@Bean
	public SecurityFilterChain security(HttpSecurity http) {
		http.authorizeHttpRequests((req)->{
			req.requestMatchers("/register","/login")
				.permitAll()
				.anyRequest()
				.authenticated();
		}
				);
		return http.csrf(csrf->csrf.disable()).build();
	}
	

}
