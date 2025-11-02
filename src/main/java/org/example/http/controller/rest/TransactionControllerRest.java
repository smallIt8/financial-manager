//package org.example.http.controller.rest;
//
//import io.swagger.v3.oas.annotations.Operation;
//import io.swagger.v3.oas.annotations.tags.Tag;
//import lombok.RequiredArgsConstructor;
//import org.example.model.dto.TransactionDto;
//import org.example.service.TransactionService;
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
//@RequestMapping("/api/V1/transactions")
//@Tag(name = "Transaction Controller REST", description = "Меню транзакций")
//public class TransactionControllerRest {
//
//	private final TransactionService transactionService;
//
//	@PostMapping()
//	@Operation(summary = "Добавить новую транзакцию", description = "Добавляет новую транзакцию")
//	public ResponseEntity<TransactionDto> add(@RequestBody @Validated TransactionDto transactionDto) {
//		return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.save(transactionDto));
//	}
//
//	//TODO пока батч удалил вообще, но коды как для примера пусть будут
////	@ApiResponses({
////			@ApiResponse(responseCode = "200", description = "Batch транзакций частично или полностью обработан"),
////			@ApiResponse(responseCode = "207", description = "Частичный успех"),
////			@ApiResponse(responseCode = "400", description = "Неверные данные"),
////	})
//
//	@GetMapping("/{transactionId}")
//	@Operation(summary = "Получить транзакцию пользователя по ID",
//			   description = "Возвращает транзакцию текущего пользователя по идентификатору")
//	public ResponseEntity<TransactionDto> findById(@PathVariable UUID transactionId) {
//		return ResponseEntity.ok(transactionService.findById(transactionId));
//	}
//
//	@GetMapping()
//	@Operation(summary = "Получить список транзакций пользователя",
//			   description = "Возвращает список транзакций текущего пользователя")
//	public ResponseEntity<List<TransactionDto>> findAll() {
//		return ResponseEntity.ok(transactionService.findAll());
//	}
//
//	@PutMapping("/{transactionId}")
//	@Operation(summary = "Обновить транзакцию пользователя по ID",
//			   description = "Обновляет транзакцию текущего пользователя по идентификатору")
//	public ResponseEntity<TransactionDto> update(@PathVariable UUID transactionId,
//												 @RequestBody @Validated TransactionDto transactionDto) {
//		return ResponseEntity.ok(transactionService.update(transactionDto));
//	}
//
//	@DeleteMapping("/{transactionId}")
//	@Operation(summary = "Удалить транзакцию пользователя по ID",
//			   description = "Удаляет транзакцию текущего пользователя по идентификатору")
//	public ResponseEntity<Void> delete(@RequestBody TransactionDto transactionDto) {
//		transactionService.delete(transactionDto);
//		return ResponseEntity.noContent().build();
//	}
//}
