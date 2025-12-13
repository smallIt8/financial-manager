package org.example.security.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

import static org.example.exception.constant.message.InfoMessageConstant.INFO_ENTER_PASSWORD_MESSAGE;
import static org.example.exception.constant.message.InfoMessageConstant.INFO_ENTER_USER_NAME_MESSAGE;

@Schema(description = "DTO для аутентификации пользователя")
public record AuthRequestDto(

		@NotBlank(message = INFO_ENTER_USER_NAME_MESSAGE)
		@Schema(description = "Логин пользователя", example = "admin")
		String userName,

		@NotBlank(message = INFO_ENTER_PASSWORD_MESSAGE)
		@Schema(description = "Пароль пользователя в зашифрованном виде",
				example = "313018aSmtry10vi")
		String password) {
}
