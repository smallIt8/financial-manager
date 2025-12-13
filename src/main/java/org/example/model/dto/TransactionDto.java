package org.example.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.example.model.entity.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.example.exception.constant.RegexConstant.TRANSACTION_NAME_REGEX;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_ENTER_TRANSACTION_NAME_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_TRANSACTION_AMOUNT_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_TRANSACTION_DATE_NOT_CURRENT_OR_PAST_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_TRANSACTION_DATE_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_TRANSACTION_ENTER_AMOUNT_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_TRANSACTION_NAME_NOT_NULL_MESSAGE;
import static org.example.exception.constant.message.WarnMessageConstant.WARNING_TRANSACTION_SELECT_CATEGORY_NOT_NULL_MESSAGE;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionDto {

	private UUID transactionId;

	@NotBlank(message = WARNING_TRANSACTION_NAME_NOT_NULL_MESSAGE)
	@Pattern(
			regexp = TRANSACTION_NAME_REGEX,
			message = WARNING_ENTER_TRANSACTION_NAME_MESSAGE
	)
	private String transactionName;

	private TransactionType type;

	@NotNull(message = WARNING_TRANSACTION_SELECT_CATEGORY_NOT_NULL_MESSAGE)
	private CategoryDto categoryDto;

	@NotNull(message = WARNING_TRANSACTION_AMOUNT_NOT_NULL_MESSAGE)
	@DecimalMin(
			value = "0.01",
			message = WARNING_TRANSACTION_ENTER_AMOUNT_MESSAGE
	)
	private BigDecimal amount;

	private PersonDto creatorDto;

	@NotNull(message = WARNING_TRANSACTION_DATE_NOT_NULL_MESSAGE)
	@PastOrPresent(message = WARNING_TRANSACTION_DATE_NOT_CURRENT_OR_PAST_MESSAGE)
	private LocalDate transactionDate;
}
