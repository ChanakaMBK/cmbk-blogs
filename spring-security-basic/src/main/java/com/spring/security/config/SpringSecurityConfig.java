package com.spring.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;

/**
 * The Class SpringSecurityConfig.
 *
 * @author ChanakaKarunarathna
 */

@SuppressWarnings("deprecation")
@Configuration
public class SpringSecurityConfig extends WebSecurityConfigurerAdapter {

	@Override
	protected void configure(AuthenticationManagerBuilder auth) throws Exception {
		auth.inMemoryAuthentication().withUser("chanaka").password("abc123").roles("ADMIN");
		auth.inMemoryAuthentication().withUser("saumya").password("xyz123").roles("USER");
	}

	// This method is use for authenticate all the endpoints.
	// (Basic authentication for all endpoints)

	/*
	 * @Override protected void configure(HttpSecurity http) throws Exception {
	 * http.csrf().disable();
	 * http.authorizeRequests().anyRequest().fullyAuthenticated().and().httpBasic();
	 * }
	 */

	// This method is use for authenticate according to the endpoint URL.
	// (Basic authentication based on the URL))

	/*
	 * protected void configure(HttpSecurity http) throws Exception {
	 * http.csrf().disable();
	 * http.authorizeRequests().antMatchers("/rest/auth/**").fullyAuthenticated().
	 * and().httpBasic(); }
	 */

	// This method is use for authenticate according to the User Role.
	// (Basic authentication based on the User Role))
	protected void configure(HttpSecurity http) throws Exception {
		http.csrf().disable();
		http.authorizeRequests().antMatchers("/auth/**").hasAnyRole("ADMIN").anyRequest().fullyAuthenticated()
				.and().httpBasic();
	}

	@Bean
	public static NoOpPasswordEncoder passwordEncoder() {
		return (NoOpPasswordEncoder) NoOpPasswordEncoder.getInstance();
	}
}
