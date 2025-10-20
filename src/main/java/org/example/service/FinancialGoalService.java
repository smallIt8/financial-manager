package org.example.service;

import org.example.model.dto.FinancialGoalDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.FinancialGoal;

import java.util.UUID;

public interface FinancialGoalService extends ComponentService<FinancialGoalDto, FinancialGoal, PersonDto, UUID> {
}
