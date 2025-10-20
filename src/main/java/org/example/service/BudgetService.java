package org.example.service;

import org.example.model.dto.BudgetDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Budget;

import java.util.UUID;

public interface BudgetService extends ComponentService<BudgetDto, Budget, PersonDto, UUID> {
}
