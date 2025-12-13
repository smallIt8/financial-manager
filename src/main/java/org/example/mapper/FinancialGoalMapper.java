package org.example.mapper;

import org.example.model.dto.FinancialGoalDto;
import org.example.model.entity.FinancialGoal;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PersonMapper.class})
public interface FinancialGoalMapper {

	List<FinancialGoalDto> mapEntityToDtoList(List<FinancialGoal> financialGoals);

	@Mapping(source = "creator", target = "creatorDto", qualifiedByName = "mapEntityToDtoLight")
	FinancialGoalDto mapEntityToDto(FinancialGoal financialGoal);

	@Mapping(source = "creatorDto", target = "creator", qualifiedByName = "mapDtoToEntityLight")
	@Mapping(target = "createDate", ignore = true)
	FinancialGoal mapDtoToEntity(FinancialGoalDto financialGoalDto);

	@Named("mapDtoToEntityLight")
	@Mapping(target = "financialGoalName", ignore = true)
	@Mapping(target = "targetAmount", ignore = true)
	@Mapping(target = "endDate", ignore = true)
	@Mapping(target = "creator", ignore = true)
	@Mapping(target = "createDate", ignore = true)
	FinancialGoal mapDtoToEntityLight(FinancialGoalDto financialGoalDto);
}
