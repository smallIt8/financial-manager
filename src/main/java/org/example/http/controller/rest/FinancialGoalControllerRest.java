//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.FinancialGoalDto;
//import org.example.service.FinancialGoalService;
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
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.UUID;
//
//@RestController
//@RequestMapping("/api/V1/financial-goals")
//@RequiredArgsConstructor
//@Tag(name = "Financial Goal Controller REST", description = "Меню долгосрочных финансовых целей")
//public class FinancialGoalControllerRest {
//
//	private final FinancialGoalService financialGoalService;
//
//	@PostMapping()
//	@Operation(summary = "Добавить новую финансовую цель", description = "Добавляет новую финансовую цель")
//	public ResponseEntity<FinancialGoalDto> add(@RequestBody @Validated FinancialGoalDto financialGoalDto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(financialGoalService.save(financialGoalDto));
//	}
//
//	@GetMapping("/{financialGoalId}")
//	@Operation(summary = "Получить финансовую цель пользователя по ID",
//			   description = "Возвращает финансовую цель текущего пользователя по идентификатору")
//	public ResponseEntity<FinancialGoalDto> findById(@PathVariable UUID financialGoalId) {
//		return ResponseEntity.ok(financialGoalService.findById(financialGoalId));
//	}
//
//	@GetMapping()
//	@Operation(summary = "Получить список финансовых целей пользователя",
//			   description = "Получить список финансовых целей текущего пользователя")
//	public ResponseEntity<List<FinancialGoalDto>> findAll() {
//		return ResponseEntity.ok(financialGoalService.findAll());
//	}
//
//	@PutMapping("/{financialGoalId}") //
//	@Operation(summary = "Обновить финансовую цель пользователя по ID",
//			   description = "Обновляет финансовую цель текущего пользователя по идентификатору")
//	public ResponseEntity<FinancialGoalDto> update(@PathVariable UUID financialGoalId,
//												   @RequestBody @Validated FinancialGoalDto financialGoalDto) {
//		return ResponseEntity.ok(financialGoalService.update(financialGoalDto));
//	}
//
//	@DeleteMapping("/{financialGoalId}")
//	@Operation(summary = "Удалить финансовую цель пользователя по ID",
//			   description = "Удаляет финансовую цель текущего пользователя по идентификатору")
//	public ResponseEntity<Void> delete(@RequestBody FinancialGoalDto financialGoalDto) {
//		financialGoalService.delete(financialGoalDto);
//		return ResponseEntity.noContent().build();
//	}
//}
