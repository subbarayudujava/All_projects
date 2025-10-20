package com.nt.configaration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import lombok.SneakyThrows;

@Configuration
@EnableWebSecurity
public class ConfigartionSecurity {

	@Bean
	@SneakyThrows

	public SecurityFilterChain security(HttpSecurity http) {
		http.authorizeHttpRequests((req) -> req.requestMatchers("/contract", "/welcome")// any req comes in like
																						// contract security not requed
																						// other request security requed
				.permitAll().anyRequest().authenticated()).httpBasic(Customizer.withDefaults())
				.formLogin(Customizer.withDefaults());
		return http.build();
	}

	@Bean//in real time we are not using  user login data creditions  so that we don't use
	public InMemoryUserDetailsManager userDetails() {
		UserDetails userDetails1 = User.withDefaultPasswordEncoder().username("raju").password("raju@123").build();
		UserDetails userDetails2 = User.withDefaultPasswordEncoder().username("ravi").password("ravi@123").build();
		UserDetails userDetails3 = User.withDefaultPasswordEncoder().username("rakesh").password("rakesh@123").build();
		return new InMemoryUserDetailsManager(userDetails1, userDetails2, userDetails3);
	}
}
