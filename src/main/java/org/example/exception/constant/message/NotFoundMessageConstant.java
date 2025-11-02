package org.example.exception.constant.message;

import lombok.experimental.UtilityClass;

@UtilityClass
public class NotFoundMessageConstant {

	// ========== Сообщения об отсутствии объекта ==========
	public static final String NOT_FOUND_PERSON_BY_FAMILY_MESSAGE = "Пользователь с ID: %s не состоит в семейных группах";
	public static final String NOT_FOUND_PERSON_MESSAGE = "ID %s текущего пользователя не найден в БД";
	public static final String NOT_FOUND_PERSON_EMAIL_MESSAGE = "Пользователь с email %s не найден в БД";
	public static final String NOT_FOUND_PERSON_USER_NAME_MESSAGE = "Пользователь с логином %s не найден в БД";
	public static final String NOT_FOUND_TRANSACTION_MESSAGE = "ID %s транзакции не найден в БД";
	public static final String NOT_FOUND_FAMILY_MESSAGE = "ID %s семейной группы не найден в БД";
	public static final String NOT_FOUND_FINANCIAL_GOAL_MESSAGE = "ID %s долгосрочной финансовой цели не найден в БД";
	public static final String NOT_FOUND_BUDGET_MESSAGE = "ID %s бюджета не найден в БД";
	public static final String NOT_FOUND_CATEGORY_MESSAGE = "ID %s категории не найден в БД";
	public static final String NOT_MEMBER_OF_FAMILY_MESSAGE = "Вы не состоите в этой группе";
}
