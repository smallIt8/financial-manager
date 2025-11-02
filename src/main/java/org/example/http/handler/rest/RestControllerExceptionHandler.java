package org.example.http.handler.rest;

import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityException;
import org.example.exception.EntityIllegalArgumentException;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.exception.ErrorInfo;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@Slf4j
@Profile("dev-rest")
@RestControllerAdvice(basePackages = "org.example.http.controller.rest")
public class RestControllerExceptionHandler extends ResponseEntityExceptionHandler {

	@ExceptionHandler(EntityException.class)
	public ResponseEntity<ErrorInfo> handleServiceException(EntityException exception) {
		log.error("Обработчик ошибок: {}", exception.getMessage(), exception);
		var status = switch (exception) {
			case EntityNotFoundException ignored -> HttpStatus.NOT_FOUND;
			case EntityIllegalArgumentException ignored -> HttpStatus.BAD_REQUEST;
			case EntitySecurityException ignored -> HttpStatus.FORBIDDEN;
			default -> HttpStatus.INTERNAL_SERVER_ERROR;
		};
		return ResponseEntity.status(status).body(ErrorInfo.builder()
														 .message(exception.getMessage())
														 .errorCode(status.value())
														 .exception(exception.getClass().getSimpleName())
														 .build());
	}
}
