package org.example.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.validator.annotation.PersonInfoValid;

import java.util.UUID;

import static org.example.exception.constant.RegexConstant.FIRST_AND_LAST_NAME_REGEX;
import static org.example.exception.constant.RegexConstant.PASSWORD_REGEX;
import static org.example.exception.constant.RegexConstant.USERNAME_REGEX;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_EMAIL_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_EMAIL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_FIRST_NAME_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_LAST_NAME_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_PASSWORD_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_USER_NAME_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FIRST_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_LAST_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_PASSWORD_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_USER_NAME_NOT_NULL_MESSAGE;

@Data
@Builder
@PersonInfoValid
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "DTO с данными пользователя")
public class PersonDto {

	@Schema(description = "Уникальный идентификатор пользователя типа UUID",
			example = "a251f7cf-3ba0-4e7c-baa9-d8e8414e782c")
	private UUID personId;

	@NotBlank(message = WARNING_USER_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = USERNAME_REGEX,
			message = WARNING_ENTER_USER_NAME_MESSAGE
	)
	@Schema(description = "Логин пользователя", example = "admin")
	private String userName;

	@NotNull(message = WARNING_PASSWORD_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = PASSWORD_REGEX,
			message = WARNING_ENTER_PASSWORD_MESSAGE
	)
	@Schema(description = "Пароль пользователя в зашифрованном виде",
			example = "313018aSmtry10vi")
	private String password;

	@NotBlank(message = WARNING_FIRST_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = FIRST_AND_LAST_NAME_REGEX,
			message = WARNING_ENTER_FIRST_NAME_MESSAGE
	)
	@Schema(description = "Имя пользователя", example = "Iliya")
	private String firstName;

	@NotBlank(message = WARNING_LAST_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = FIRST_AND_LAST_NAME_REGEX,
			message = WARNING_ENTER_LAST_NAME_MESSAGE
	)
	@Schema(description = "Фамилия пользователя", example = "Lukyanov")
	private String lastName;

	@NotBlank(message = WARNING_EMAIL_NOT_NULL_MESSAGE)
	@Email(message = WARNING_ENTER_EMAIL_MESSAGE)
	@Schema(description = "Email пользователя", example = "smallit88@gmail.com")
	private String email;

	public String getFullName() {
		return firstName + " " + lastName;
	}
}
