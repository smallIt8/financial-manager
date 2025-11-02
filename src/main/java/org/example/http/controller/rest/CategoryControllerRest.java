//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.Parameter;
//import io.swagger.v3.oas.annotations.media.Schema;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.CategoryDto;
//import org.example.model.entity.CategoryType;
//import org.example.model.entity.TransactionType;
//import org.example.service.CategoryService;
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
//@RequestMapping("/api/V1/categories")
//@Tag(name = "Category Controller REST", description = "Меню категорий")
//public class CategoryControllerRest {
//
//	private final CategoryService categoryService;
//
//	@PostMapping()
//	@Operation(summary = "Добавить новую категорию", description = "Добавляет новую категорию")
//	public ResponseEntity<CategoryDto> add(@RequestBody @Validated CategoryDto categoryDto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(categoryService.save(categoryDto));
//	}
//
//	@GetMapping("/{categoryId}")
//	@Operation(summary = "Получить категорию пользователя по ID",
//			   description = "Возвращает категорию текущего пользователя по идентификатору")
//	public ResponseEntity<CategoryDto> findById(@PathVariable UUID categoryId) {
//		return ResponseEntity.ok(categoryService.findById(categoryId));
//	}
//
//	@GetMapping()
//	@Operation(summary = "Получить список категорий пользователя",
//			   description = "Возвращает список категорий текущего пользователя")
//	public ResponseEntity<List<CategoryDto>> findAll() {
//		return ResponseEntity.ok(categoryService.findAll());
//	}
//
//	@GetMapping("")
//	@Operation(summary = "Получить список категорий пользователя с типом 'EXPENSE'",
//			description = "Возвращает список категорий текущего пользователя с типом 'EXPENSE'")
//	public ResponseEntity<List<CategoryDto>> findByTypeExpense() {
//		return ResponseEntity.ok(categoryService.findAllByCreatorAndExpenseType());
//	}
//
//	@GetMapping("/{type}")
//	@Operation(summary = "Получить список категорий пользователя по типу транзакции",
//			   description = "Возвращает список категорий текущего пользователя по типу транзакции")
//	public ResponseEntity<List<CategoryDto>> findByType(
//			@Parameter(description = "Тип транзакции", required = true,
//					   schema = @Schema(implementation = TransactionType.class))
//			@PathVariable TransactionType type) {
//		return ResponseEntity.ok(
//				categoryService.findAllByCreatorAndType(CategoryType.fromTransactionType(type)));
//	}
//
//	@PutMapping("/{categoryId}")
//	@Operation(summary = "Обновить категорию пользователя по ID",
//			   description = "Обновляет категорию текущего пользователя по идентификатору")
//	public ResponseEntity<CategoryDto> update(@PathVariable UUID categoryId,
//											  @RequestBody @Validated CategoryDto categoryDto) {
//		return ResponseEntity.ok(categoryService.update(categoryDto));
//	}
//
//	@DeleteMapping("/{categoryId}")
//	@Operation(summary = "Удалить категорию пользователя по ID",
//			   description = "Удаляет категорию текущего пользователя по идентификатору")
//	public ResponseEntity<Void> delete(@RequestBody CategoryDto categoryDto) {
//		categoryService.delete(categoryDto);
//		return ResponseEntity.noContent().build();
//	}
//}
