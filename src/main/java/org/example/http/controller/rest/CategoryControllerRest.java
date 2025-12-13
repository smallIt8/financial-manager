package org.example.http.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.mapper.CategoryMapper;
import org.example.model.dto.CategoryDto;
import org.example.model.entity.CategoryType;
import org.example.model.entity.TransactionType;
import org.example.service.CategoryService;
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
@RequestMapping("/api/V1/categories")
@Tag(name = "Category Controller REST", description = "Работа с категориями")
public class CategoryControllerRest {

	private final CategoryService categoryService;
	private final CategoryMapper categoryMapper;

	@PostMapping
	@Operation(summary = "Добавить новую категорию", description = "Добавляет новую категорию")
	public ResponseEntity<CategoryDto> add(@RequestBody @Validated CategoryDto categoryDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.save(categoryDto));
	}

	@GetMapping("/{id}")
	@Operation(summary = "Получить категорию пользователя по ID",
			   description = "Возвращает категорию текущего пользователя по идентификатору")
	public ResponseEntity<CategoryDto> findById(@PathVariable UUID id) {
		return ResponseEntity.ok(categoryMapper.mapEntityToDto(categoryService.findById(id)));
	}

	@GetMapping
	@Operation(summary = "Получить список категорий пользователя",
			   description = "Возвращает список категорий текущего пользователя")
	public ResponseEntity<List<CategoryDto>> findAll() {
		return ResponseEntity.ok(categoryService.findAll());
	}

	@GetMapping("/expense")
	@Operation(summary = "Получить список категорий пользователя с типом 'EXPENSE'",
			description = "Возвращает список категорий текущего пользователя с типом 'EXPENSE'")
	public ResponseEntity<List<CategoryDto>> findByTypeExpense() {
		return ResponseEntity.ok(categoryService.findAllByCreatorAndExpenseType());
	}

	@GetMapping("/transactional-type/{type}")
	@Operation(summary = "Получить список категорий пользователя по типу транзакции",
			   description = "Возвращает список категорий текущего пользователя по типу транзакции")
	public ResponseEntity<List<CategoryDto>> findByTransactionalType(
			@Parameter(description = "Тип транзакции", required = true,
					   schema = @Schema(implementation = TransactionType.class))
			@PathVariable TransactionType type) {
		return ResponseEntity.ok(categoryService.findAllByCreatorAndType(CategoryType.convretToCategoryType(type)));
	}

	@PutMapping
	@Operation(summary = "Обновить категорию пользователя",
			   description = "Обновляет категорию текущего пользователя")
	public ResponseEntity<CategoryDto> update(@RequestBody @Validated CategoryDto categoryDto) {
		return ResponseEntity.ok(categoryService.update(categoryDto).orElseThrow());
	}

	@DeleteMapping
	@Operation(summary = "Удалить категорию пользователя",
			   description = "Удаляет категорию текущего пользователя")
	public ResponseEntity<Void> delete(@RequestBody CategoryDto categoryDto) {
		categoryService.delete(categoryDto);
		return ResponseEntity.noContent().build();
	}
}
