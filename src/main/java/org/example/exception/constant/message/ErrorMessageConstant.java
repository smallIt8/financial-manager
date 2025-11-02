package org.example.exception.constant.message;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ErrorMessageConstant {

	// ========== Сообщения об ошибках доступа ==========
	public static final String ERROR_ACCESS_TRANSACTION_MESSAGE = "Ошибка доступа. Транзакция с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE = "Ошибка доступа. Долгосрочная финансовая цель с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_BUDGET_MESSAGE = "Ошибка доступа. Бюджет с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_CATEGORY_MESSAGE = "Ошибка доступа. Категория с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_FAMILY_MESSAGE = "Ошибка доступа. Семейная группа с ID: %s не принадлежит текущему пользователю с ID: %s";
}
