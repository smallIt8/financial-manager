package org.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.FinancialGoalMapper;
import org.example.mapper.PersonMapper;
import org.example.model.dto.FinancialGoalDto;
import org.example.model.dto.PersonDto;
import org.example.model.entity.FinancialGoal;
import org.example.repository.FinancialGoalRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_FINANCIAL_GOAL_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class FinancialGoalServiceImpl implements FinancialGoalService {

	private final FinancialGoalRepository financialGoalRepository;
	private final FinancialGoalMapper financialGoalMapper;
	private final PersonMapper personMapper;

	@Transactional
	@Override
	public void save(FinancialGoalDto financialGoalDto) {
		log.debug("Добавление новой долгосрочной финансовой цели пользователя с ID: '{}'", financialGoalDto.getCreatorDto().getPersonId());
		var inputFinancialGoal = buildFinancialGoal(financialGoalDto);

		final var financialGoal = financialGoalMapper.mapDtoToEntity(inputFinancialGoal);
		log.debug("Создана подготовленная модель добавляемой долгосрочной финансовой цели '{}' пользователя: '{}'",
				  financialGoal.getFinancialGoalName(),
				  financialGoal.getCreator().getPersonId());
		try {
			financialGoalRepository.save(financialGoal);
			log.info("Долгосрочная финансовая цель с ID: '{}' успешно создана для пользователя c ID: '{}'",
					 financialGoal.getFinancialGoalId(),
					 financialGoal.getCreator().getPersonId());
		} catch (RuntimeException e) {
			log.error("Ошибка при создании долгосрочной финансовой цели: '{}'", e.getMessage(), e);
			throw e;
		}
	}

	private FinancialGoalDto buildFinancialGoal(FinancialGoalDto financialGoalDto) {
		var violations = validateAnnotation(financialGoalDto);

		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}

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
	public Optional<FinancialGoal> findById(UUID financialGoalId, UUID currentPersonId) {
		log.debug("Получение данных долгосрочной финансовой цели по ID: '{}'", financialGoalId);
		try {
			Optional<FinancialGoal> financialGoalOpt = financialGoalRepository.findById(financialGoalId);
			if (financialGoalOpt.isEmpty()) {
				log.warn("Долгосрочная финансовая цель с ID: '{}' не найдена", financialGoalId);
				throw new IllegalArgumentException(NOT_FOUND_FINANCIAL_GOAL_MESSAGE);
			}
			if (!financialGoalOpt.get().getCreator().getPersonId().equals(currentPersonId)) {
				log.warn("Долгосрочная финансовая цель с ID: '{}' не принадлежит пользователю с ID: '{}'",
						 financialGoalId,
						 currentPersonId);
				throw new SecurityException(ERROR_ACCESS_FINANCIAL_GOAL_MESSAGE);
			}
			log.info("Данные долгосрочной финансовой цели с ID: '{}' успешно получены", financialGoalId);
			return financialGoalOpt;
		} catch (RuntimeException e) {
			log.error("Ошибка при получении данных долгосрочной финансовой цели по ID '{}': '{}'",
					  financialGoalId,
					  e.getMessage(), e);
			throw e;
		}
	}

	@Transactional(readOnly = true)
	@Override
	public List<FinancialGoalDto> findAll(PersonDto currentPersonDto) {
		log.debug("Получение списка долгосрочных финансовых целей пользователя с ID: '{}'", currentPersonDto.getPersonId());
		try {
			List<FinancialGoal> financialGoals = financialGoalRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
			if (financialGoals.isEmpty()) {
				log.warn("Список долгосрочных финансовых целей пользователя с ID '{}' пуст", currentPersonDto.getPersonId());
				throw new IllegalArgumentException(EMPTY_LIST_FINANCIAL_GOAL_BY_PERSON_MESSAGE);
			}
			log.info("Получено '{}' долгосрочных финансовых целей пользователя с ID '{}':",
					 financialGoals.size(),
					 currentPersonDto.getPersonId());
			return financialGoalMapper.mapEntityToDtoList(financialGoals);
		} catch (RuntimeException e) {
			log.error("Ошибка при получении списка долгосрочных финансовых целей пользователя '{}': '{}'",
					  currentPersonDto.getPersonId(),
					  e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public Optional<FinancialGoalDto> update(FinancialGoalDto financialGoalDto, PersonDto currentPersonDto) {
		final var financialGoal = financialGoalMapper.mapDtoToEntity(financialGoalDto);
		final var person = personMapper.mapDtoToEntity(currentPersonDto);

		log.debug("Обновление долгосрочной финансовой цели с ID: '{}' пользователя с ID: '{}'",
				  financialGoal.getFinancialGoalId(),
				  person.getPersonId());

		var financialGoalUpdate = findById(
				financialGoal.getFinancialGoalId(),
				person.getPersonId()).orElseThrow(() -> {
			log.warn("Не удалось обновить долгосрочную финансовую цель с ID '{}' - долгосрочная финансовая цель не найдена", financialGoal.getFinancialGoalId());
			return new IllegalArgumentException(NOT_FOUND_FINANCIAL_GOAL_MESSAGE);
		});

		log.debug("Обновление данных долгосрочной финансовой цели с ID: '{}' пользователя с ID: '{}'",
				  financialGoalUpdate.getFinancialGoalId(),
				  person.getPersonId());

		validateAnnotation(financialGoalDto);

		financialGoalUpdate.setFinancialGoalName(financialGoal.getFinancialGoalName());
		financialGoalUpdate.setTargetAmount(financialGoal.getTargetAmount());
		financialGoalUpdate.setEndDate(financialGoal.getEndDate());

		log.debug("Создана подготовленная модель обновляемой долгосрочной финансовой цели с ID: '{}'", financialGoalUpdate.getFinancialGoalId());
		try {
			financialGoalRepository.save(financialGoalUpdate);
			log.info("Долгосрочная финансовая цель с ID '{}' успешно обновлена", financialGoalUpdate.getFinancialGoalId());
			return Optional.of(financialGoalMapper.mapEntityToDto(financialGoalUpdate));
		} catch (RuntimeException e) {
			log.error("Ошибка при обновлении долгосрочной финансовой цели по ID '{}': '{}'",
					  financialGoalUpdate.getFinancialGoalId(),
					  e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public void delete(FinancialGoalDto financialGoalDto, PersonDto currentPersonDto) {
		final var financialGoal = financialGoalMapper.mapDtoToEntityLight(financialGoalDto);
		final var person = personMapper.mapDtoToEntity(currentPersonDto);

		log.debug("Удаление долгосрочной финансовой цели с ID: '{}' пользователя с ID: '{}'",
				  financialGoal.getFinancialGoalId(),
				  person.getPersonId());

		var financialGoalToDelete = findById(
				financialGoal.getFinancialGoalId(),
				person.getPersonId()).orElseThrow(() -> {
			log.warn("Не удалось удалить долгосрочную финансовую цель с ID '{}' - долгосрочная финансовая цель не найдена", financialGoal.getFinancialGoalId());
			return new IllegalArgumentException(NOT_FOUND_FINANCIAL_GOAL_MESSAGE);
		});

		try {
			financialGoalRepository.delete(financialGoalToDelete);
			log.info("Данные долгосрочной финансовой цели с ID '{}' удалены", financialGoalToDelete.getFinancialGoalId());
		} catch (RuntimeException e) {
			log.error("Ошибка при удалении данных долгосрочной финансовой цели с ID '{}': '{}'",
					  financialGoalToDelete.getFinancialGoalId(),
					  e.getMessage(), e);
			throw e;
		}
	}
}
