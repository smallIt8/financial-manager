//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import jakarta.validation.constraints.Email;
//import jakarta.validation.constraints.NotBlank;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.FamilyDto;
//import org.example.model.dto.PersonDto;
//import org.example.model.entity.Family;
//import org.example.service.FamilyService;
//import org.springframework.context.annotation.Profile;
//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.validation.annotation.Validated;
//import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.UUID;
//
//import static org.example.exception.constant.message.ErrorMessageConstant.WARNING_EMAIL_NOT_NULL_MESSAGE;
//import static org.example.exception.constant.message.ErrorMessageConstant.WARNING_ENTER_EMAIL_MESSAGE;
//
//@RestController
//@Profile("dev-rest")
//@RequiredArgsConstructor
//@RequestMapping("/api/V1/families")
//@Tag(name = "Family Controller REST", description = "Меню семейных групп")
//public class FamilyControllerRest {
//
//	private final FamilyService familyService;
//
//	@PostMapping()
//	@Operation(summary = "Добавить новую семейную группу",
//			   description = "Добавляет новую семейную группу")
//	public ResponseEntity<FamilyDto> add(@RequestBody @Validated FamilyDto familyDto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(familyService.save(familyDto));
//	}
//
//	@DeleteMapping("/{familyId}/exit")
//	@Operation(summary = "Выйти из семейной группы по ID пользователя",
//			   description = """
//							 Выходит из семейной группы по идентификатору пользователя,
//							 если группа принадлежит пользователю,
//							 то удаляет группу и исключает всех участников из нее""")
//	public ResponseEntity<Void> exitFamily(@PathVariable UUID familyId, @RequestBody FamilyDto familyDto) {
//		familyService.exitFamily(familyDto);
//		return ResponseEntity.noContent().build();
//	}
//
//	@Validated
//	@PostMapping("/{familyId}/members")
//	@Operation(summary = "Добавить участника в семейную группу по email",
//			   description = """
//							 Добавляет нового участника по email в семейную группу,
//							 принадлежащую текущему пользователю""")
//	public ResponseEntity<Void> addMember(@PathVariable UUID familyId,
//										  @RequestParam
//										  @NotBlank(message = WARNING_EMAIL_NOT_NULL_MESSAGE)
//										  @Email(message = WARNING_ENTER_EMAIL_MESSAGE)
//										  String email,
//										  @RequestBody FamilyDto familyDto) {
//		familyService.addMember(email, familyDto);
//		return ResponseEntity.status(HttpStatus.CREATED).build();
//	}
//
//	@DeleteMapping("/{familyId}/members/{memberId}")
//	@Operation(summary = "Удалить из семейной группы участника по ID владельцем группы",
//			   description = "Исключает из семейной группы участника по идентификатору и только владельцем группы")
//	public ResponseEntity<Void> removeMember(@PathVariable UUID familyId,
//											 @PathVariable UUID memberId,
//											 @RequestBody PersonDto personDto,
//											 @RequestBody FamilyDto familyDto) {
//		familyService.removeMember(personDto, familyDto);
//		return ResponseEntity.noContent().build();
//	}
//
//	@GetMapping("/{familyId}")
//	@Operation(summary = "Получить семейную группу пользователя по ID",
//			   description = "Возвращает семейную группу текущего пользователя по идентификатору")
//	public ResponseEntity<FamilyDto> findById(@PathVariable UUID familyId) {
//		return ResponseEntity.ok(familyService.findById(familyId));
//	}
//
//	@GetMapping("/{familyId}/without-owner")
//	@Operation(summary = "Получить семейную группу пользователя по ID без проверки владельца",
//			   description = """
//								Возвращает семейную группу текущего пользователя по идентификатору
//								без проверки владельца""")
//	public ResponseEntity<Family> findByIdWithoutCheckingOwner(@PathVariable UUID familyId,
//															   @RequestBody FamilyDto familyDto) {
//		return ResponseEntity.ok(familyService.findByIdWithoutCheckingOwner(familyId));
//	}
//
//	@GetMapping()
//	@Operation(summary = "Получить список семейных групп пользователя",
//			   description = "Возвращает список семейных групп текущего пользователем")
//	public ResponseEntity<List<FamilyDto>> findAll() {
//		return ResponseEntity.ok(familyService.findAll());
//	}
//
//	@GetMapping("/{familyId}/joined")
//	@Operation(summary = "Получить список семейных групп, в которых состоит пользователь",
//			   description = "Возвращает список семейных групп, в которых состоит пользователь")
//	public ResponseEntity<List<FamilyDto>> findAllFamiliesPersonHasJoined(@PathVariable UUID familyId) {
//		return ResponseEntity.ok(familyService.findAllFamiliesByJoinedMember());
//	}
//
//	// тут все члены кроме вступившего findAllMembersExceptCurrent для удаления из группы, т.к. из своей группы я могу только выйти
//
//	@GetMapping("/{familyId}/members")
//	@Operation(summary = "Получить список участников семейной группы, исключая пользователя",
//			   description = "Возвращает список участников семейной группы, исключая текущего пользователя")
//	public ResponseEntity<List<PersonDto>> findMembersExceptCurrent(@PathVariable UUID familyId,
//																	@RequestBody FamilyDto familyDto) {
//		return ResponseEntity.ok(familyService.findAllMembersExceptCurrent(familyDto));
//	}
//
//	@PutMapping("/{familyId}")
//	@Operation(summary = "Обновить семейную группу пользователя по ID",
//			   description = "Обновляет семейную группу текущего пользователя по идентификатору")
//	public ResponseEntity<FamilyDto> update(@PathVariable UUID familyId, @RequestBody @Validated FamilyDto familyDto) {
//		return ResponseEntity.ok(familyService.update(familyDto));
//	}
//
//	@DeleteMapping("/{familyId}")
//	@Operation(summary = "Удалить семейную группу пользователя по ID",
//			   description = "Удаляет семейную группу текущего пользователя по идентификатору")
//	public ResponseEntity<Void> delete(@RequestBody FamilyDto familyDto) {
//		familyService.delete(familyDto);
//		return ResponseEntity.noContent().build();
//	}
//}
