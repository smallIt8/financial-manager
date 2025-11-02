//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.PersonDto;
//import org.example.service.PersonService;
//import org.springframework.context.annotation.Profile;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.UUID;
//
//@RestController
//@Profile("dev-rest")
//@RequiredArgsConstructor
//@RequestMapping("/api/V1/persons")
//@Tag(name = "Person Controller REST", description = "Кабинет пользователя")
//public class PersonControllerRest {
//
//	private final PersonService personService;
//
//	@PutMapping("/{personId}")
//	@Operation(summary = "Обновить пользователя по ID",
//			description = "Обновляет текущего пользователя по идентификатору")
//	public ResponseEntity<PersonDto> updatePerson(@PathVariable UUID personId,
//												  @RequestBody @Validated PersonDto currentPersonDto) {
//		return ResponseEntity.ok(personService.update(currentPersonDto));
//	}
//
//	@PutMapping("/{personId}/update-password")
//	@Operation(summary = "Обновить пароль пользователя по ID",
//			description = "Обновляет пароль текущего пользователя по идентификатору")
//	public String updatePassword(@PathVariable UUID personId,
//								 @RequestBody @Validated PersonDto currentPersonDto) {
//		return ResponseEntity.ok(personService.updatePassword(currentPersonDto));
//	}
//
//	@PostMapping("/{personId}")
//	@Operation(summary = "Удалить пользователя по ID",
//			description = "Удаляет текущего пользователя по идентификатору")
//	public ResponseEntity<Void> delete(@RequestBody PersonDto currentPersonDto) {
//		personService.delete(currentPersonDto);
//		return ResponseEntity.noContent().build();
//	}
//}
