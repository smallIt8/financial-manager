package org.example.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.example.model.dto.BudgetDto;

class BudgetInfoValidated implements ConstraintValidator<BudgetInfoValid, BudgetDto> {

	@Override
	public boolean isValid(BudgetDto value, ConstraintValidatorContext context) {
		return false;
	}
}
