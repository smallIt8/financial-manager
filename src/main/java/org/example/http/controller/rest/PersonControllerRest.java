package org.example.http.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.mapper.PersonMapper;
import org.example.model.dto.PersonDto;
import org.example.service.PersonService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@Profile("dev-rest")
@RestController
@RequestMapping("/api/V1/persons")
@Tag(name = "Person Controller REST", description = "Работа с пользователем")
public class PersonControllerRest {

	private final PersonService personService;
	private final PersonMapper personMapper;

	@GetMapping("/search-email")
	@Operation(summary = "Найти пользователя по email",
			description = "Возвращает данные пользователя по указанному email")
	public ResponseEntity<PersonDto> findByEmail(@RequestParam String email) {
		return ResponseEntity.ok(personMapper.mapEntityToDto(personService.findByEmail(email)));
	}

	@PutMapping
	@Operation(summary = "Обновить данные пользователя",
			description = "Обновляет данные текущего пользователя")
	public ResponseEntity<PersonDto> updatePerson(@RequestBody @Validated PersonDto currentPersonDto) {
		return ResponseEntity.ok(personService.update(currentPersonDto).orElseThrow());
	}

	@PutMapping("/update-password")
	@Operation(summary = "Обновить пароль пользователя",
			description = "Обновляет пароль текущего пользователя")
	public ResponseEntity<PersonDto> updatePassword(@RequestBody @Validated PersonDto currentPersonDto) {
		return ResponseEntity.ok(personService.updatePassword(currentPersonDto).orElseThrow());
	}

	@DeleteMapping
	@Operation(summary = "Удалить данные пользователя",
			description = "Удаляет данные текущего пользователя")
	public ResponseEntity<Void> delete() {
		personService.delete();
		return ResponseEntity.noContent().build();
	}
}
