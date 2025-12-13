package org.example.http.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.PersonDto;
import org.example.security.model.dto.AuthRequestDto;
import org.example.security.model.dto.AuthResponseDto;
import org.example.security.service.JwtSecurityService;
import org.example.service.PersonService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@Profile("dev-rest")
@RestController
@RequestMapping("/api/V1/auth")
@Tag(name = "Auth Controller REST", description = "Регистрация и аутентификация пользователей")
public class AuthControllerRest {

	private final PersonService personService;
	private final AuthenticationManager authenticationManager;
	private final JwtSecurityService jwtSecurityService;

	@PostMapping("/login")
	@Operation(summary = "Аутентификация пользователя",
			description = "Получает имя пользователя и пароль из запроса, проверяет их и возвращает JWT-токен")
	public ResponseEntity<AuthResponseDto> login(@RequestBody @Validated AuthRequestDto authRequest) {
		var authentication = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(authRequest.userName(), authRequest.password()));
		SecurityContextHolder.getContext().setAuthentication(authentication);
		var jwt = jwtSecurityService.generateToken(authentication);
		return ResponseEntity.ok(new AuthResponseDto(jwt));
	}

	@PostMapping("/register")
	@Operation(summary = "Регистрация пользователя",
			description = "Создаёт нового пользователя и возвращает его данные")
	public ResponseEntity<PersonDto> registration(@RequestBody @Validated PersonDto personDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(personService.save(personDto));
	}
}
