package org.example.validator;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.FinancialGoalDto;
import org.example.repository.FinancialGoalRepository;
import org.example.validator.annotation.FinancialGoalInfoValid;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class FinancialGoalInfoValidated implements ConstraintValidator<FinancialGoalInfoValid, FinancialGoalDto> {

	private final FinancialGoalRepository financialGoalRepository;

	@Transactional(readOnly = true)
	@Override
	public boolean isValid(FinancialGoalDto financialGoalDto, ConstraintValidatorContext context) {
		boolean valid = true;

		if (financialGoalDto.getFinancialGoalId() == null) {
			if (financialGoalRepository.existsByFinancialGoalNameIgnoreCaseAndCreatorPersonId(
					financialGoalDto.getFinancialGoalName(),
					financialGoalDto.getCreatorDto().getPersonId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE,
											 financialGoalDto.getFinancialGoalName()))
					   .addPropertyNode("financialGoalName")
					   .addConstraintViolation();
				valid = false;
			}
		} else {
			if (financialGoalRepository.existsByFinancialGoalNameIgnoreCaseAndCreatorPersonIdAndFinancialGoalIdNot(
					financialGoalDto.getFinancialGoalName(),
					financialGoalDto.getCreatorDto().getPersonId(),
					financialGoalDto.getFinancialGoalId())) {
				context.disableDefaultConstraintViolation();
				context.buildConstraintViolationWithTemplate(
							   String.format(WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE,
									   financialGoalDto.getFinancialGoalName()))
					   .addPropertyNode("financialGoalName")
					   .addConstraintViolation();
				valid = false;
			}
		}
		return valid;
	}
}
