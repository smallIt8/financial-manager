package org.example.service.impl;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.mapper.PersonMapper;
import org.example.mapper.TransactionMapper;
import org.example.model.dto.PersonDto;
import org.example.model.dto.TransactionDto;
import org.example.model.entity.Transaction;
import org.example.repository.TransactionRepository;
import org.example.service.TransactionService;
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
	public TransactionDto save(TransactionDto transactionDto) {
		final var transactionEntity = transactionMapper.mapDtoToEntity(buildTransaction(transactionDto));
		transactionRepository.save(transactionEntity);
		return transactionMapper.mapEntityToDto(transactionEntity);
	}

	@Transactional
	@Override
	public Map<TransactionDto, String> saveBatch(List<TransactionDto> transactionsDto) {
		Map<TransactionDto, String> errors = new LinkedHashMap<>();
		List<Transaction> transactionsSuccess = new ArrayList<>();
		int batchSize = 10;

		for (var transactionDto : transactionsDto) {
			try {
				var validTransaction = buildTransaction(transactionDto);
				transactionsSuccess.add(transactionMapper.mapDtoToEntity(validTransaction));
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
	public Transaction findById(UUID transactionId, UUID currentPersonId) {
		var transactionEntity = transactionRepository.findByTransactionId(transactionId)
													 .orElseThrow(() -> new EntityNotFoundException(
															 String.format(NOT_FOUND_TRANSACTION_MESSAGE,
																		   transactionId)));
		if (!transactionEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new SecurityException(
					String.format(ERROR_ACCESS_TRANSACTION_MESSAGE, transactionId, currentPersonId));
		}
		return transactionEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<TransactionDto> findAll(PersonDto currentPersonDto) {
		var transactions = transactionRepository.findAllByCreatorPersonId(currentPersonDto.getPersonId());
		if (transactions.isEmpty()) {
			throw new IllegalArgumentException(
					String.format(EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE, currentPersonDto.getPersonId()));
		}
		return transactionMapper.mapEntityToDtoList(transactions);
	}

	@Transactional
	@Override
	public Optional<TransactionDto> update(TransactionDto transactionDto, PersonDto currentPersonDto) {
		var transactionUpdate = transactionMapper.mapDtoToEntity(
				updateBuilderTransaction(transactionDto, currentPersonDto)
		);
		transactionRepository.save(transactionUpdate);
		return Optional.of(transactionMapper.mapEntityToDto(transactionUpdate));
	}

	@Transactional(readOnly = true)
	protected TransactionDto updateBuilderTransaction(TransactionDto transactionDto, PersonDto currentPersonDto) {
		var transactionUpdate = transactionMapper.mapEntityToDto(
				findById(transactionDto.getTransactionId(), currentPersonDto.getPersonId())
		);
		var violations = validateAnnotation(transactionDto);
		if (!violations.isEmpty()) {
			throw new IllegalArgumentException(violations.toString());
		}
		transactionUpdate.setTransactionName(transactionDto.getTransactionName());
		transactionUpdate.setType(transactionDto.getType());
		transactionUpdate.setCategoryDto(transactionDto.getCategoryDto());
		transactionUpdate.setAmount(transactionDto.getAmount());
		transactionUpdate.setTransactionDate(transactionDto.getTransactionDate());
		return transactionUpdate;
	}

	@Transactional
	@Override
	public void delete(TransactionDto transactionDto, PersonDto currentPersonDto) {
		var transactionToDelete = findById(
				transactionMapper.mapDtoToEntityLight(transactionDto).getTransactionId(),
				personMapper.mapDtoToEntityLight(currentPersonDto).getPersonId()
		);
		transactionRepository.delete(transactionToDelete);
	}
}
