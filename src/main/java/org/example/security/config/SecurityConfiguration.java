package org.example.security.config;

import lombok.RequiredArgsConstructor;
import org.example.security.http.handler.mvc.MvcAuthenticationFailureHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@RequiredArgsConstructor
@Configuration
public class SecurityConfiguration {

	private final UserDetailsService personSecurityService;
	private final MvcAuthenticationFailureHandler mvcAuthenticationFailureHandler;

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
		return http
				.csrf(AbstractHttpConfigurer::disable)
				.authorizeHttpRequests(auth -> auth
						.requestMatchers(
								"/",
								"/api/V1/starts/registrations",
								"/WEB-INF/jsp/**")
						.permitAll()
						.anyRequest().authenticated())
//				.sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//				.oauth2ResourceServer(resourceServer -> resourceServer.jwt(
//						jwtConfigurer -> jwtConfigurer.jwtAuthenticationConverter(
//								keycloakAuthConverter())))
				.userDetailsService(personSecurityService)
				.formLogin(form -> form
						.usernameParameter("userName")
						.passwordParameter("password")
						.loginPage("/api/V1/starts/logins")
						.loginProcessingUrl("/api/V1/starts/logins")
						.defaultSuccessUrl("/api/V1/main-person", true)
						.failureHandler(mvcAuthenticationFailureHandler)
						.permitAll())
				.logout(logout -> logout
						.logoutUrl("/api/V1/logout")
						.logoutSuccessUrl("/api/V1/starts")
						.invalidateHttpSession(true)
						.deleteCookies("JSESSIONID", "remember-me"))
				.rememberMe(remember -> remember
						.key("IliyaLukyanov")
						.tokenValiditySeconds(2 * 24 * 60 * 60)
						.rememberMeParameter("remember-me"))
				.build();
	}

//	private Converter<Jwt,? extends AbstractAuthenticationToken> keycloakAuthConverter() {
//		return null;
//	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return PasswordEncoderFactories.createDelegatingPasswordEncoder();
	}
}
