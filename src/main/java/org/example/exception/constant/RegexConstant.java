package org.example.exception.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class RegexConstant {
	public static final String USERNAME_REGEX = "^[a-zA-Z0-9]{4,100}$";
	public static final String PASSWORD_REGEX = "^(?=.*[a-z])(?=.*[A-Z])(?=.*[0-9])[a-zA-Z0-9_]{8,25}$";
	public static final String FIRST_AND_LAST_NAME_REGEX = "^[a-zA-Zа-яА-ЯёЁ]{2,50}$";
	public static final String TRANSACTION_NAME_REGEX = "^(?!\\s)(?!.*\\s$)[a-zA-Zа-яА-ЯёЁ\\s\\-]{2,50}$";
	public static final String BUDGET_NAME_REGEX = "^(?!\\s)(?!.*\\s$)[a-zA-Zа-яА-ЯёЁ\\s\\-]{2,50}$";
	public static final String FINANCIAL_GOAL_NAME_REGEX = "^(?!\\s)(?!.*\\s$)[a-zA-Zа-яА-ЯёЁ\\s\\-]{2,50}$";
	public static final String CATEGORY_NAME_REGEX = "^(?!\\s)(?!.*\\s$)[a-zA-Zа-яА-ЯёЁ\\s]{2,50}$";
	public static final String FAMILY_NAME_REGEX = "^(?!\\s)(?!.*\\s$)[a-zA-Zа-яА-ЯёЁ\\s]{2,50}$";
}
