package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.mapper.BudgetMapper;
import org.example.model.dto.BudgetDto;
import org.example.model.entity.Budget;
import org.example.repository.BudgetRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.BudgetService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_BUDGET_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_BUDGET_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_BUDGET_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class BudgetServiceImpl implements BudgetService {

	private final BudgetRepository budgetRepository;
	private final BudgetMapper budgetMapper;
	private final SecurityPersonContext securityPersonContext;

	@Transactional
	@Override
	public BudgetDto save(BudgetDto budgetDto) {
		final var budgetEntity = budgetMapper.mapDtoToEntity(saveBuildBudget(budgetDto));
		budgetRepository.save(budgetEntity);
		return budgetMapper.mapEntityToDto(budgetEntity);
	}

	private BudgetDto saveBuildBudget(BudgetDto budgetDto) {
		var currentPersonDto = securityPersonContext.getCurrentPerson();
		return BudgetDto.builder()
						.budgetId(UUID.randomUUID())
						.budgetName(budgetDto.getBudgetName())
						.categoryDto(budgetDto.getCategoryDto())
						.limit(budgetDto.getLimit())
						.period(budgetDto.getPeriod())
						.creatorDto(currentPersonDto)
						.build();
	}

	@Transactional(readOnly = true)
	@Override
	public Budget findById(UUID budgetId) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var budgetEntity = budgetRepository.findByBudgetId(budgetId)
										   .orElseThrow(() -> new EntityNotFoundException(
												   String.format(NOT_FOUND_BUDGET_MESSAGE, budgetId)));
		if (!budgetEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new EntitySecurityException(String.format(ERROR_ACCESS_BUDGET_MESSAGE, budgetId, currentPersonId));
		}
		return budgetEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<BudgetDto> findAll() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var budgets = budgetRepository.findAllByCreatorPersonId(currentPersonId);
		if (budgets.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_BUDGET_BY_PERSON_MESSAGE, currentPersonId));
		}
		log.debug("Найдено '{}' бюджетов пользователя с ID: '{}'", budgets.size(), currentPersonId);
		return budgetMapper.mapEntityToDtoList(budgets);
	}

	@Transactional
	@Override
	public Optional<BudgetDto> update(BudgetDto budgetDto) {
		var budgetUpdate = budgetMapper.mapDtoToEntity(buildBudgetToUpdate(budgetDto));
		budgetRepository.save(budgetUpdate);
		return Optional.of(budgetMapper.mapEntityToDto(budgetUpdate));
	}

	@Transactional(readOnly = true)
	protected BudgetDto buildBudgetToUpdate(BudgetDto budgetDto) {
		var budgetUpdate = budgetMapper.mapEntityToDto(findById(budgetDto.getBudgetId()));
		budgetUpdate.setBudgetName(budgetDto.getBudgetName());
		budgetUpdate.setCategoryDto(budgetDto.getCategoryDto());
		budgetUpdate.setLimit(budgetDto.getLimit());
		budgetUpdate.setPeriod(budgetDto.getPeriod());
		return budgetUpdate;
	}

	@Transactional
	@Override
	public void delete(BudgetDto budgetDto) {
		var budgetToDelete = findById(budgetDto.getBudgetId());
		budgetRepository.deleteById(budgetToDelete.getBudgetId());
	}
}
