package org.example.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.validator.annotation.FinancialGoalInfoValid;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.example.exception.constant.RegexConstant.FINANCIAL_GOAL_NAME_REGEX;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_FINANCIAL_GOAL_NAME_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FINANCIAL_GOAL_END_DATE_NOT_CURRENT_OR_FUTURE_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FINANCIAL_GOAL_END_DATE_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FINANCIAL_GOAL_ENTER_TARGET_AMOUNT_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FINANCIAL_GOAL_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_FINANCIAL_GOAL_TARGET_AMOUNT_NOT_NULL_MESSAGE;

@Data
@Builder
@FinancialGoalInfoValid
@NoArgsConstructor
@AllArgsConstructor
public class FinancialGoalDto {

	private UUID financialGoalId;

	@NotBlank(message = WARNING_FINANCIAL_GOAL_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = FINANCIAL_GOAL_NAME_REGEX,
			message = WARNING_ENTER_FINANCIAL_GOAL_NAME_MESSAGE
	)
	private String financialGoalName;

	@NotNull(message = WARNING_FINANCIAL_GOAL_TARGET_AMOUNT_NOT_NULL_MESSAGE)
	@DecimalMin(
			value = "1",
			message = WARNING_FINANCIAL_GOAL_ENTER_TARGET_AMOUNT_MESSAGE
	)
	private BigDecimal targetAmount;

	@NotNull(message = WARNING_FINANCIAL_GOAL_END_DATE_NOT_NULL_MESSAGE)
	@FutureOrPresent(message = WARNING_FINANCIAL_GOAL_END_DATE_NOT_CURRENT_OR_FUTURE_MESSAGE)
	private LocalDate endDate;

	private PersonDto creatorDto;
}
