package org.example.mapper;

import org.example.model.dto.TransactionDto;
import org.example.model.entity.Transaction;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class, PersonMapper.class})
public interface TransactionMapper {

	List<TransactionDto> mapEntityToDtoList(List<Transaction> transactions);

	@Mapping(source = "category", target = "categoryDto", qualifiedByName = "mapEntityToDtoLight")
	@Mapping(source = "creator", target = "creatorDto", qualifiedByName = "mapEntityToDtoLight")
	TransactionDto mapEntityToDto(Transaction transaction);

	@Mapping(source = "categoryDto", target = "category", qualifiedByName = "mapDtoToEntityLight")
	@Mapping(source = "creatorDto", target = "creator", qualifiedByName = "mapDtoToEntityLight")
	@Mapping(target = "createDate", ignore = true)
	Transaction mapDtoToEntity(TransactionDto transactionDto);

	@Named("mapDtoToEntityLight")
	@Mapping(target = "transactionName", ignore = true)
	@Mapping(target = "type", ignore = true)
	@Mapping(target = "category", ignore = true)
	@Mapping(target = "amount", ignore = true)
	@Mapping(target = "creator", ignore = true)
	@Mapping(target = "transactionDate", ignore = true)
	@Mapping(target = "createDate", ignore = true)
	Transaction mapDtoToEntityLight(TransactionDto transactionDto);
}
