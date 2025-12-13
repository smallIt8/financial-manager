package org.example.mapper;

import org.example.model.dto.PersonDto;
import org.example.model.entity.Person;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonMapper {

	List<PersonDto> mapEntityToDtoList(List<Person> persons);
	PersonDto mapEntityToDto(Person person);

	@Named("mapEntityToDtoLight")
	@Mapping(target = "userName", ignore = true)
	@Mapping(target = "password", ignore = true)
	@Mapping(target = "firstName", ignore = true)
	@Mapping(target = "lastName", ignore = true)
	@Mapping(target = "email", ignore = true)
	PersonDto mapEntityToDtoLight(Person person);

	List<Person> mapDtoToEntityList(List<PersonDto> personsDto);

	@Mapping(target = "families", ignore = true)
	@Mapping(target = "createDate", ignore = true)
	Person mapDtoToEntity(PersonDto personsDto);

	@Named("mapDtoToEntityLight")
	@Mapping(target = "userName", ignore = true)
	@Mapping(target = "password", ignore = true)
	@Mapping(target = "firstName", ignore = true)
	@Mapping(target = "lastName", ignore = true)
	@Mapping(target = "email", ignore = true)
	@Mapping(target = "families", ignore = true)
	@Mapping(target = "createDate", ignore = true)
	Person mapDtoToEntityLight(PersonDto personDto);
}
