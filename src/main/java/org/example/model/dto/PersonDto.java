package org.example.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

import static org.example.util.constant.ErrorMessageConstant.*;
import static org.example.util.constant.RegexConstant.EMAIL_REGEX;
import static org.example.util.constant.RegexConstant.FIRST_AND_LAST_NAME_REGEX;
import static org.example.util.constant.RegexConstant.PASSWORD_REGEX;
import static org.example.util.constant.RegexConstant.USERNAME_REGEX;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PersonDto {

	private UUID personId;

	@NotBlank(message = WARNING_USER_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = USERNAME_REGEX,
			message = WARNING_ENTER_USER_NAME_MESSAGE
	)
	private String userName;

	@NotNull(message = WARNING_PASSWORD_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = PASSWORD_REGEX,
			message = WARNING_ENTER_PASSWORD_MESSAGE
	)
	private String password;

	@NotBlank(message = WARNING_FIRST_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = FIRST_AND_LAST_NAME_REGEX,
			message = WARNING_ENTER_FIRST_NAME_MESSAGE
	)
	private String firstName;

	@NotBlank(message = WARNING_LAST_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = FIRST_AND_LAST_NAME_REGEX,
			message = WARNING_ENTER_LAST_NAME_MESSAGE
	)
	private String lastName;

	@NotBlank(message = WARNING_EMAIL_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = EMAIL_REGEX,
			message = WARNING_ENTER_EMAIL_MESSAGE
	)
	private String email;

	public String getFullName() {
		return firstName + " " + lastName;
	}
}
