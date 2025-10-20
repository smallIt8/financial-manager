package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.TransactionDto;
import org.example.model.entity.Transaction;
import org.springframework.stereotype.Component;

import java.util.List;

@RequiredArgsConstructor
@Component
public class TransactionMapper {

	private final CategoryMapper categoryMapper;
	private final PersonMapper personMapper;

	public List<TransactionDto> mapEntityToDtoList(List<Transaction> transactions) {
		return transactions.stream()
				.map(this::mapEntityToDto)
				.toList();
	}

	public TransactionDto mapEntityToDto(Transaction transaction) {
		return TransactionDto.builder()
				.transactionId(transaction.getTransactionId())
				.transactionName(transaction.getTransactionName())
				.type(transaction.getType())
				.categoryDto(categoryMapper.mapEntityToDtoLight(transaction.getCategory()))
				.amount(transaction.getAmount())
				.creatorDto(personMapper.mapEntityToDtoLight(transaction.getCreator()))
				.transactionDate(transaction.getTransactionDate())
				.build();
	}

	public Transaction mapDtoToEntity(TransactionDto transactionDto) {
		return Transaction.builder()
				.transactionId(transactionDto.getTransactionId())
				.transactionName(transactionDto.getTransactionName())
				.type(transactionDto.getType())
				.category(categoryMapper.mapDtoToEntityLight(transactionDto.getCategoryDto()))
				.amount(transactionDto.getAmount())
				.creator(personMapper.mapDtoToEntityLight(transactionDto.getCreatorDto()))
				.transactionDate(transactionDto.getTransactionDate())
				.build();
	}

	public Transaction mapDtoToEntityLight(TransactionDto transactionDto) {
		return Transaction.builder()
				.transactionId(transactionDto.getTransactionId())
				.build();
	}
}
