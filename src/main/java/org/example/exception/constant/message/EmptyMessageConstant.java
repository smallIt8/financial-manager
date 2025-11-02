package org.example.exception.constant.message;

import lombok.experimental.UtilityClass;

@UtilityClass
public class EmptyMessageConstant {

	// ========== Сообщения о пустых данных ==========
	public static final String EMPTY_LIST_FAMILY_BY_OWNER_PERSON_MESSAGE = "Список семейных групп, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE = "Список транзакций, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE = "Список долгосрочных финансовых целей, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_BUDGET_BY_PERSON_MESSAGE = "Список бюджетов, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE = "Список категорий, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE = "Список расходных категорий, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE = "Список категорий типа: %s, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_MEMBER_FAMILY_MESSAGE = "Список участников семейной группы с ID: %s пуст";
	public static final String EMPTY_MEMBER_FAMILY_MESSAGE = "Участник с идентификатором %s не найден в семейной группе %s";
}
