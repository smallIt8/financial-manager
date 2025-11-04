package org.example.http.handler.rest;

import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityException;
import org.example.exception.EntityIllegalArgumentException;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.exception.ErrorInfo;
import org.springframework.context.annotation.Profile;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ENTRY_VALIDATION_FIELD_DTO_MESSAGE;

@Slf4j
@Profile("dev-rest")
@RestControllerAdvice(basePackages = "org.example.http.controller.rest")
public class RestControllerExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorInfo> handleValidationDtoException(MethodArgumentNotValidException exception) {
		Map<String, List<String>> errors = exception.getBindingResult()
													.getFieldErrors()
													.stream()
													.collect(Collectors.groupingBy(
															FieldError::getField,
															Collectors.mapping(
																	DefaultMessageSourceResolvable::getDefaultMessage,
																	Collectors.toList()
															)
													));
		log.error("Ошибки валидации DTO: '{}'", errors, exception);
		return ResponseEntity.badRequest().body(ErrorInfo.builder()
														 .message(ERROR_ENTRY_VALIDATION_FIELD_DTO_MESSAGE)
														 .errorCode(HttpStatus.BAD_REQUEST.value())
														 .exception(exception.getClass().getSimpleName())
														 .errors(errors)
														 .build());
	}

	@ExceptionHandler(EntityException.class)
	public ResponseEntity<ErrorInfo> handleServiceException(EntityException exception) {
		var status = switch (exception) {
			case EntityNotFoundException ignored -> HttpStatus.NOT_FOUND;
			case EntityIllegalArgumentException ignored -> HttpStatus.BAD_REQUEST;
			case EntitySecurityException ignored -> HttpStatus.FORBIDDEN;
			default -> HttpStatus.INTERNAL_SERVER_ERROR;
		};
		log.error("Обработчик ошибок сервиса: '{}'", exception.getMessage(), exception);
		return ResponseEntity.status(status).body(ErrorInfo.builder()
														   .message(exception.getMessage())
														   .errorCode(status.value())
														   .exception(exception.getClass().getSimpleName())
														   .build());
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorInfo> handleGlobalException(Exception exception) {
		log.error("Необработанные исключение: '{}'", exception.getMessage(), exception);
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
							 .body(ErrorInfo.builder()
											.message(exception.getMessage())
											.errorCode(HttpStatus.INTERNAL_SERVER_ERROR.value())
											.exception(exception.getClass().getSimpleName())
											.build());
	}
}
