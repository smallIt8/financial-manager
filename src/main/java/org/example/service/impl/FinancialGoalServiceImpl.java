package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.mapper.FinancialGoalMapper;
import org.example.model.dto.FinancialGoalDto;
import org.example.model.entity.FinancialGoal;
import org.example.repository.FinancialGoalRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.FinancialGoalService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_FINANCIAL_GOAL_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class FinancialGoalServiceImpl implements FinancialGoalService {

	private final FinancialGoalRepository financialGoalRepository;
	private final FinancialGoalMapper financialGoalMapper;
	private final SecurityPersonContext securityPersonContext;

	@Transactional
	@Override
	public FinancialGoalDto save(FinancialGoalDto financialGoalDto) {
		final var financialGoalEntity = financialGoalMapper.mapDtoToEntity(buildFinancialGoal(financialGoalDto));
		financialGoalRepository.save(financialGoalEntity);
		return financialGoalMapper.mapEntityToDto(financialGoalEntity);
	}

	private FinancialGoalDto buildFinancialGoal(FinancialGoalDto financialGoalDto) {
		var currentPersonDto = securityPersonContext.getCurrentPerson();
		return FinancialGoalDto.builder()
							   .financialGoalId(UUID.randomUUID())
							   .financialGoalName(financialGoalDto.getFinancialGoalName())
							   .targetAmount(financialGoalDto.getTargetAmount())
							   .endDate(financialGoalDto.getEndDate())
							   .creatorDto(currentPersonDto)
							   .build();
	}

	@Transactional(readOnly = true)
	@Override
	public FinancialGoal findById(UUID financialGoalId) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var financialGoalEntity = financialGoalRepository.findById(financialGoalId)
														 .orElseThrow(() -> new EntityNotFoundException(
																 String.format(NOT_FOUND_FINANCIAL_GOAL_MESSAGE,
																			   financialGoalId)));
		if (!financialGoalEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new EntitySecurityException(
					String.format(ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE, financialGoalId, currentPersonId));
		}
		return financialGoalEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<FinancialGoalDto> findAll() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var financialGoals = financialGoalRepository.findAllByCreatorPersonId(currentPersonId);
		if (financialGoals.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE, currentPersonId));
		}
		log.debug("Найдено '{}' финансовых целей пользователя с ID: '{}'", financialGoals.size(), currentPersonId);
		return financialGoalMapper.mapEntityToDtoList(financialGoals);
	}

	@Transactional
	@Override
	public Optional<FinancialGoalDto> update(FinancialGoalDto financialGoalDto) {
		var financialGoalUpdate = financialGoalMapper.mapDtoToEntity(
				buildFinancialGoalToUpdate(financialGoalDto)
		);
		financialGoalRepository.save(financialGoalUpdate);
		return Optional.of(financialGoalMapper.mapEntityToDto(financialGoalUpdate));
	}

	@Transactional(readOnly = true)
	protected FinancialGoalDto buildFinancialGoalToUpdate(FinancialGoalDto financialGoalDto) {
		var financialGoalUpdate = financialGoalMapper.mapEntityToDto(findById(financialGoalDto.getFinancialGoalId()));
		financialGoalUpdate.setFinancialGoalName(financialGoalDto.getFinancialGoalName());
		financialGoalUpdate.setTargetAmount(financialGoalDto.getTargetAmount());
		financialGoalUpdate.setEndDate(financialGoalDto.getEndDate());
		return financialGoalUpdate;
	}

	@Transactional
	@Override
	public void delete(FinancialGoalDto financialGoalDto) {
		var financialGoalToDelete = findById(financialGoalDto.getFinancialGoalId());
		financialGoalRepository.deleteById(financialGoalToDelete.getFinancialGoalId());
	}
}
