package org.example.exception.constant.message;

import lombok.experimental.UtilityClass;

@UtilityClass
public class WarnMessageConstant {

	// ========== Сообщения о предупреждениях некорректного ввода ==========
	public static final String WARNING_ENTER_USER_NAME_OR_PASSWORD_MESSAGE = "Неверный логин или пароль";
	public static final String WARNING_PASSWORD_NOT_NULL_MESSAGE = "Логин пользователя не может быть пустым";
	public static final String WARNING_USER_NAME_CREATION_MESSAGE = "Пользователь с логином %s уже зарегистрирован.";
	public static final String WARNING_USER_NAME_NOT_NULL_MESSAGE = "Логин пользователя не может быть пустым";
	public static final String WARNING_FIRST_NAME_NOT_NULL_MESSAGE = "Имя пользователя не может быть пустым";
	public static final String WARNING_LAST_NAME_NOT_NULL_MESSAGE = "Фамилия пользователя не может быть пустой";
	public static final String WARNING_EMAIL_CREATION_MESSAGE = "Пользователь с email %s уже существует.";
	public static final String WARNING_EMAIL_NOT_NULL_MESSAGE = "Email не может быть пустым";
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
	public static final String WARNING_BUDGET_SELECT_CATEGORY_NOT_NULL_MESSAGE = "Категория бюджета не может быть пустой";
	public static final String WARNING_FINANCIAL_GOAL_NAME_NOT_UNIQUE_MESSAGE = "Долгосрочная финансовая цель с именем %s уже существует";
	public static final String WARNING_FINANCIAL_GOAL_NAME_NOT_NULL_MESSAGE = "Имя долгосрочной финансовой цели не может быть пустым";
	public static final String WARNING_FINANCIAL_GOAL_ENTER_TARGET_AMOUNT_MESSAGE = "Минимальная цель долгосрочной финансовой цели должна быть не менее 0,01";
	public static final String WARNING_FINANCIAL_GOAL_TARGET_AMOUNT_NOT_NULL_MESSAGE = "Цель долгосрочной финансовой цели не может быть пустой";
	public static final String WARNING_FINANCIAL_GOAL_END_DATE_NOT_CURRENT_OR_FUTURE_MESSAGE = "Конечная дата долгосрочной финансовой цели не может быть раньше текущей даты";
	public static final String WARNING_FINANCIAL_GOAL_END_DATE_NOT_NULL_MESSAGE = "Конечная дата долгосрочной финансовой цели не может быть пустой";
	public static final String WARNING_CATEGORY_NAME_NOT_UNIQUE_MESSAGE = "Категория с именем %s уже существует у пользователя";
	public static final String WARNING_CATEGORY_NAME_NOT_NULL_MESSAGE = "Имя категории не может быть пустым";
	public static final String WARNING_FAMILY_NAME_NOT_UNIQUE_MESSAGE = "Семейная группа с именем %s уже существует";
	public static final String WARNING_FAMILY_NAME_NOT_NULL_MESSAGE = "Имя семейной группы не может быть пустым";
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
					Email должен быть в формате '*****@****.***'.""";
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

	// ========== Предупреждающие сообщения о действиях ==========
	public static final String WARNING_DELETE_PERSON_MESSAGE =
			"""
					Внимание! Это действие необратимо.
					Вы действительно хотите удалить свою учетную запись?
					""";
	public static final String WARNING_DELETE_TRANSACTION_MESSAGE =
			"""
					Внимание! Это действие необратимо.
					Вы действительно хотите удалить выбранную транзакцию?
					""";
	public static final String WARNING_DELETE_BUDGET_MESSAGE =
			"""
					Внимание! Это действие необратимо.
					Вы действительно хотите удалить выбранный бюджет?
					""";
	public static final String WARNING_DELETE_CATEGORY_MESSAGE =
			"""
					Внимание! Это действие необратимо.
					Вы действительно хотите удалить выбранную категорию?
					""";
	public static final String WARNING_DELETE_CATEGORY_USED_MESSAGE = "Категория с ID: %s не может быть удалена, так как используется в бюджетах или транзакциях";
	public static final String WARNING_DELETE_FINANCIAL_GOAL_MESSAGE =
			"""
					Внимание! Это действие необратимо.
					Вы действительно хотите удалить выбранную долгосрочную финансовую цель?
					""";
	public static final String WARNING_DELETE_FAMILY_MESSAGE =
			"""
					Внимание! Это действие необратимо.
					Удаление семейной группы %s приведет к выходу из нее всех участников.
					Вы действительно хотите удалить выбранную семейную группу?
					""";
	public static final String WARNING_LEAVE_FAMILY_MESSAGE =
			"""
					Внимание!
					Если семейная группа принадлежит Вам, то выход из группы приведет
					к ее удалению и удалению всех участников из нее.
					Вы действительно хотите выйти из семейной группы %s?
					""";
	public static final String WARNING_REMOVE_FAMILY_MESSAGE =
			"""
					Внимание!
					Вы действительно хотите удалить участника %s из выбранной семейной группы %s?
					""";
	public static final String WARNING_ADD_MEMBER_FAMILY_MESSAGE =
			"""
					Внимание!
					Вы действительно хотите добавить нового участника в выбранную семейную группу?
					""";
	public static final String WARNING_EMPTY_LIST_CATEGORY_FOR_BUDGET =
			"""
					Внимание!
					Перед созданием бюджета необходимо добавить хотя бы одну расходную категорию
					""";
	public static final String WARNING_EMPTY_LIST_CATEGORY_FOR_TRANSACTION =
			"""
					Внимание!
					Перед созданием транзакции необходимо добавить хотя бы одну категорию
					""";
}
