package org.example.validator;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.FinancialGoalDto;
import org.example.repository.FinancialGoalRepository;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import static org.example.util.constant.ErrorMessageConstant.WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE;

@RequiredArgsConstructor
@Component
public class FinancialGoalValidator implements Validator<FinancialGoalDto> {

	private final FinancialGoalRepository financialGoalRepository;

	@Transactional(readOnly = true)
	@Override
	public void validate(FinancialGoalDto financialGoalDto) {
		if (financialGoalDto.getFinancialGoalId() == null) {
			validateUniqueFinancialGoalName(financialGoalDto);
		} else {
			validateUpdateFinancialGoalName(financialGoalDto);
		}
	}

	private void validateUniqueFinancialGoalName(FinancialGoalDto financialGoalDto) {
		if (financialGoalRepository.existsByFinancialGoalNameIgnoreCaseAndCreatorPersonId(
				financialGoalDto.getFinancialGoalName(),
				financialGoalDto.getCreatorDto().getPersonId()
		)) {
			throw new IllegalArgumentException(String.format(
					WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE,  financialGoalDto.getFinancialGoalName()
			));
		}
	}

	private void validateUpdateFinancialGoalName(FinancialGoalDto financialGoalDto) {
		if (financialGoalRepository.existsByFinancialGoalNameIgnoreCaseAndCreatorPersonIdAndFinancialGoalIdNot(
				financialGoalDto.getFinancialGoalName(),
				financialGoalDto.getCreatorDto().getPersonId(),
				financialGoalDto.getFinancialGoalId()
		)) {
			throw new IllegalArgumentException(String.format(
					WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE,  financialGoalDto.getFinancialGoalName()
			));
		}
	}
}
