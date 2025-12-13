package org.example.http.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.security.service.JwtBlacklistSecurityService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@Profile("dev-rest")
@RestController
@RequestMapping("/api/V1/logout")
@Tag(name = "Logout Controller REST", description = "Выход из системы")
public class LogoutControllerRest {

	private final JwtBlacklistSecurityService jwtBlacklistSecurityService;

	@PostMapping
	@Operation(summary = "Выход из системы")
	public ResponseEntity<Void> logout(@RequestHeader("Authorization") String authHeader) {
		if (authHeader != null && authHeader.startsWith("Bearer ")) {
			var token = authHeader.substring(7);
			jwtBlacklistSecurityService.blacklistToken(token);
		}
		return ResponseEntity.ok().build();
	}
}
