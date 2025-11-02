//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import org.springframework.context.annotation.Profile;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@Profile("dev-mvc")
//@RequestMapping("/api/V1/auth")
//@Tag(name = "Logout Controller REST", description = "Выход из системы")
//public class LogoutControllerRest {
//
//	@PostMapping("/logout")
//	@Operation(summary = "Выход из системы")
//	public ResponseEntity<Void> logout() {
//		return ResponseEntity.ok().build();
//	}
//}
