package org.example.util.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class ErrorMessageConstant {

	// ========== Сообщения об ошибках создания ==========


	// ========== Сообщения об ошибках доступа ==========
	public static final String ERROR_ACCESS_TRANSACTION_MESSAGE = "Ошибка доступа. Транзакция с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE = "Ошибка доступа. Долгосрочная финансовая цель с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_BUDGET_MESSAGE = "Ошибка доступа. Бюджет с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_CATEGORY_MESSAGE = "Ошибка доступа. Категория с ID: %s не принадлежит текущему пользователю с ID: %s";
	public static final String ERROR_ACCESS_FAMILY_MESSAGE = "Ошибка доступа. Семейная группа с ID: %s не принадлежит текущему пользователю с ID: %s";

	// ========== Сообщения об ошибках обновления ==========
	public static final String ERROR_UPDATE_PERSON_PASSWORD_MESSAGE = "Не удалось обновить пароль текущего пользователя";

	// ========== Сообщения об ошибках ввода ==========
	public static final String ERROR_ENTER_USER_NAME_OR_PASSWORD_MESSAGE = "Неверный логин или пароль.\nПовторите вход.";

	// ========== Сообщения о предупреждениях некорректного ввода ==========
	public static final String WARNING_ENTER_USER_NAME_MESSAGE =
			"""
					Неверный ввод.
					Логин должен содержать от 4 до 100 символов, включая буквы и цифры.""";

	public static final String WARNING_ENTER_PASSWORD_MESSAGE =
			"""
					Неверный ввод.
					Пароль должен содержать от 8 до 25 символов, включая специальный символ '_',
					как минимум одну заглавную букву, одну строчную букву и одну цифру.""";

	public static final String WARNING_ENTER_FIRST_NAME_MESSAGE =
			"""
					Неверный ввод.
					Имя должно содержать от 2 до 50 символов
					включая буквы.""";

	public static final String WARNING_ENTER_LAST_NAME_MESSAGE =
			"""
					Неверный ввод.
					Фамилия должна содержать от 2 до 50 символов
					включая буквы.""";

	public static final String WARNING_ENTER_EMAIL_MESSAGE =
			"""
					Неверный ввод.
					Email должен быть в формате '*****@****.***',
					содержать от 4 до 25 символов перед '@', включая буквы, цифры и специальные символы '_-',
					содержать от 2 до 25 символов между '@' и '.', включая буквы, цифры и специальный символ '-',
					содержать от 2 до 10 символов после '.', включая только буквы.""";
	public static final String WARNING_ENTER_TRANSACTION_NAME_MESSAGE =
			"""
					Неверный ввод.
					Имя должно содержать от 2 до 50 символов
					включая буквы.""";
	public static final String WARNING_ENTER_BUDGET_NAME_MESSAGE =
			"""
					Неверный ввод.
					Имя должно содержать от 2 до 50 символов
					включая буквы.""";
	public static final String WARNING_ENTER_FINANCIAL_GOAL_NAME_MESSAGE =
			"""
					Неверный ввод.
					Имя должно содержать от 2 до 50 символов
					включая буквы.""";
	public static final String WARNING_ENTER_CATEGORY_NAME_MESSAGE =
			"""
					Неверный ввод.
					Имя должно содержать от 2 до 50 символов
					включая буквы и пробелы, но
					исключая пробелы в начале и конце.""";
	public static final String WARNING_ENTER_FAMILY_NAME_MESSAGE =
			"""
					Неверный ввод.
					Имя должно содержать от 2 до 50 символов
					включая буквы и пробелы, но
					исключая пробелы в начале и конце.""";
	public static final String WARNING_PASSWORD_NOT_NULL_MESSAGE = "Логин пользователя не может быть пустым";
	public static final String WARNING_USER_NAME_CREATION_MESSAGE = "Пользователь с логином %s уже зарегистрирован.";
	public static final String WARNING_USER_NAME_NOT_NULL_MESSAGE = "Логин пользователя не может быть пустым";
	public static final String WARNING_FIRST_NAME_NOT_NULL_MESSAGE = "Имя пользователя не может быть пустым";
	public static final String WARNING_LAST_NAME_NOT_NULL_MESSAGE = "Фамилия пользователя не может быть пустой";
	public static final String WARNING_EMAIL_CREATION_MESSAGE = "Пользователь с email %s уже существует.";
	public static final String WARNING_EMAIL_NOT_NULL_MESSAGE = "Email не может быть пустым";
	public static final String WARNING_TRANSACTION_NAME_NOT_UNIQUE_MESSAGE = "Транзакция с таким именем уже существует";
	public static final String WARNING_TRANSACTION_NAME_NOT_NULL_MESSAGE = "Имя транзакции не может быть пустым";
	public static final String WARNING_TRANSACTION_SELECT_CATEGORY_NOT_NULL_MESSAGE = "Категория транзакции не может быть пустой";
	public static final String WARNING_TRANSACTION_ENTER_AMOUNT_MESSAGE = "Минимальная стоимость транзакции должна быть не менее 0,01";
	public static final String WARNING_TRANSACTION_AMOUNT_NOT_NULL_MESSAGE = "Стоимость транзакции не может быть пустой";
	public static final String WARNING_TRANSACTION_DATE_NOT_CURRENT_OR_PAST_MESSAGE = "Дата транзакции не может быть позже текущей даты";
	public static final String WARNING_TRANSACTION_DATE_NOT_NULL_MESSAGE = "Дата транзакции не может быть пустой";
	public static final String WARNING_BUDGET_PERIOD_AND_CATEGORY_AND_CREATOR_NOT_UNIQUE_MESSAGE = "Бюджет на период %s и с категорией %s уже установлен у пользователя %s";
	public static final String WARNING_BUDGET_NAME_NOT_NULL_MESSAGE = "Имя бюджета не может быть пустым";
	public static final String WARNING_BUDGET_ENTER_LIMIT_MESSAGE = "Минимальный лимит бюджета должен быть не менее 0,01";
	public static final String WARNING_BUDGET_LIMIT_NOT_NULL_MESSAGE = "Лимит бюджета не может быть пустым";
	public static final String WARNING_BUDGET_PERIOD_NOT_CURRENT_OR_FUTURE_MESSAGE = "Период бюджета не может быть раньше текущего месяца";
	public static final String WARNING_BUDGET_PERIOD_NOT_NULL_MESSAGE = "Период бюджета не может быть пустым";
	public static final String WARNING_BUDGET_SELECT_CATEGORY_NOT_INCOME_MESSAGE = "Бюджет не может быть установлен на приходную категорию";
	public static final String WARNING_BUDGET_SELECT_CATEGORY_NOT_NULL_MESSAGE = "Категория бюджета не может быть пустой";
	public static final String WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE = "Долгосрочная финансовая цель с именем %s уже существует";
	public static final String WARNING_FINANCIAL_GOAL_NAME_NOT_NULL_MESSAGE = "Имя долгосрочной финансовой цели не может быть пустым";
	public static final String WARNING_FINANCIAL_GOAL_ENTER_TARGET_AMOUNT_MESSAGE = "Минимальная цель долгосрочной финансовой цели должна быть не менее 0,01";
	public static final String WARNING_FINANCIAL_GOAL_TARGET_AMOUNT_NOT_NULL_MESSAGE = "Цель долгосрочной финансовой цели не может быть пустой";
	public static final String WARNING_FINANCIAL_GOAL_END_DATE_NOT_CURRENT_OR_FUTURE_MESSAGE = "Конечная дата долгосрочной финансовой цели не может быть раньше текущей даты";
	public static final String WARNING_FINANCIAL_GOAL_END_DATE_NOT_NULL_MESSAGE = "Конечная дата долгосрочной финансовой цели не может быть пустой";
	public static final String WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE = "Категория с именем %s уже существует";
	public static final String WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE = "Имя категории не может быть пустым";
	public static final String WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE = "Семейная группа с именем %s уже существует";
	public static final String WARNING_FAMILY_NAME_NOT_NULL_MESSAGE = "Имя семейной группы не может быть пустым";

	//TODO: Будет использовано на Spring
	public static final String ERROR_ENTER_UUID_MESSAGE =
			"""
					Неверный ввод.
					ID сотрудника должен быть в формате UUID (********-****-****-****-************),
					содержать 8 символов перед первым дефисом,
					содержать 4 символа между первым и вторым дефисом,
					содержать 4 символа между вторым и третьим дефисом,
					содержать 4 символа между третьим и четвертым дефисом,
					содержать 12 символов после четвертого дефиса
					и состоять только из латинских букв от A до F в верхнем и нижнем регистре и цифр 0–9.""";
	public static final String ERROR_ENTER_YES_OR_NO_MESSAGE =
			"""
					Неверный ввод.
					Ответ должен быть только Y(Да) или N(Нет)""";
}
