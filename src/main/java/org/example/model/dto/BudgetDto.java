package org.example.model.dto;

import jakarta.persistence.Convert;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.util.DateConverterUtil;
import org.example.validator.annotation.BudgetInfoValid;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.UUID;

import static org.example.exception.constant.RegexConstant.BUDGET_NAME_REGEX;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_ENTER_LIMIT_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_LIMIT_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_PERIOD_NOT_CURRENT_OR_FUTURE_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_PERIOD_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_BUDGET_SELECT_CATEGORY_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_BUDGET_NAME_MESSAGE;

@Data
@Builder
@BudgetInfoValid
@NoArgsConstructor
@AllArgsConstructor
public class BudgetDto {

	private UUID budgetId;

	@NotBlank(message = WARNING_BUDGET_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = BUDGET_NAME_REGEX,
			message = WARNING_ENTER_BUDGET_NAME_MESSAGE
	)
	private String budgetName;

	@NotNull(message = WARNING_BUDGET_SELECT_CATEGORY_NOT_NULL_MESSAGE)
	private CategoryDto categoryDto;

	@NotNull(message = WARNING_BUDGET_LIMIT_NOT_NULL_MESSAGE)
	@DecimalMin(
			value = "0.01",
			message = WARNING_BUDGET_ENTER_LIMIT_MESSAGE
	)
	private BigDecimal limit;

	@NotNull(message = WARNING_BUDGET_PERIOD_NOT_NULL_MESSAGE)
	@FutureOrPresent(message = WARNING_BUDGET_PERIOD_NOT_CURRENT_OR_FUTURE_MESSAGE)
	@Convert(converter = DateConverterUtil.class)
	private YearMonth period;

	private PersonDto creatorDto;
}
