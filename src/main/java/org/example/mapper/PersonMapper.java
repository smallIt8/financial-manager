package org.example.mapper;

import lombok.RequiredArgsConstructor;
import org.example.model.dto.PersonDto;
import org.example.model.entity.Person;
import org.springframework.stereotype.Component;

@RequiredArgsConstructor
@Component
public class PersonMapper {

	public PersonDto mapEntityToDto(Person person) {
		return PersonDto.builder()
				.personId(person.getPersonId())
				.userName(person.getUserName())
				.firstName(person.getFirstName())
				.lastName(person.getLastName())
				.email(person.getEmail())
				.build();
	}

	public PersonDto mapEntityToDtoLight(Person person) {
		return PersonDto.builder()
				.personId(person.getPersonId())
				.build();
	}

	public Person mapDtoToEntity(PersonDto personDto) {
		return Person.builder()
				.personId(personDto.getPersonId())
				.userName(personDto.getUserName())
				.password(personDto.getPassword())
				.firstName(personDto.getFirstName())
				.lastName(personDto.getLastName())
				.email(personDto.getEmail())
				.build();
	}

	public Person mapDtoToEntityLight(PersonDto personDto) {
		return Person.builder()
				.personId(personDto.getPersonId())
				.build();
	}
}
