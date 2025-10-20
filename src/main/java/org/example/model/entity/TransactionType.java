package org.example.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum TransactionType {

	INCOME("Приходная"),
	EXPENSE("Расходная");

	private final String typeName;

	@Override
	public String toString() {
		return typeName;
	}
}
