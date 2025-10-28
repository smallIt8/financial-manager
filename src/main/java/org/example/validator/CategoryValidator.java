package org.example.validator;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.CategoryDto;
import org.example.repository.CategoryRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.util.constant.ErrorMessageConstant.WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class CategoryValidator implements Validator<CategoryDto> {

	private final CategoryRepository categoryRepository;

	@Transactional(readOnly = true)
	@Override
	public void validate(CategoryDto categoryDto) {
		if (categoryDto.getCategoryId() == null) {
			validateUniqueCategoryName(categoryDto);
		} else {
			validateUpdateCategoryName(categoryDto);
		}
	}

	private void validateUniqueCategoryName(CategoryDto categoryDto) {
		if (categoryRepository.existsByCategoryNameIgnoreCaseAndCreatorPersonId(
				categoryDto.getCategoryName(),
				categoryDto.getCreatorDto().getPersonId()
		)) {
			throw new IllegalArgumentException(String.format(
					WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE, categoryDto.getCategoryName()
			));
		}
	}

	private void validateUpdateCategoryName(CategoryDto categoryDto) {
		if (categoryRepository.existsByCategoryNameIgnoreCaseAndCreatorPersonIdAndCategoryIdNot(
				categoryDto.getCategoryName(),
				categoryDto.getCreatorDto().getPersonId(),
				categoryDto.getCategoryId()
		)) {
			throw new IllegalArgumentException(String.format(
					WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE, categoryDto.getCategoryName()
			));
		}
	}
}
