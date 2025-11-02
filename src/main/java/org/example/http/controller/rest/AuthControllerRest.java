//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.PersonDto;
//import org.example.service.PersonService;
//import org.springframework.context.annotation.Profile;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//@Profile("dev-rest")
//@RequiredArgsConstructor
//@RequestMapping("/api/V1/auth")
//@Tag(name = "Auth Controller REST", description = "Регистрация и аутентификация пользователей")
//public class AuthControllerRest {
//
//	private final PersonService personService;
//
//	@PostMapping("/register")
//	@Operation(summary = "Регистрация пользователя",
//			description = "Создаёт нового пользователя и возвращает его данные")
//	public ResponseEntity<PersonDto> registration(@RequestBody @Validated PersonDto personDto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(personService.save(personDto));
//	}
//}
