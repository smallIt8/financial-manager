package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.mapper.BudgetMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.BudgetDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Budget;
import org.example.repository.BudgetRepository;
import org.example.service.BudgetService;
import org.example.validator.Validator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_BUDGET_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_BUDGET_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_BUDGET_MESSAGE;

@RequiredArgsConstructor
@Service
public class BudgetServiceImpl implements BudgetService {

	private final BudgetRepository budgetRepository;
	private final BudgetMapper budgetMapper;
	private final PersonMapper personMapper;
	private final Validator<BudgetDto> validator;

	@Transactional
	@Override
	public BudgetDto save(BudgetDto budgetDto) {
		final var budgetEntity = budgetMapper.mapDtoToEntity(saveBuildBudget(budgetDto));
		budgetRepository.save(budgetEntity);
		return budgetMapper.mapEntityToDto(budgetEntity);
	}

	private BudgetDto saveBuildBudget(BudgetDto budgetDto) {
		var violations = validateAnnotation(budgetDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(budgetDto);
		return BudgetDto.builder()
						.budgetId(UUID.randomUUID())
						.budgetName(budgetDto.getBudgetName())
						.categoryDto(budgetDto.getCategoryDto())
						.limit(budgetDto.getLimit())
						.period(budgetDto.getPeriod())
						.creatorDto(budgetDto.getCreatorDto())
						.build();
	}

	@Transactional(readOnly = true)
	@Override
	public Budget findById(UUID budgetId, UUID currentPersonId) {
		var budgetEntity = budgetRepository.findByBudgetId(budgetId)
										   .orElseThrow(() -> new EntityNotFoundException(
												   String.format(NOT_FOUND_BUDGET_MESSAGE, budgetId)));
		if (!budgetEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new SecurityException(String.format(ERROR_ACCESS_BUDGET_MESSAGE, budgetId, currentPersonId));
		}
		return budgetEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<BudgetDto> findAll(PersonDto currentPersonDto) {
		var budgets = budgetRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
		if (budgets.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_BUDGET_BY_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return budgetMapper.mapEntityToDtoList(budgets);
	}

	@Transactional
	@Override
	public Optional<BudgetDto> update(BudgetDto budgetDto, PersonDto currentPersonDto) {
		var budgetUpdate = budgetMapper.mapDtoToEntity(updateBuildBudget(budgetDto, currentPersonDto));
		budgetRepository.save(budgetUpdate);
		return Optional.of(budgetMapper.mapEntityToDto(budgetUpdate));
	}

	@Transactional(readOnly = true)
	protected BudgetDto updateBuildBudget(BudgetDto budgetDto, PersonDto currentPersonDto) {
		var budgetUpdate = budgetMapper.mapEntityToDto(
				findById(budgetDto.getBudgetId(), currentPersonDto.getPersonId())
		);
		var violations = validateAnnotation(budgetDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		validator.validate(budgetDto);
		budgetUpdate.setBudgetName(budgetDto.getBudgetName());
		budgetUpdate.setCategoryDto(budgetDto.getCategoryDto());
		budgetUpdate.setLimit(budgetDto.getLimit());
		budgetUpdate.setPeriod(budgetDto.getPeriod());
		return budgetUpdate;
	}

	@Transactional
	@Override
	public void delete(BudgetDto budgetDto, PersonDto currentPersonDto) {
		var budgetToDelete = findById(
				budgetMapper.mapDtoToEntityLight(budgetDto).getBudgetId(),
				personMapper.mapDtoToEntityLight(currentPersonDto).getPersonId()
		);
		budgetRepository.delete(budgetToDelete);
	}
}
