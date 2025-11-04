package org.example.http.controller.rest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.example.mapper.TransactionMapper;
import org.example.model.dto.TransactionDto;
import org.example.service.TransactionService;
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
@RequestMapping("/api/V1/transactions")
@Tag(name = "Transaction Controller REST", description = "Работа с транзакциями")
public class TransactionControllerRest {

	private final TransactionService transactionService;
	private final TransactionMapper transactionMapper;

	@PostMapping
	@Operation(summary = "Добавить новую транзакцию", description = "Добавляет новую транзакцию")
	public ResponseEntity<TransactionDto> add(@RequestBody @Validated TransactionDto transactionDto) {
		return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.save(transactionDto));
	}

	@GetMapping("/{id}")
	@Operation(summary = "Получить транзакцию пользователя по ID",
			   description = "Возвращает транзакцию текущего пользователя по идентификатору")
	public ResponseEntity<TransactionDto> findById(@PathVariable UUID id) {
		return ResponseEntity.ok(transactionMapper.mapEntityToDto(transactionService.findById(id)));
	}

	@GetMapping
	@Operation(summary = "Получить список транзакций пользователя",
			   description = "Возвращает список транзакций текущего пользователя")
	public ResponseEntity<List<TransactionDto>> findAll() {
		return ResponseEntity.ok(transactionService.findAll());
	}

	@PutMapping
	@Operation(summary = "Обновить транзакцию пользователя",
			   description = "Обновляет транзакцию текущего пользователя")
	public ResponseEntity<TransactionDto> update(@RequestBody @Validated TransactionDto transactionDto) {
		return ResponseEntity.ok(transactionService.update(transactionDto).orElseThrow());
	}

	@DeleteMapping
	@Operation(summary = "Удалить транзакцию пользователя",
			   description = "Удаляет транзакцию текущего пользователя")
	public ResponseEntity<Void> delete(@RequestBody TransactionDto transactionDto) {
		transactionService.delete(transactionDto);
		return ResponseEntity.noContent().build();
	}
}
