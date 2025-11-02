package org.example.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.model.entity.CategoryType;
import org.example.validator.annotation.CategoryInfoValid;

import java.util.UUID;

import static org.example.exception.constant.RegexConstant.CATEGORY_NAME_REGEX;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_CATEGORY_NAME_MESSAGE;

@Data
@Builder
@CategoryInfoValid
@NoArgsConstructor
@AllArgsConstructor
public class CategoryDto {

	private UUID categoryId;

	@NotBlank(message = WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = CATEGORY_NAME_REGEX,
			message = WARNING_ENTER_CATEGORY_NAME_MESSAGE
	)
	private String categoryName;

	private CategoryType type;

	private PersonDto creatorDto;
}
