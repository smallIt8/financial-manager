package org.example.http.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.mapper.BudgetMapper;
import org.example.model.dto.BudgetDto;
import org.example.service.BudgetService;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Profile("dev-rest")
@RestController
@RequestMapping("/api/V1/budgets")
@Tag(name = "Budget Controller REST", description = "Работа с бюджетами")
public class BudgetControllerRest {

	private final BudgetService budgetService;
	private final BudgetMapper budgetMapper;

	@PostMapping
	@Operation(summary = "Добавить новый бюджет", description = "Добавляет новый бюджет")
	public ResponseEntity<BudgetDto> add(@RequestBody @Validated BudgetDto budgetDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(budgetService.save(budgetDto));
	}

	@GetMapping("/{id}")
	@Operation(summary = "Получить бюджет пользователя по ID",
			   description = "Возвращает бюджет текущего пользователя по идентификатору")
	public ResponseEntity<BudgetDto> findById(@PathVariable UUID id) {
		return ResponseEntity.ok(budgetMapper.mapEntityToDto(budgetService.findById(id)));
	}

	@GetMapping
	@Operation(summary = "Получить список бюджетов пользователя",
			   description = "Возвращает список бюджетов текущего пользователя")
	public ResponseEntity<List<BudgetDto>> findAll() {
		return ResponseEntity.ok(budgetService.findAll());
	}

	@PutMapping
	@Operation(summary = "Обновить бюджет пользователя",
			   description = "Обновляет бюджет текущего пользователя")
	public ResponseEntity<BudgetDto> update(@RequestBody @Validated BudgetDto budgetDto) {
		return ResponseEntity.ok(budgetService.update(budgetDto).orElseThrow());
	}

	@DeleteMapping
	@Operation(summary = "Удалить бюджет пользователя",
			   description = "Удаляет бюджет текущего пользователя")
	public ResponseEntity<Void> delete(@RequestBody BudgetDto budgetDto) {
		budgetService.delete(budgetDto);
		return ResponseEntity.noContent().build();
	}
}
