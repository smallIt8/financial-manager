package org.example.security.config;

import lombok.RequiredArgsConstructor;
import org.example.security.filter.rest.SecurityExceptionHandlingFilter;
import org.example.security.filter.rest.SecurityJwtAuthenticationFilter;
import org.example.security.service.PersonSecurityService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@RequiredArgsConstructor
@Profile("dev-rest")
@Configuration
public class SecurityConfigurationRest {

	private final PersonSecurityService personSecurityService;
	private final SecurityJwtAuthenticationFilter securityJwtAuthenticationFilter;
	private final SecurityExceptionHandlingFilter securityExceptionHandlingFilter;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer::disable)
				.authorizeHttpRequests(auth -> auth
						.requestMatchers(
								"/api/V1/auth/**",
								"/v3/api-docs/**",
								"/swagger-ui/**")
						.permitAll()
						.anyRequest().authenticated())
				.addFilterBefore(securityJwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class)
				.addFilterBefore(securityExceptionHandlingFilter, SecurityJwtAuthenticationFilter.class)
				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
				.httpBasic(AbstractHttpConfigurer::disable)
				.formLogin(AbstractHttpConfigurer::disable)
				.userDetailsService(personSecurityService)
				.build();
	}

	@Bean
	public AuthenticationManager authenticationManager(HttpSecurity http) throws Exception {
		var authBuilder = http
				.getSharedObject(AuthenticationManagerBuilder.class);
		authBuilder
				.userDetailsService(personSecurityService)
				.passwordEncoder(passwordEncoder());
		return authBuilder.build();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}
}
