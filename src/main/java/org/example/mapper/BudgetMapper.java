package org.example.mapper;

import org.example.model.dto.BudgetDto;
import org.example.model.entity.Budget;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class, PersonMapper.class})
public interface BudgetMapper {

	List<BudgetDto> mapEntityToDtoList(List<Budget> budgets);

	@Mapping(source = "category", target = "categoryDto", qualifiedByName = "mapEntityToDtoLight")
	@Mapping(source = "creator", target = "creatorDto", qualifiedByName = "mapEntityToDtoLight")
	BudgetDto mapEntityToDto(Budget budget);

	@Mapping(source = "categoryDto", target = "category", qualifiedByName = "mapDtoToEntityLight")
	@Mapping(source = "creatorDto", target = "creator", qualifiedByName = "mapDtoToEntityLight")
	Budget mapDtoToEntity(BudgetDto budgetDto);

	@Named("mapDtoToEntityLight")
	@Mapping(target = "budgetName", ignore = true)
	@Mapping(target = "category", ignore = true)
	@Mapping(target = "limit", ignore = true)
	@Mapping(target = "period", ignore = true)
	@Mapping(target = "creator", ignore = true)
	Budget mapDtoToEntityLight(BudgetDto budgetDto);
}
