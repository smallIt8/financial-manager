package org.example.util.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class InfoMessageConstant {

	// ========== Сообщения о выполняемых действиях ==========

	//TODO: Будет использовано на Spring
	public static final String FINISHING_MESSAGE = "Завершение программы.";

	// ========== Информационные сообщения ==========
	public static final String EMPTY_LIST_FAMILY_BY_PERSON_MESSAGE = "Пользователь с ID: %s не состоит в семейных группах";
	public static final String EMPTY_LIST_FAMILY_BY_OWNER_PERSON_MESSAGE = "Список семейных групп, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE = "Список транзакций, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE = "Список долгосрочных финансовых целей, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_BUDGET_BY_PERSON_MESSAGE = "Список бюджетов, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_CATEGORY_BY_PERSON_MESSAGE = "Список категорий, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_EXPENSE_CATEGORY_BY_PERSON_MESSAGE = "Список расходных категорий, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_TYPE_CATEGORY_BY_PERSON_MESSAGE = "Список расходных категорий типа: %s, созданных пользователем с ID: %s пуст";
	public static final String EMPTY_LIST_MEMBER_FAMILY_MESSAGE = "Список участников семейной группы с ID: %s пуст";
	public static final String EMPTY_MEMBER_FAMILY_MESSAGE = "Участник с идентификатором %s не найден в семейной группе %s";
	public static final String NOT_FOUND_PERSON_MESSAGE = "ID %s текущего пользователя не найден в БД";
	public static final String NOT_FOUND_PERSON_EMAIL_MESSAGE = "Пользователь с email %s не найден в БД";
	public static final String NOT_FOUND_PERSON_SESSION_MESSAGE = "Пользователь не найден в сессии";
	public static final String NOT_FOUND_TRANSACTION_MESSAGE = "ID %s транзакции не найден в БД";
	public static final String NOT_FOUND_FAMILY_MESSAGE = "ID %s семейной группы не найден в БД";
	public static final String NOT_FOUND_FINANCIAL_GOAL_MESSAGE = "ID %s долгосрочной финансовой цели не найден в БД";
	public static final String NOT_FOUND_BUDGET_MESSAGE = "ID %s бюджета не найден в БД";
	public static final String NOT_FOUND_CATEGORY_MESSAGE = "ID %s категории не найден в БД";
	public static final String NOT_MEMBER_OF_FAMILY_MESSAGE = "Вы не состоите в этой группе";
	public static final String MEMBER_OF_FAMILY_MESSAGE = "Вы состоите в этой группе";

	// ========== Предупреждающие сообщения ==========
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
	// ========== Сообщения о выполненных действиях ==========

	//TODO: Будет использовано на Spring
	public static final String ENTRY_MESSAGE = "Вы авторизовались.";
	public static final String REGISTERED_MESSAGE = "Вы зарегистрировались.";
	public static final String CREATED_FAMILY_MESSAGE = "Вы создали семейную группу.";
	public static final String UPDATED_PERSON_MESSAGE = "Вы обновили данные пользователя.";
	public static final String UPDATED_PERSON_PASSWORD_MESSAGE = "Вы обновили пароль пользователя.";
	public static final String UPDATED_FAMILY_MESSAGE = "Вы обновили имя семейной группы.";
	public static final String DELETED_MESSAGE = "Вы удалили данные пользователя с ID: ";

	// ========== Инструкции пользователю ==========

	//TODO: Будет использовано на Spring
	public static final String ADDING_PERSON = "добавить ещё одного сотрудника? Введите Y(Да) или N(Нет): ";


}
