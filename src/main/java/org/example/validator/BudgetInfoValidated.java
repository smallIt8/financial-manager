package org.example.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.BudgetDto;
import org.example.repository.BudgetRepository;
import org.example.validator.annotation.BudgetInfoValid;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class BudgetInfoValidated implements ConstraintValidator<BudgetInfoValid, BudgetDto> {

	private final BudgetRepository budgetRepository;

	@Transactional(readOnly = true)
	@Override
	public boolean isValid(BudgetDto budgetDto, ConstraintValidatorContext context) {
		boolean valid = true;

		if (budgetDto.getBudgetId() == null) {
			if (budgetRepository.existsByPeriodAndCategoryCategoryIdAndCreatorPersonId(
					budgetDto.getPeriod(),
					budgetDto.getCategoryDto().getCategoryId(),
					budgetDto.getCreatorDto().getPersonId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE,
											 budgetDto.getPeriod(),
											 budgetDto.getCategoryDto().getCategoryName(),
											 budgetDto.getCreatorDto().getFullName()))
					   .addPropertyNode("period")
					   .addConstraintViolation();
				valid = false;
			}
		} else {
			if (budgetRepository.existsByPeriodAndCategoryCategoryIdAndCreatorPersonIdAndBudgetIdNot(
					budgetDto.getPeriod(),
					budgetDto.getCategoryDto().getCategoryId(),
					budgetDto.getCreatorDto().getPersonId(),
					budgetDto.getBudgetId()
			)) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE,
											 budgetDto.getPeriod(),
											 budgetDto.getCategoryDto().getCategoryName(),
											 budgetDto.getCreatorDto().getFullName()))
					   .addPropertyNode("period")
					   .addConstraintViolation();
				valid = false;
			}
		}
		return valid;
	}
}
