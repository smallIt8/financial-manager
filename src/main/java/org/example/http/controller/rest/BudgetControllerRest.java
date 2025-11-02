//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.BudgetDto;
//import org.example.service.BudgetService;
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
//import org.springframework.web.bind.annotation.RestController;
//
//import java.util.List;
//import java.util.UUID;
//
//@RestController
//@Profile("dev-rest")
//@RequiredArgsConstructor
//@RequestMapping("/api/V1/budgets")
//@Tag(name = "Budget Controller REST", description = "Меню бюджетов")
//public class BudgetControllerRest {
//
//	private final BudgetService budgetService;
//
//	@PostMapping
//	@Operation(summary = "Добавить новый бюджет", description = "Добавляет новый бюджет")
//	public ResponseEntity<BudgetDto> add(@RequestBody @Validated BudgetDto budgetDto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(budgetService.save(budgetDto));
//	}
//
//	@GetMapping("/{budgetId}")
//	@Operation(summary = "Получить бюджет пользователя по ID",
//			   description = "Возвращает бюджет текущего пользователя по идентификатору")
//	public ResponseEntity<BudgetDto> findById(@PathVariable UUID budgetId) {
//		return ResponseEntity.ok(budgetService.findById(budgetId));
//	}
//
//	@GetMapping
//	@Operation(summary = "Получить список бюджетов пользователя",
//			   description = "Возвращает список бюджетов текущего пользователя")
//	public ResponseEntity<List<BudgetDto>> findAll() {
//		return ResponseEntity.ok(budgetService.findAll());
//	}
//
//	@PutMapping("/{budgetId}")
//	@Operation(summary = "Обновить бюджет пользователя по ID",
//			   description = "Обновляет бюджет текущего пользователя по идентификатору")
//	public ResponseEntity<BudgetDto> update(@PathVariable UUID budgetId, @RequestBody @Validated BudgetDto budgetDto) {
//		return ResponseEntity.ok(budgetService.update(budgetDto));
//	}
//
//	@DeleteMapping("/{budgetId}")
//	@Operation(summary = "Удалить бюджет пользователя по ID",
//			   description = "Удаляет бюджет текущего пользователя по идентификатору")
//	public ResponseEntity<Void> delete(@RequestBody BudgetDto budgetDto) {
//		budgetService.delete(budgetDto);
//		return ResponseEntity.noContent().build();
//	}
//}
