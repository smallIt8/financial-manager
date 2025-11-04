package org.example.config;

import org.example.security.context.SecurityPersonContext;
import org.mockito.Mockito;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class TestSecurityPersonContextConfig {

	@Bean
	public SecurityPersonContext securityPersonContext() {
		return Mockito.mock(SecurityPersonContext.class);
	}
}
