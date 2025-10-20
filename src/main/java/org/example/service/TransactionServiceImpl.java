package org.example.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.PersonMapper;
import org.example.mapper.TransactionMapper;
import org.example.model.dto.PersonDto;
import org.example.model.dto.TransactionDto;
import org.example.model.entity.Transaction;
import org.example.repository.TransactionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.example.util.ValidationDtoUtil.validateAnnotation;
import static org.example.util.constant.ErrorMessageConstant.ERROR_ACCESS_TRANSACTION_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE;
import static org.example.util.constant.InfoMessageConstant.NOT_FOUND_TRANSACTION_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class TransactionServiceImpl implements TransactionService {

	private final TransactionRepository transactionRepository;
	private final TransactionMapper transactionMapper;
	private final PersonMapper personMapper;

	@Transactional
	@Override
	public void save(TransactionDto transactionDto) {
		log.debug("Добавление новой транзакции пользователя с ID: '{}'", transactionDto.getCreatorDto().getPersonId());
		var inputTransaction = buildTransaction(transactionDto);

		final var transaction = transactionMapper.mapDtoToEntity(inputTransaction);
		log.info("Создана подготовленная модель добавляемой транзакции '{}' пользователя: '{}'",
				 transaction.getTransactionName(),
				 transaction.getCreator().getPersonId());
		try {
			transactionRepository.save(transaction);
			log.debug("Транзакция с ID: '{}' успешно создана для пользователя c ID: '{}'",
					  transaction.getTransactionId(),
					  transaction.getCreator().getPersonId());
		} catch (RuntimeException e) {
			log.error("Ошибка при создании транзакции: '{}'", e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public Map<TransactionDto, String> saveBatch(List<TransactionDto> transactionsDto) {
		log.debug("Добавление пакета транзакций: количество = '{}'", transactionsDto.size());
		Map<TransactionDto, String> errors = new LinkedHashMap<>();
		List<Transaction> transactionsSuccess = new ArrayList<>();
		int batchSize = 10;

		for (var transactionDto : transactionsDto) {
			try {
				var validTransaction = buildTransaction(transactionDto);
				transactionsSuccess.add(transactionMapper.mapDtoToEntity(validTransaction));
				log.debug("Транзакция с ID: '{}' успешно подготовлена для добавления", validTransaction.getTransactionId());

				if (transactionsSuccess.size() >= batchSize) {
					transactionRepository.saveAll(transactionsSuccess);
					transactionsSuccess.clear();
				}
			} catch (RuntimeException e) {
				log.error("Ошибка при создании транзакции '{}' в пакете: '{}'",
						  transactionDto.getTransactionName(),
						  e.getMessage());
				errors.put(transactionDto, e.getMessage());
			}
		}
		if (!transactionsSuccess.isEmpty()) {
			transactionRepository.saveAll(transactionsSuccess);
			log.info("Успешно добавленные транзакции: '{}'", transactionsSuccess.size());
		}
		log.info("Пакет транзакций обработан, успешно: '{}',  количество ошибок: '{}'",
				 transactionsSuccess.size(),
				 errors.size());
		transactionsSuccess.clear();
		return errors;
	}

	private TransactionDto buildTransaction(TransactionDto transactionDto) {
		var violations = validateAnnotation(transactionDto);

		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}

		return TransactionDto.builder()
				.transactionId(UUID.randomUUID())
				.transactionName(transactionDto.getTransactionName())
				.type(transactionDto.getType())
				.categoryDto(transactionDto.getCategoryDto())
				.amount(transactionDto.getAmount())
				.creatorDto(transactionDto.getCreatorDto())
				.transactionDate(transactionDto.getTransactionDate())
				.build();
	}

	@Transactional(readOnly = true)
	@Override
	public Optional<Transaction> findById(UUID transactionId, UUID currentPersonId) {
		log.debug("Получение данных транзакции по ID: '{}'", transactionId);
		try {
			Optional<Transaction> transactionOpt = transactionRepository.findByTransactionId(transactionId);
			if (transactionOpt.isEmpty()) {
				log.warn("Транзакция с ID: '{}' не найдена", transactionId);
				throw new IllegalArgumentException(NOT_FOUND_TRANSACTION_MESSAGE);
			}
			if (!transactionOpt.get().getCreator().getPersonId().equals(currentPersonId)) {
				log.warn("Транзакция с ID: '{}' не принадлежит пользователю с ID: '{}'", transactionId, currentPersonId);
				throw new SecurityException(ERROR_ACCESS_TRANSACTION_MESSAGE);
			}
			return transactionOpt;
		} catch (RuntimeException e) {
			log.error("Ошибка при получении данных транзакции по ID '{}': '{}'", transactionId, e.getMessage(), e);
			throw e;
		}
	}

	@Transactional(readOnly = true)
	@Override
	public List<TransactionDto> findAll(PersonDto currentPersonDto) {
		log.debug("Получение списка транзакций пользователя с ID: '{}'", currentPersonDto.getPersonId());
		try {
			List<Transaction> transactions = transactionRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
			if (transactions.isEmpty()) {
				log.warn("Список транзакций пользователя с ID '{}' пуст", currentPersonDto.getPersonId());
				throw new IllegalArgumentException(EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE);
			}
			log.info("Получено '{}' транзакций пользователя с ID '{}':", transactions.size(), currentPersonDto.getPersonId());
			return transactionMapper.mapEntityToDtoList(transactions);
		} catch (RuntimeException e) {
			log.error("Ошибка при получении списка транзакций пользователя '{}': '{}'",
					  currentPersonDto.getPersonId(),
					  e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public Optional<TransactionDto> update(TransactionDto transactionDto, PersonDto currentPersonDto) {
		final var transaction = transactionMapper.mapDtoToEntity(transactionDto);
		final var person = personMapper.mapDtoToEntity(currentPersonDto);

		log.debug("Обновление транзакции с ID: '{}' пользователя с ID: '{}'",
				  transaction.getTransactionId(),
				  person.getPersonId());

		var transactionUpdate = findById(
				transaction.getTransactionId(),
				person.getPersonId()).orElseThrow(() -> {
			log.warn("Не удалось обновить транзакцию с ID '{}' - транзакция не найдена", transaction.getTransactionId());
			return new IllegalArgumentException(NOT_FOUND_TRANSACTION_MESSAGE);
		});

		log.debug("Обновление данных транзакции с ID: '{}' пользователя с ID: '{}'",
				  transactionUpdate.getTransactionId(),
				  person.getPersonId());

		validateAnnotation(transactionDto);

		transactionUpdate.setTransactionName(transaction.getTransactionName());
		transactionUpdate.setType(transaction.getType());
		transactionUpdate.setCategory(transaction.getCategory());
		transactionUpdate.setAmount(transaction.getAmount());
		transactionUpdate.setTransactionDate(transaction.getTransactionDate());

		log.debug("Создана подготовленная модель обновляемой транзакции с ID: '{}'", transactionUpdate.getTransactionId());
		try {
			transactionRepository.save(transactionUpdate);
			log.info("Транзакция с ID '{}' успешно обновлена", transactionUpdate.getTransactionId());
			return Optional.of(transactionMapper.mapEntityToDto(transactionUpdate));
		} catch (RuntimeException e) {
			log.error("Ошибка при обновлении транзакции по ID '{}': '{}'",
					  transactionUpdate.getTransactionId(),
					  e.getMessage(), e);
			throw e;
		}
	}

	@Transactional
	@Override
	public void delete(TransactionDto transactionDto, PersonDto currentPersonDto) {
		final var transaction = transactionMapper.mapDtoToEntityLight(transactionDto);
		final var person = personMapper.mapDtoToEntity(currentPersonDto);

		log.debug("Удаление транзакции с ID: '{}' пользователя с ID: '{}'",
				  transaction.getTransactionId(), person.getPersonId());

		var transactionToDelete = findById(
				transaction.getTransactionId(),
				person.getPersonId()).orElseThrow(() -> {
			log.warn("Не удалось удалить транзакцию с ID '{}' - транзакция не найдена", transaction.getTransactionId());
			return new IllegalArgumentException(NOT_FOUND_TRANSACTION_MESSAGE);
		});

		try {
			transactionRepository.delete(transactionToDelete);
			log.info("Данные транзакции с ID '{}' удалены", transactionToDelete.getTransactionId());
		} catch (RuntimeException e) {
			log.error("Ошибка при удалении данных транзакции с ID '{}': '{}'",
					  transactionToDelete.getTransactionId(),
					  e.getMessage(), e);
			throw e;
		}
	}
}
