package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.FinancialGoalDto;
import org.example.model.entity.FinancialGoal;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class FinancialGoalMapper {

	private final PersonMapper personMapper;

	public List<FinancialGoalDto> mapEntityToDtoList(List<FinancialGoal> financialGoals) {
		return financialGoals.stream()
				.map(this::mapEntityToDto)
				.toList();
	}

	public FinancialGoalDto mapEntityToDto(FinancialGoal financialGoal) {
		return FinancialGoalDto.builder()
				.financialGoalId(financialGoal.getFinancialGoalId())
				.financialGoalName(financialGoal.getFinancialGoalName())
				.targetAmount(financialGoal.getTargetAmount())
				.endDate(financialGoal.getEndDate())
				.creatorDto(personMapper.mapEntityToDtoLight(financialGoal.getCreator()))
				.createDate(financialGoal.getCreateDate())
				.build();
	}

	public List<FinancialGoal> mapDtoToEntityList(List<FinancialGoalDto> financialGoalsDto) {
		return financialGoalsDto.stream()
				.map(this::mapDtoToEntity)
				.toList();
	}

	public FinancialGoal mapDtoToEntity(FinancialGoalDto financialGoalDto) {
		return FinancialGoal.builder()
				.financialGoalId(financialGoalDto.getFinancialGoalId())
				.financialGoalName(financialGoalDto.getFinancialGoalName())
				.targetAmount(financialGoalDto.getTargetAmount())
				.endDate(financialGoalDto.getEndDate())
				.creator(personMapper.mapDtoToEntityLight(financialGoalDto.getCreatorDto()))
				.createDate(financialGoalDto.getCreateDate())
				.build();
	}

	public FinancialGoal mapDtoToEntityLight(FinancialGoalDto financialGoalDto) {
		return FinancialGoal.builder()
				.financialGoalId(financialGoalDto.getFinancialGoalId())
				.build();
	}
}
