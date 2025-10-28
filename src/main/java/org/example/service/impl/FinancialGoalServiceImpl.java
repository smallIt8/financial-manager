package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.mapper.FinancialGoalMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.FinancialGoalDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.FinancialGoal;
import org.example.repository.FinancialGoalRepository;
import org.example.service.FinancialGoalService;
import org.example.validator.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_FINANCIAL_GOAL_MESSAGE;

@RequiredArgsConstructor
@Service
public class FinancialGoalServiceImpl implements FinancialGoalService {

	private final FinancialGoalRepository financialGoalRepository;
	private final FinancialGoalMapper financialGoalMapper;
	private final PersonMapper personMapper;
	private final Validator<FinancialGoalDto> validator;

	@Transactional
	@Override
	public FinancialGoalDto save(FinancialGoalDto financialGoalDto) {
		final var financialGoalEntity = financialGoalMapper.mapDtoToEntity(buildFinancialGoal(financialGoalDto));
		financialGoalRepository.save(financialGoalEntity);
		return financialGoalMapper.mapEntityToDto(financialGoalEntity);
	}

	private FinancialGoalDto buildFinancialGoal(FinancialGoalDto financialGoalDto) {
		var violations = validateAnnotation(financialGoalDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(financialGoalDto);
		return FinancialGoalDto.builder()
							   .financialGoalId(UUID.randomUUID())
							   .financialGoalName(financialGoalDto.getFinancialGoalName())
							   .targetAmount(financialGoalDto.getTargetAmount())
							   .endDate(financialGoalDto.getEndDate())
							   .creatorDto(financialGoalDto.getCreatorDto())
							   .build();
	}

	@Transactional(readOnly = true)
	@Override
	public FinancialGoal findById(UUID financialGoalId, UUID currentPersonId) {
		var financialGoalEntity = financialGoalRepository.findById(financialGoalId)
														 .orElseThrow(() -> new EntityNotFoundException(
																 String.format(NOT_FOUND_FINANCIAL_GOAL_MESSAGE,
																			   financialGoalId)));
		if (!financialGoalEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new SecurityException(
					String.format(ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE, financialGoalId, currentPersonId));
		}
		return financialGoalEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<FinancialGoalDto> findAll(PersonDto currentPersonDto) {
		var financialGoals = financialGoalRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
		if (financialGoals.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return financialGoalMapper.mapEntityToDtoList(financialGoals);
	}

	@Transactional
	@Override
	public Optional<FinancialGoalDto> update(FinancialGoalDto financialGoalDto, PersonDto currentPersonDto) {
		final var financialGoal = financialGoalMapper.mapDtoToEntity(financialGoalDto);
		var financialGoalUpdate = findById(
				financialGoal.getFinancialGoalId(),
				personMapper.mapDtoToEntityLight(currentPersonDto).getPersonId()
		);
		validateAnnotation(financialGoalDto);
		validator.validate(financialGoalDto);

		financialGoalUpdate.setFinancialGoalName(financialGoal.getFinancialGoalName());
		financialGoalUpdate.setTargetAmount(financialGoal.getTargetAmount());
		financialGoalUpdate.setEndDate(financialGoal.getEndDate());

		financialGoalRepository.save(financialGoalUpdate);
		return Optional.of(financialGoalMapper.mapEntityToDto(financialGoalUpdate));
	}

	@Transactional
	@Override
	public void delete(FinancialGoalDto financialGoalDto, PersonDto currentPersonDto) {
		var financialGoalToDelete = findById(
				financialGoalMapper.mapDtoToEntityLight(financialGoalDto).getFinancialGoalId(),
				personMapper.mapDtoToEntityLight(currentPersonDto).getPersonId()
		);
		financialGoalRepository.delete(financialGoalToDelete);
	}
}
