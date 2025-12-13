package org.example.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.CategoryDto;
import org.example.repository.CategoryRepository;
import org.example.validator.annotation.CategoryInfoValid;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class CategoryInfoValidated implements ConstraintValidator<CategoryInfoValid, CategoryDto> {

	private final CategoryRepository categoryRepository;

	@Transactional(readOnly = true)
	@Override
	public boolean isValid(CategoryDto categoryDto, ConstraintValidatorContext context) {
		boolean valid = true;

		if (categoryDto.getCategoryId() == null) {
			if (categoryRepository.existsByCategoryNameIgnoreCaseAndCreatorPersonId(
					categoryDto.getCategoryName(),
					categoryDto.getCreatorDto().getPersonId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE, categoryDto.getCategoryName()))
					   .addPropertyNode("categoryName")
					   .addConstraintViolation();
				valid = false;
			}
		} else {
			if (categoryRepository.existsByCategoryNameIgnoreCaseAndCreatorPersonIdAndCategoryIdNot(
					categoryDto.getCategoryName(),
					categoryDto.getCreatorDto().getPersonId(),
					categoryDto.getCategoryId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE, categoryDto.getCategoryName()))
					   .addPropertyNode("categoryName")
					   .addConstraintViolation();
				valid = false;
			}
		}
		return valid;
	}
}
