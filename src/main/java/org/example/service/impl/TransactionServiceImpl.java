package org.example.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.exception.EntityNotFoundException;
import org.example.exception.EntitySecurityException;
import org.example.mapper.TransactionMapper;
import org.example.model.dto.TransactionDto;
import org.example.model.entity.Transaction;
import org.example.repository.TransactionRepository;
import org.example.security.context.SecurityPersonContext;
import org.example.service.TransactionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.example.exception.constant.message.EmptyMessageConstant.EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE;
import static org.example.exception.constant.message.ErrorMessageConstant.ERROR_ACCESS_TRANSACTION_MESSAGE;
import static org.example.exception.constant.message.NotFoundMessageConstant.NOT_FOUND_TRANSACTION_MESSAGE;

@Slf4j
@RequiredArgsConstructor
@Service
public class TransactionServiceImpl implements TransactionService {

	private final TransactionRepository transactionRepository;
	private final TransactionMapper transactionMapper;
	private final SecurityPersonContext securityPersonContext;

	@Transactional
	@Override
	public TransactionDto save(TransactionDto transactionDto) {
		final var transactionEntity = transactionMapper.mapDtoToEntity(buildTransaction(transactionDto));
		transactionRepository.save(transactionEntity);
		return transactionMapper.mapEntityToDto(transactionEntity);
	}

	private TransactionDto buildTransaction(TransactionDto transactionDto) {
		var currentPersonDto = securityPersonContext.getCurrentPerson();
		return TransactionDto.builder()
							 .transactionId(UUID.randomUUID())
							 .transactionName(transactionDto.getTransactionName())
							 .type(transactionDto.getType())
							 .categoryDto(transactionDto.getCategoryDto())
							 .amount(transactionDto.getAmount())
							 .creatorDto(currentPersonDto)
							 .transactionDate(transactionDto.getTransactionDate())
							 .build();
	}

	@Transactional(readOnly = true)
	@Override
	public Transaction findById(UUID transactionId) {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var transactionEntity = transactionRepository.findByTransactionId(transactionId)
													 .orElseThrow(() -> new EntityNotFoundException(
															 String.format(NOT_FOUND_TRANSACTION_MESSAGE,
																		   transactionId)));
		if (!transactionEntity.getCreator().getPersonId().equals(currentPersonId)) {
			throw new EntitySecurityException(
					String.format(ERROR_ACCESS_TRANSACTION_MESSAGE, transactionId, currentPersonId));
		}
		return transactionEntity;
	}

	@Transactional(readOnly = true)
	@Override
	public List<TransactionDto> findAll() {
		var currentPersonId = securityPersonContext.getCurrentPersonId();
		var transactions = transactionRepository.findAllByCreatorPersonId(currentPersonId);
		if (transactions.isEmpty()) {
			throw new EntityNotFoundException(
					String.format(EMPTY_LIST_TRANSACTION_BY_PERSON_MESSAGE, currentPersonId));
		}
		log.debug("Найдено '{}' транзакций пользователя с ID: '{}'", transactions.size(), currentPersonId);
		return transactionMapper.mapEntityToDtoList(transactions);
	}

	@Transactional
	@Override
	public Optional<TransactionDto> update(TransactionDto transactionDto) {
		var transactionUpdate = transactionMapper.mapDtoToEntity(
				builderTransactionToUpdate(transactionDto)
		);
		transactionRepository.save(transactionUpdate);
		return Optional.of(transactionMapper.mapEntityToDto(transactionUpdate));
	}

	@Transactional(readOnly = true)
	protected TransactionDto builderTransactionToUpdate(TransactionDto transactionDto) {
		var transactionUpdate = transactionMapper.mapEntityToDto(findById(transactionDto.getTransactionId()));
		transactionUpdate.setTransactionName(transactionDto.getTransactionName());
		transactionUpdate.setType(transactionDto.getType());
		transactionUpdate.setCategoryDto(transactionDto.getCategoryDto());
		transactionUpdate.setAmount(transactionDto.getAmount());
		transactionUpdate.setTransactionDate(transactionDto.getTransactionDate());
		return transactionUpdate;
	}

	@Transactional
	@Override
	public void delete(TransactionDto transactionDto) {
		var transactionToDelete = findById(transactionDto.getTransactionId());
		transactionRepository.deleteById(transactionToDelete.getTransactionId());
	}
}
