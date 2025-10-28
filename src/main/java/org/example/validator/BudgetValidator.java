package org.example.validator;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.BudgetDto;
import org.example.model.dto.CategoryDto;
import org.example.model.entity.CategoryType;
import org.example.repository.BudgetRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.util.constant.ErrorMessageConstant.WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE;
import static org.example.util.constant.ErrorMessageConstant.WARNING_BUDGET_SELECT_CATEGORY_NOT_INCOME_MESSAGE;

@RequiredArgsConstructor
@Component
public class BudgetValidator implements Validator<BudgetDto> {

	private final BudgetRepository budgetRepository;

	@Transactional(readOnly = true)
	@Override
	public void validate(BudgetDto budgetDto) {
		if (budgetDto.getBudgetId() == null) {
			validateCategoryType(budgetDto.getCategoryDto());
			validateUniquePeriodAndCategoryAndCreator(budgetDto);
		} else {
			validateUpdatePeriodAndCategoryAndCreator(budgetDto);
		}
	}

	private void validateCategoryType(CategoryDto categoryDto) {
		if (CategoryType.INCOME.equals(categoryDto.getType())) {
			throw new IllegalArgumentException(WARNING_BUDGET_SELECT_CATEGORY_NOT_INCOME_MESSAGE);
		}
	}

	private void validateUniquePeriodAndCategoryAndCreator(BudgetDto budgetDto) {
		if (budgetRepository.existsByPeriodAndCategoryCategoryIdAndCreatorPersonId(budgetDto.getPeriod(),
																				   budgetDto.getCategoryDto()
																							.getCategoryId(),
																				   budgetDto.getCreatorDto()
																							.getPersonId())
		) {
			throw new IllegalArgumentException(
					String.format(WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE,
								  budgetDto.getPeriod(),
								  budgetDto.getCategoryDto().getCategoryName(),
								  budgetDto.getCreatorDto().getFullName()));
		}
	}

	private void validateUpdatePeriodAndCategoryAndCreator(BudgetDto budgetDto) {
		if (budgetRepository.existsByPeriodAndCategoryCategoryIdAndCreatorPersonIdAndBudgetIdNot(
				budgetDto.getPeriod(),
				budgetDto.getCategoryDto()
						 .getCategoryId(),
				budgetDto.getCreatorDto()
						 .getPersonId(),
				budgetDto.getBudgetId())
		) {
			throw new IllegalArgumentException(
					String.format(WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE,
								  budgetDto.getPeriod(),
								  budgetDto.getCategoryDto().getCategoryName(),
								  budgetDto.getCreatorDto().getFullName()));
		}
	}
}
