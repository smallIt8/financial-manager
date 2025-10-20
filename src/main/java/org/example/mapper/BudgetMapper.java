package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.BudgetDto;
import org.example.model.entity.Budget;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class BudgetMapper {

	private final CategoryMapper categoryMapper;
	private final PersonMapper personMapper;

	public List<BudgetDto> mapEntityToDtoList(List<Budget> budgets) {
		return budgets.stream()
				.map(this::mapEntityToDto)
				.toList();
	}

	public BudgetDto mapEntityToDto(Budget budget) {
		return BudgetDto.builder()
				.budgetId(budget.getBudgetId())
				.budgetName(budget.getBudgetName())
				.categoryDto(categoryMapper.mapEntityToDtoLight(budget.getCategory()))
				.limit(budget.getLimit())
				.period(budget.getPeriod())
				.creatorDto(personMapper.mapEntityToDtoLight(budget.getCreator()))
				.build();
	}

	public Budget mapDtoToEntity(BudgetDto budgetDto) {
		return Budget.builder()
				.budgetId(budgetDto.getBudgetId())
				.budgetName(budgetDto.getBudgetName())
				.category(categoryMapper.mapDtoToEntityLight(budgetDto.getCategoryDto()))
				.limit(budgetDto.getLimit())
				.period(budgetDto.getPeriod())
				.creator(personMapper.mapDtoToEntityLight(budgetDto.getCreatorDto()))
				.build();
	}

	public Budget mapDtoToEntityLight(BudgetDto budgetDto) {
		return Budget.builder()
				.budgetId(budgetDto.getBudgetId())
				.build();
	}
}
